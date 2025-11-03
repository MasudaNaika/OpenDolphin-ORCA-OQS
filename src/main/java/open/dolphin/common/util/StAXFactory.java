package open.dolphin.common.util;

import com.fasterxml.aalto.stax.InputFactoryImpl;
import com.fasterxml.aalto.stax.OutputFactoryImpl;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;
import org.codehaus.stax2.XMLInputFactory2;
import org.codehaus.stax2.XMLOutputFactory2;

/**
 *
 * @author masuda, Masudana Ika
 */
public class StAXFactory implements AutoCloseable {

    private final XMLStreamReader streamReader;
    private final XMLStreamWriter streamWriter;

    private StAXFactory(XMLStreamReader streamReader) {
        this.streamReader = streamReader;
        this.streamWriter = null;
    }
    
    private StAXFactory(XMLStreamWriter streamWriter) {
        this.streamReader = null;
        this.streamWriter = streamWriter;
    }

    public XMLStreamReader getXmlStreamReader() {
        return streamReader;
    }
    
    public XMLStreamWriter getXmlStreamWriter() {
        return streamWriter;
    }

    @Override
    public void close() {
        try {
            if (streamReader != null) {
                streamReader.close();
            }
            if (streamWriter != null) {
                streamWriter.close();
            }
        } catch (XMLStreamException ex) {
        }
    }
    
    // AAltoXMLStreamReader
    public static final StAXFactory newAAltoXmlReader(String xml) throws XMLStreamException {
        return newAAltoXmlReader(new StringReader(xml));
    }

    public static final StAXFactory newAAltoXmlReader(byte[] bytes) throws XMLStreamException {
        return newAAltoXmlReader(new ByteArrayInputStream(bytes));
    }

    public static final StAXFactory newAAltoXmlReader(Reader reader) throws XMLStreamException {
        XMLInputFactory2 factory = new InputFactoryImpl();
        factory.configureForSpeed();
        return new StAXFactory(factory.createXMLStreamReader(reader));
    }

    public static final StAXFactory newAAltoXmlReader(InputStream is) throws XMLStreamException {
        XMLInputFactory2 factory = new InputFactoryImpl();
        factory.configureForSpeed();
        return new StAXFactory(factory.createXMLStreamReader(is));
    }
    
    // AAltoXMLStreamWriter
    public static final StAXFactory newAAltoXmlWriter(Writer writer) throws XMLStreamException {
        XMLOutputFactory2 factory = new OutputFactoryImpl();
        factory.configureForSpeed();
        return new StAXFactory(factory.createXMLStreamWriter(writer));
    }
    
    public static final StAXFactory newAAltoXmlWriter(OutputStream os) throws XMLStreamException {
        XMLOutputFactory2 factory = new OutputFactoryImpl();
        factory.configureForSpeed();
        return new StAXFactory(factory.createXMLStreamWriter(os));
    }

}
