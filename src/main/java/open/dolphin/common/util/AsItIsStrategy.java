package open.dolphin.common.util;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;

/**
 *
 * @author masuda, Masudana Ika
 */
public class AsItIsStrategy extends PropertyNamingStrategies.NamingBase {

    @Override
    public String translate(String str) {
        return str;
    }

}
