package open.dolphin.orca;

import java.util.Properties;

/**
 * ORCA_HOST_INFO_FILE から読み取った情報を入れるクラス.
 *
 * @author pns
 * @author modified by masuda, Masudana Ika
 */
public class HostData {
    
    public static final String DEFAULT_FACILITY_OID = "1.3.6.1.4.1.9414.10.1";

    private final Properties prop = new Properties();

    public Properties getCustomProperties() {
        return prop;
    }

    public void setCustomProperties(Properties prop) {
        this.prop.clear();
        this.prop.putAll(prop);
    }

    public String getApiUrl() {
        return prop.getProperty("jma.receipt.api.url", "http://localhost:8000");
    }

    public void setApiUrl(String apiUrl) {
        prop.setProperty("jma.receipt.api.url", apiUrl);
    }

    public String getPushUrl() {
        return prop.getProperty("jma.receipt.push.url", "ws://localhost:9400/ws");
    }

    public void setPushUrl(String pushUrl) {
        prop.setProperty("jma.receipt.push.url", pushUrl);
    }

    public String getOrcaHost() {
        return prop.getProperty("jma.receipt.host", "localhost");
    }

    public void setOrcaHost(String host) {
        prop.setProperty("jma.receipt.host", host);
    }
    
    public String getOrcaClaimPort() {
        return prop.getProperty("jma.receipt.claim.port", "8210");
    }
    
    public void setOrcaClaimPort(String port) {
        prop.setProperty("jma.receipt.claim.port", port);
    }

    public String getUserId() {
        return prop.getProperty("jma.receipt.userId", "ormaster");
    }

    public void setUserId(String userId) {
        prop.setProperty("jma.receipt.userId", userId);
    }

    public String getPassword() {
        return prop.getProperty("jma.receipt.password", "ormaster123");
    }

    public void setPassword(String password) {
        prop.setProperty("jma.receipt.password", password);
    }

    public String getJmariCode() {
        return prop.getProperty("jmari.code", "JPN123456789012");
    }

    public void setJmariCode(String jmari) {
        if (jmari != null && !jmari.startsWith("JPN")) {
            jmari = "JPN" + jmari;
        }
        prop.getProperty("jmari.code", jmari);
    }

    public String getJdbcUserId() {
        return prop.getProperty("jma.receipt.jdbc.userId", "orca");
    }

    public void setJdbcUserId(String jdbcUserId) {
        prop.setProperty("jma.receipt.jdbc.userId", jdbcUserId);
    }

    public String getJdbcPassword() {
        return prop.getProperty("jma.receipt.jdbc.password", "");
    }

    public void setJdbcPassword(String jdbcPassword) {
        prop.setProperty("jma.receipt.jdbc.password", jdbcPassword);
    }

    public String getDolphinFacilityId() {
        return prop.getProperty("dolphin.facilityId", DEFAULT_FACILITY_OID);
    }

    public void setDolphinFacilityId(String facilityId) {
        prop.setProperty("dolphin.facilityId", facilityId);
    }

    public String getDolphinDatabaseHost() {
        return prop.getProperty("dolphin.database.host", "localhost");
    }

    public void setDolphinDatabaseHost(String dolphinDatabaseHost) {
        prop.setProperty("dolphin.database.host", dolphinDatabaseHost);
    }

    public String getDolphinJdbcUserId() {
        return prop.getProperty("dolphin.jdbc.userId", "dolphin");
    }

    public void setDolphinJdbcUserId(String userId) {
        prop.setProperty("dolphin.jdbc.userId", userId);
    }

    public String getDolphinJdbcPassword() {
        return prop.getProperty("dolphin.jdbc.password", "dolphin");
    }

    public void setDolphinJdbcPassword(String password) {
        prop.setProperty("dolphin.jdbc.password", password);
    }

    // WebORCA cloud
    public String getWebOrcaApiUser() {
        return prop.getProperty("cloud.weborca.api.user", "MSD-OpenDolphin-m");
    }

    public void setWebOrcaApiUser(String user) {
        prop.setProperty("cloud.weborca.api.user", user);
    }

    public String getWebOrcaApiKey() {
        return prop.getProperty("cloud.weborca.api.key", "");
    }

    public void setWebOrcaApiKey(String apikey) {
        prop.setProperty("cloud.weborca.api.key", apikey);
    }
    public String getWebOrcaP12() {
        return prop.getProperty("cloud.weborca.cert.p12", "");
    }

    public void setWebOrcaP12(String p12) {
        prop.setProperty("cloud.weborca.cert.p12", p12);
    }

    public String getWebOrcaPass() {
        return prop.getProperty("cloud.weborca.cert.pass", "");
    }

    public void setWebOrcaPass(String pass) {
        prop.setProperty("cloud.weborca.cert.pass", pass);
    }

    public String getWebOrcaCaCrt() {
        return prop.getProperty("cloud.weborca.cert.ca.crt", "");
    }

    public void setWebOrcaCaCrt(String cacrt) {
        prop.setProperty("cloud.weborca.cert.ca.crt", cacrt);
    }
    
    public String getWebOrcaRootCrt() {
        return prop.getProperty("cloud.weborca.cert.root.crt", "");
    }

    public void setWebOrcaRootCrt(String rootcrt) {
        prop.setProperty("cloud.weborca.cert.root.crt", rootcrt);
    }
    
    public String getJmaReceiptType() {
        return prop.getProperty("jma.receipt.type", "");
    }
    
    public void setJmaReceiptType(String jmaReceiptType) {
        prop.setProperty("jma.receipt.type", jmaReceiptType);
    }
    
    public String getJmaReceiptOrcatable() {
        return prop.getProperty("jma.receipt.orcatable", "delete");
    }
    
    public void setJmaReceiptOrcaTable(String config) {
        // delete/hold/update
        prop.setProperty("jma.receipt.orcatable", config);
    }
    
    public boolean isOnpremise() {
        return "onpremise".equals(getJmaReceiptType());
    }
    
    public String getHospNum() {
        return prop.getProperty("jma.receipt.hospnum", "1");
    }
    
    public String getBedNumData() {
         return prop.getProperty("jma.receipt.bednum");
    }

}
