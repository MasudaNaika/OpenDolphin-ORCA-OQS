package open.dolphin.common.util;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.cfg.MapperBuilder;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * オン資 XML/JSON 関連
 *
 * @author masuda, Masudana Ika
 */
public final class JsonConverter {
    
    private static final ObjectMapper OBJECT_MAPPER;
    private static final ObjectMapper OQS_JSON_MAPPER;
    private static final XmlMapper OQS_XML_MAPPER;
    private static final int BUFF_SIZE = 8 * 1024;
    
    private static final DateTimeFormatter ISO_LOCAL_DATE_TIME
            = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter ISO_LOCAL_DATE
            = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final LocalDateTimeSerializer LOCAL_DATE_TIME_SERIALIZER
            = new LocalDateTimeSerializer(ISO_LOCAL_DATE_TIME);
    private static final LocalDateTimeDeserializer LOCAL_DATE_TIME_DESERIALIZER
            = new LocalDateTimeDeserializer(ISO_LOCAL_DATE_TIME);
    private static final LocalDateSerializer LOCAL_DATE_SERIALIZER
            = new LocalDateSerializer(ISO_LOCAL_DATE);
    private static final LocalDateDeserializer LOCAL_DATE_DESERIALIZER
            = new LocalDateDeserializer(ISO_LOCAL_DATE);
    
    static {
        // jackson.datatype.jsr310
        JavaTimeModule jtm = new JavaTimeModule();
        jtm.addSerializer(LocalDateTime.class, LOCAL_DATE_TIME_SERIALIZER);
        jtm.addDeserializer(LocalDateTime.class, LOCAL_DATE_TIME_DESERIALIZER);
        jtm.addSerializer(LocalDate.class, LOCAL_DATE_SERIALIZER);
        jtm.addDeserializer(LocalDate.class, LOCAL_DATE_DESERIALIZER);
        
        OBJECT_MAPPER = configureMapperDefaults(JsonMapper.builder())
                .addModule(jtm)
                .build();
        // onshi json
        OQS_JSON_MAPPER = configureMapperDefaults(JsonMapper.builder())
                .enable(SerializationFeature.WRAP_ROOT_VALUE)
                .enable(DeserializationFeature.UNWRAP_ROOT_VALUE)
                .build();

        // onshi xml
        OQS_XML_MAPPER = configureMapperDefaults(XmlMapper.builder())
                .enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION)
                .build();
    }
    
    private static <M extends ObjectMapper, B extends MapperBuilder<M, B>> B configureMapperDefaults(B builder) {
        return builder.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                .defaultPropertyInclusion(JsonInclude.Value.construct(
                        JsonInclude.Include.ALWAYS, JsonInclude.Include.NON_NULL))
                .visibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                .visibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
    }

    private static void processException(Exception ex) {
        ex.printStackTrace(System.err);
    }
    
    // Object to JSON
    public static final void toJson(Object obj, OutputStream os) {
        try (BufferedOutputStream bos = new BufferedOutputStream(os, BUFF_SIZE)) {
            OBJECT_MAPPER.writeValue(bos, obj);
        } catch (IOException ex) {
            processException(ex);
        }
    }
    
    
    // OQS JSON MAPPER
    public static final String toOqsJson(Object obj) {
        try {
            return OQS_JSON_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException ex) {
            processException(ex);
        }
        return null;
    }
    
    public static final <T> T fromJson(InputStream is, Class<T> clazz) {
        try (BufferedInputStream bis = new BufferedInputStream(is, BUFF_SIZE)) {
            return OBJECT_MAPPER.readValue(bis, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final void toOqsJson(Object obj, OutputStream os) {
        try (BufferedOutputStream bos = new BufferedOutputStream(os, BUFF_SIZE);
                OutputStreamWriter writer = new OutputStreamWriter(bos, StandardCharsets.UTF_8)) {
            OQS_JSON_MAPPER.writeValue(writer, obj);
        } catch (IOException ex) {
            processException(ex);
        }
    }

    public static final byte[] toOqsJsonBytes(Object obj) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
                OutputStreamWriter writer = new OutputStreamWriter(baos, StandardCharsets.UTF_8)) {
            OQS_JSON_MAPPER.writeValue(writer, obj);
            return baos.toByteArray();
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final String toFormattedOqsJson(Object obj) {
        try {
            return OQS_JSON_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (JsonProcessingException ex) {
            processException(ex);
        }
        return null;
    }

    public static final <T> T fromOqsJson(String json, Class<T> clazz) {
        try {
            return OQS_JSON_MAPPER.readValue(json, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final <T> T fromOqsJson(InputStream is, Class<T> clazz) {
        try (BufferedInputStream bis = new BufferedInputStream(is, BUFF_SIZE);
                InputStreamReader reader = new InputStreamReader(bis, StandardCharsets.UTF_8)) {
            return OQS_JSON_MAPPER.readValue(reader, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final <T> T fromOqsJsonBytes(byte[] bytes, Class<T> clazz) {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
                InputStreamReader reader = new InputStreamReader(bais, StandardCharsets.UTF_8)) {
            return OQS_JSON_MAPPER.readValue(reader, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    // OQS XML Mapper
    public static final String toOqsXml(Object obj) {
        try {
            String xml = OQS_XML_MAPPER.writeValueAsString(obj);
            return xml;
        } catch (JsonProcessingException ex) {
            processException(ex);
        }
        return null;
    }

    public static final void toOqsXml(Object obj, OutputStream os) {
        try (BufferedOutputStream bos = new BufferedOutputStream(os, BUFF_SIZE);
                OutputStreamWriter writer = new OutputStreamWriter(bos, StandardCharsets.UTF_8)) {
            OQS_XML_MAPPER.writeValue(writer, obj);
        } catch (IOException ex) {
            processException(ex);
        }
    }

    public static final byte[] toOqsXmlBytes(Object obj) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
                OutputStreamWriter writer = new OutputStreamWriter(baos, StandardCharsets.UTF_8)) {
            OQS_XML_MAPPER.writeValue(writer, obj);
            return baos.toByteArray();
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final String toFormattedOqsXml(Object obj) {
        try {
            String xml = OQS_XML_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
            return xml;
        } catch (JsonProcessingException ex) {
            processException(ex);
        }
        return null;
    }

    public static <T> T fromOqsXml(String xml, Class<T> clazz) {
        try {
            return OQS_XML_MAPPER.readValue(xml, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static final <T> T fromOqsXml(InputStream is, Class<T> clazz) {
        try (BufferedInputStream bis = new BufferedInputStream(is, BUFF_SIZE);
                InputStreamReader reader = new InputStreamReader(bis, StandardCharsets.UTF_8)) {
            return OQS_XML_MAPPER.readValue(reader, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

    public static <T> T fromOqsXmlBytes(byte[] bytes, Class<T> clazz) {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
                InputStreamReader reader = new InputStreamReader(bais, StandardCharsets.UTF_8)) {
            return OQS_XML_MAPPER.readValue(reader, clazz);
        } catch (IOException ex) {
            processException(ex);
        }
        return null;
    }

}
