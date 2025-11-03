package open.dolphin.common.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

/**
 *
 * @author masuda, Masudana Ika
 */
public class ToNumberSerializer extends JsonSerializer<String> {
    
    // While deserialization, Jackson is converting numbers to strings by default.
    // It is necessary not to use the number-to-string deserializer.

    @Override
    public void serialize(String str, JsonGenerator jg, SerializerProvider sp) throws IOException {
        jg.writeNumber(str);
    }

}
