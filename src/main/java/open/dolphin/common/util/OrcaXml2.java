package open.dolphin.common.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import open.dolphin.orca.orcaapi.bean.OrcaXml2RootElement;

/**
 * ORCA XML2のMarshaller/Unmarshaller
 *
 * @author masuda, Masudana Ika
 */
public class OrcaXml2 {

    private static final Charset ENCODING = StandardCharsets.UTF_8;
    private static final int BUFF_SIZE = 8 * 1024;

    private static final String TYPE = "type";
    private static final String STRING = "string";
    private static final String RECORD = "record";
    private static final String ARRAY = "array";
    private static final String CHILD = "_child";

    private static final String CLASS_PREFIX = "open.dolphin.orca.orcaapi.bean.";

    // unmarshal
    public static <E> E unmarshal(String xml, Class<E> clazz) throws Exception {
        try (StringReader reader = new StringReader(xml)) {
            OrcaXml2Unmarshaller unmarshaller = new OrcaXml2Unmarshaller();
            return unmarshaller.unmarshal(reader, clazz);
        }
    }

    public static <E> E unmarshal(InputStream is, Class<E> clazz) throws Exception {
        try (InputStreamReader reader = new InputStreamReader(is, ENCODING);
                BufferedReader br = new BufferedReader(reader, BUFF_SIZE)) {
            OrcaXml2Unmarshaller unmarshaller = new OrcaXml2Unmarshaller();
            return unmarshaller.unmarshal(br, clazz);
        }
    }

    public static <E> E unmarshal(Reader reader, Class<E> clazz) throws Exception {
        try (BufferedReader br = new BufferedReader(reader, BUFF_SIZE)) {
            OrcaXml2Unmarshaller unmarshaller = new OrcaXml2Unmarshaller();
            return unmarshaller.unmarshal(br, clazz);
        }
    }

    private static class OrcaXml2Unmarshaller {

        private OrcaXml2Unmarshaller() {
        }

        private <E> E unmarshal(Reader reader, Class<E> rootCls) throws Exception {

            Object root = null;

            try (StAXFactory factory = StAXFactory.newAAltoXmlReader(reader)) {
                XMLStreamReader xmlReader = factory.getXmlStreamReader();
                while (xmlReader.hasNext()) {
                    xmlReader.next();
                    if (xmlReader.isStartElement()) {
                        String lname = xmlReader.getLocalName();
                        root = readObject(xmlReader, lname, rootCls);
                        break;
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace(System.err);
                throw ex;
            }

            return (E) root;
        }

        private Object readObject(XMLStreamReader xmlReader, String ename, Class clazz)
                throws ReflectiveOperationException, XMLStreamException {

            Object obj = null;

            if (clazz.isInterface()) {
                // not supported
                String msg = String.format("%s is not supported.", clazz.getName());
                throw new ReflectiveOperationException(msg);
            } else if (String.class.equals(clazz)) {
                // String
                obj = xmlReader.getElementText();
            } else if (clazz.isArray()) {
                // Array
                Class componentType = clazz.getComponentType();
                obj = readArrayElement(xmlReader, ename, componentType);
            } else {
                // Record(Class)
                obj = readRecordElement(xmlReader, ename, clazz);
            }

            return obj;
        }

        private Object readRecordElement(XMLStreamReader xmlReader, String ename, Class clazz)
                throws ReflectiveOperationException, XMLStreamException {

            Object obj = clazz.getConstructor().newInstance();

            while (xmlReader.hasNext()) {
                xmlReader.next();
                if (xmlReader.isStartElement()) {
                    // 親クラスのフィールドを取得する
                    String lname = xmlReader.getLocalName();
                    Field f = findField(obj.getClass(), lname);
                    if (f != null) {
                        // フィールドの型を取得しオブジェクトを読み込む
                        Class fCls = f.getType();
                        Object fObj = readObject(xmlReader, lname, fCls);
                        if (fObj != null) {
                            f.set(obj, fObj);
                        }
                    } else {
                        skipElement(xmlReader, lname);
                    }

                } else if (xmlReader.isEndElement() && xmlReader.getLocalName().equals(ename)) {
                    break;
                }
            }

            return obj;
        }

        private Object readArrayElement(XMLStreamReader xmlReader, String ename, Class clazz)
                throws ReflectiveOperationException, XMLStreamException {

            String childName = ename + CHILD;
            List<Object> list = new ArrayList<>();

            // interface 2024/2/9
            if (clazz.isInterface()) {
                clazz = getBeanClass(ename);
            }

            while (xmlReader.hasNext()) {
                xmlReader.next();
                if (xmlReader.isStartElement() && xmlReader.getLocalName().equals(childName)) {
                    Object child = readObject(xmlReader, childName, clazz);
                    if (child != null) {
                        list.add(child);
                    }
                } else if (xmlReader.isEndElement() && xmlReader.getLocalName().equals(ename)) {
                    break;
                }
            }

            int len = list.size();
            if (len == 0) {
                return null;
            }
            Object array = Array.newInstance(clazz, len);
            for (int i = 0; i < len; ++i) {
                Array.set(array, i, list.get(i));
            }

            return array;
        }

        private void skipElement(XMLStreamReader xmlReader, String ename) throws XMLStreamException {
            while (xmlReader.hasNext()) {
                xmlReader.next();
                if (xmlReader.isEndElement() && xmlReader.getLocalName().equals(ename)) {
                    break;
                }
            }
        }

        private Field findField(Class clazz, String fieldName) {
            for (Class cls = clazz; cls != null; cls = cls.getSuperclass()) {
                try {
                    Field f = cls.getDeclaredField(fieldName);
                    f.setAccessible(true);
                    return f;
                } catch (NoSuchFieldException ex) {
                }
            }
            return null;
        }

        private Class getBeanClass(String eName) throws ReflectiveOperationException {
            String className = CLASS_PREFIX + eName.substring(0, 1).toUpperCase() + eName.substring(1);
            return Class.forName(className);
        }

    }

    // marshal
    public static String marshal(Object obj, boolean formatted) {
        return marshal(obj, null, formatted);
    }

    public static String marshal(Object obj, String root, boolean formatted) {
        StringWriter writer = new StringWriter();
        marshal(obj, root, writer);
        String xml = writer.toString();
        if (formatted) {
            xml = formatXml(xml);
        }
        return xml;
    }

    public static void marshal(Object obj, OutputStream os) {
        marshal(obj, null, os);
    }

    public static void marshal(Object obj, Writer writer) {
        marshal(obj, null, writer);
    }

    public static void marshal(Object obj, String root, OutputStream os) {
        try (OutputStreamWriter osw = new OutputStreamWriter(os, ENCODING);
                BufferedWriter bw = new BufferedWriter(osw, BUFF_SIZE)) {
            OrcaXml2Marshaller marshaller = new OrcaXml2Marshaller();
            marshaller.marshal(obj, root, bw);
        } catch (Exception ex) {
        }
    }

    public static void marshal(Object obj, String root, Writer writer) {
        try (BufferedWriter bw = new BufferedWriter(writer, BUFF_SIZE)) {
            OrcaXml2Marshaller marshaller = new OrcaXml2Marshaller();
            marshaller.marshal(obj, root, bw);
        } catch (Exception ex) {
        }
    }

    public static String formatXml(String xml) {
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            transformerFactory.setAttribute("indent-number", 4);
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            StringWriter out = new StringWriter();
            StringReader in = new StringReader(xml);
            transformer.transform(new StreamSource(in), new StreamResult(out));
            return out.toString();
        } catch (IllegalArgumentException | TransformerException ex) {
        }
        return null;
    }

