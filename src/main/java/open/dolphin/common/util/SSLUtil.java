package open.dolphin.common.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
//import javax.net.ssl.X509TrustManager;

/**
 * SSL Util
 *
 * @author masuda, Masuda Naika
 */
public class SSLUtil {

    public static SSLContext getSslContext(Path p12File, Path passwdFile) throws GeneralSecurityException, IOException {
        return getSslContext(p12File, passwdFile, null);
    }

    public static SSLContext getSslContext(Path p12File, Path passwdFile, Path rootcrtFile) throws GeneralSecurityException, IOException {

        KeyManager[] keyManagers;
        TrustManager[] trustManagers;

        try (InputStream is = Files.newInputStream(p12File);
                BufferedInputStream bis = new BufferedInputStream(is)) {
            String passwd = Files.readString(passwdFile);
            // KeyStore
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(bis, passwd.toCharArray());
            // KeyManager
            KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            kmf.init(keyStore, passwd.toCharArray());
            keyManagers = kmf.getKeyManagers();
        }

        // TrustManager
        if (rootcrtFile != null) {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
            ks.load(null);
            try (InputStream is = Files.newInputStream(rootcrtFile);
                    BufferedInputStream bis = new BufferedInputStream(is)) {
                while (bis.available() > 0) {
                    X509Certificate cert = (X509Certificate) cf.generateCertificate(bis);
                    ks.setCertificateEntry(cert.getSubjectX500Principal().toString(), cert);
                }
            }
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            tmf.init(ks);
            trustManagers = tmf.getTrustManagers();
        } else {
            trustManagers = new TrustManager[]{new OreOreTrustManager()};
        }

        if (keyManagers != null) {
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(keyManagers, trustManagers, new SecureRandom());
            return sslContext;
        }

        return null;

    }

    public static SSLContext getOreOreSsl() throws GeneralSecurityException {

        SSLContext sslContext = SSLContext.getInstance("TLS");
        TrustManager[] certs = {new OreOreTrustManager()};
        sslContext.init(null, certs, new SecureRandom());

        return sslContext;
    }

    public static HostnameVerifier getHostnameVerifier() {

        return new OreOreHostnameVerifier();
    }

    private static class OreOreHostnameVerifier implements HostnameVerifier {

        @Override
        public boolean verify(String string, SSLSession ssls) {
            return true;
        }
    }

    private static class OreOreTrustManager extends X509ExtendedTrustManager {

        @Override
        public void checkClientTrusted(X509Certificate[] xcs, String string) throws CertificateException {
        }

        @Override
        public void checkServerTrusted(X509Certificate[] xcs, String string) throws CertificateException {
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override
        public void checkClientTrusted(X509Certificate[] xcs, String string, Socket socket) throws CertificateException {
        }

        @Override
        public void checkServerTrusted(X509Certificate[] xcs, String string, Socket socket) throws CertificateException {
        }

        @Override
        public void checkClientTrusted(X509Certificate[] xcs, String string, SSLEngine ssle) throws CertificateException {
        }

        @Override
        public void checkServerTrusted(X509Certificate[] xcs, String string, SSLEngine ssle) throws CertificateException {
        }
        
    }
}