    private static class OrcaXml2Marshaller {

        private Object root;

        private void marshal(Object obj, String rootName, Writer writer) throws Exception {
            root = obj;
            try (StAXFactory factory = StAXFactory.newAAltoXmlWriter(writer)) {
                XMLStreamWriter xmlWriter = factory.getXmlStreamWriter();
                writeObject(xmlWriter, rootName, obj);
            }
        }

        // オブジェクトを出力する
        private void writeObject(XMLStreamWriter xmlWriter, String ename, Object obj)
                throws XMLStreamException, ReflectiveOperationException {

            if (obj == null) {
                return;
            }
            if (obj instanceof String) {
                writeString(xmlWriter, ename, obj);
            } else if (obj.getClass().isArray()) {
                writeArray(xmlWriter, ename, obj);
            } else {
                writeRecord(xmlWriter, ename, obj);
            }
        }

        // 配列を出力する
        private void writeArray(XMLStreamWriter xmlWriter, String ename, Object obj)
                throws XMLStreamException, ReflectiveOperationException {

            Object[] array = (Object[]) obj;
            xmlWriter.writeStartElement(ename);
            xmlWriter.writeAttribute(TYPE, ARRAY);
            String childName = ename + CHILD;
            for (Object child : array) {
                writeObject(xmlWriter, childName, child);
            }
            xmlWriter.writeEndElement();
        }

        // Stringを出力する
        private void writeString(XMLStreamWriter xmlWriter, String ename, Object obj)
                throws XMLStreamException {

            xmlWriter.writeStartElement(ename);
            xmlWriter.writeAttribute(TYPE, STRING);
            xmlWriter.writeCharacters((String) obj);
            xmlWriter.writeEndElement();
        }

        // レコードクラスを出力する
        private void writeRecord(XMLStreamWriter xmlWriter, String ename, Object obj)
                throws XMLStreamException, ReflectiveOperationException {

            if (obj == root && ename == null) {
                OrcaXml2RootElement re = obj.getClass().getDeclaredAnnotation(OrcaXml2RootElement.class);
                if (re != null) {
                    // @OrcaXml2RootElementに指定されていればそれを使う
                    ename = re.name();
                } else {
                    // 無ければSimpleClassNameを使う
                    ename = obj.getClass().getSimpleName().toLowerCase();
                }
                xmlWriter.writeStartElement(ename);
            } else {
                xmlWriter.writeStartElement(ename);
                xmlWriter.writeAttribute(TYPE, RECORD);
            }
            for (Class cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                for (Field f : cls.getDeclaredFields()) {
                    f.setAccessible(true);
                    Object val = f.get(obj);
                    if (val != null) {
                        writeObject(xmlWriter, f.getName(), val);
                    }
                }
            }
            xmlWriter.writeEndElement();
        }
    }

}
