package open.dolphin.common.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/**
 * SimpleHttpClient
 *
 * @author masuda, Masudana Ika
 */
public class SimpleHttpClient {

    private static final int CONNECT_TIMEOUT = 10;

    public static final String APPLICATION_JSON = "application/json";
    public static final String APPLICATION_OCTET_STREAM = "application/octet-stream";
    public static final String APPLICATION_XML = "application/xml";
    public static final String APPLICATION_ZIP = "application/zip";
    public static final String APPLICATION_PDF = "application/pdf";
    public static final String TEXT_PLAIN = "text/plain";
    public static final String TEXT_HTML = "text/html";

    public static final String AUTHORIZATION = "Authorization";
    public static final String ACCEPT = "Accept";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String LAST_MODIFIED = "Last-Modified";

    private SSLContext sslContext;
    private HostnameVerifier hostnameVerifier;

    private String auth;
    private String baseUrl;
    private Charset encoding;

    public static final SimpleHttpClient newClient() {
        return new SimpleHttpClient();
    }

    public static final String createBasicAuth(String user, String passwd) {
        if (user == null || passwd == null) {
            return null;
        } else {
            String userPasswd = user + ":" + passwd;
            return "Basic " + Base64.getEncoder().encodeToString(userPasswd.getBytes());
        }
    }

    public Request newRequest() {
        Request req = Request.newBuilder(sslContext, hostnameVerifier);
        req.baseUrl(baseUrl);
        req.encoding(encoding);
        if (auth != null) {
            req.auth(auth);
        }
        return req;
    }

    public final SimpleHttpClient setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }

    public final SimpleHttpClient setBasicAuth(String user, String passwd) {
        auth = createBasicAuth(user, passwd);
        return this;
    }

    public final SimpleHttpClient setEncoding(Charset encoding) {
        this.encoding = encoding;
        return this;
    }

    public final SimpleHttpClient setSSLContext(SSLContext sslContext, HostnameVerifier hostnameVerifier) {
        this.sslContext = sslContext;
        this.hostnameVerifier = hostnameVerifier;
        return this;
    }

    public final SimpleHttpClient setUTF8() {
        this.encoding = StandardCharsets.UTF_8;
        return this;
    }

    public static class Request {

        protected final UriBuilder uriBuilder;
        protected final Map<String, Object> headers;
        protected URI uri;
        protected Charset encoding;

        private final SSLContext sslContext;
        private final HostnameVerifier hostnameVerifier;
        private static final boolean USE_CHUNCKED_STREAM = true;

        private static enum METHOD {
            GET, DELETE, POST, PUT
        }

        private Request(SSLContext sslContext, HostnameVerifier hostnameVerifier) {
            this.uriBuilder = new UriBuilder();
            this.sslContext = sslContext;
            this.hostnameVerifier = hostnameVerifier;
            headers = new LinkedHashMap<>();
        }

        private static Request newBuilder(SSLContext sslContext, HostnameVerifier hostnameVerifier) {
            return new Request(sslContext, hostnameVerifier);
        }

        public final Request baseUrl(String baseUrl) {
            uriBuilder.setBaseUrl(baseUrl);
            return this;
        }

        public final Request path(String path) {
            uriBuilder.path(path);
            return this;
        }

        public final Request pathParam(String pathParam) {
            uriBuilder.pathParam(pathParam);
            return this;
        }

        public final Request uri(URI uri) {
            this.uri = uri;
            return this;
        }

        public final Request queryParam(String key, Object value) {
            uriBuilder.queryParam(key, value);
            return this;
        }

        public final Request encoding(Charset encoding) {
            this.encoding = encoding;
            return this;
        }

        public final Request header(String key, String value) {
            headers.put(key, value);
            return this;
        }

        public final Request content(String mediaType) {
            header(CONTENT_TYPE, getMediaType(mediaType));
            return this;
        }

        public final Request request(String mediaType) {
            header(ACCEPT, getMediaType(mediaType));
            return this;
        }

        public final Request auth(String auth) {
            if (auth != null) {
                header(AUTHORIZATION, auth);
            }
            return this;
        }

        private String getMediaType(String mediaType) {
            if (encoding != null && mediaType != null && !mediaType.contains("charset=")
                    && (mediaType.contains("json") || mediaType.contains("xml") || mediaType.contains("text"))) {
                return mediaType + "; charset=" + encoding.name();  //"; charset=UTF-8"
            }
            return mediaType;
        }

        private HttpURLConnection getConnection(METHOD method) throws IOException {
            if (uri == null) {
                uri = uriBuilder.build();
            }

            URL url = uri.toURL();
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            if ("https".equals(url.getProtocol()) && sslContext != null) {
                ((HttpsURLConnection) con).setSSLSocketFactory(sslContext.getSocketFactory());
                if (hostnameVerifier != null) {
                    ((HttpsURLConnection) con).setHostnameVerifier(hostnameVerifier);
                }
            }
            con.setInstanceFollowRedirects(false);
            con.setConnectTimeout(CONNECT_TIMEOUT * 1000);

            // set headers
            headers.forEach((key, value) -> {
                if (value != null) {
                    con.setRequestProperty(key, value.toString());
                }
            });

            con.setRequestMethod(method.name());
            switch (method) {
                case POST:
                case PUT:
                    if (USE_CHUNCKED_STREAM) {
                        con.setChunkedStreamingMode(0); // default=4096
                    }
                    con.setDoOutput(true);
                    break;
                default:
                    break;
            }
            return con;
        }

        public Response get() throws IOException {
            HttpURLConnection con = getConnection(METHOD.GET);
            con.connect();
            return new Response(con, encoding);
        }

        public Response delete() throws IOException {
            HttpURLConnection con = getConnection(METHOD.DELETE);
            con.connect();
            return new Response(con, encoding);
        }

        public Response post(Consumer<OutputStream> consumer) throws IOException {
            HttpURLConnection con = getConnection(METHOD.POST);
            con.connect();
            try (OutputStream os = con.getOutputStream()) {
                consumer.accept(os);
            }
            return new Response(con, encoding);
        }

        public Response post(Supplier<InputStream> supplier) throws Exception {
            return post(supplier.get());
        }

        public Response post(InputStream is) throws IOException {
            HttpURLConnection con = getConnection(METHOD.POST);
            con.connect();
            try (is; OutputStream os = con.getOutputStream()) {
                is.transferTo(os);
            }
            return new Response(con, encoding);
        }

        public Response post(byte[] bytes) throws IOException {
            HttpURLConnection con = getConnection(METHOD.POST);
            con.connect();
            try (OutputStream os = con.getOutputStream()) {
                os.write(bytes);
            }
            return new Response(con, encoding);
        }

        public Response post(String content) throws IOException {
            HttpURLConnection con = getConnection(METHOD.POST);
            con.connect();
            try (OutputStreamWriter osw = encoding != null
                    ? new OutputStreamWriter(con.getOutputStream(), encoding)
                    : new OutputStreamWriter(con.getOutputStream())) {
                osw.write(content);
            }
            return new Response(con, encoding);
        }

        public Response put(Consumer<OutputStream> consumer) throws IOException {
            HttpURLConnection con = getConnection(METHOD.PUT);
            con.connect();
            try (OutputStream os = con.getOutputStream()) {
                consumer.accept(os);
            }
            return new Response(con, encoding);
        }

        public final Response put(Supplier<InputStream> supplier) throws Exception {
            return put(supplier.get());
        }

        public Response put(InputStream is) throws IOException {
            HttpURLConnection con = getConnection(METHOD.PUT);
            con.connect();
            try (is; OutputStream os = con.getOutputStream()) {
                is.transferTo(os);
            }
            return new Response(con, encoding);
        }

        public Response put(byte[] bytes) throws IOException {
            HttpURLConnection con = getConnection(METHOD.PUT);
            con.connect();
            try (OutputStream os = con.getOutputStream()) {
                os.write(bytes);
            }
            return new Response(con, encoding);
        }

        public Response put(String content) throws IOException {
            HttpURLConnection con = getConnection(METHOD.PUT);
            con.connect();
            try (OutputStreamWriter osw = encoding != null
                    ? new OutputStreamWriter(con.getOutputStream(), encoding)
                    : new OutputStreamWriter(con.getOutputStream())) {
                osw.write(content);
            }
            return new Response(con, encoding);
        }

    }

    public static class Response implements AutoCloseable {

        protected Charset encoding;
        private final HttpURLConnection con;

        private Response(HttpURLConnection con, Charset encoding) {
            this.con = con;
            this.encoding = encoding;
        }

        public final Response utf8() {
            encoding = StandardCharsets.UTF_8;
            return this;
        }

        public final Response encoding(Charset encoding) {
            this.encoding = encoding;
            return this;
        }

        public final <E> E body(Class<E> clazz) throws IOException {
            InputStream is = getInputStream();
            if (InputStream.class.equals(clazz)) {
                return (E) is;
            } else if (String.class.equals(clazz)) {
                try (is) {
                    return encoding != null
                            ? (E) new String(is.readAllBytes(), encoding)
                            : (E) new String(is.readAllBytes());
                }
            } else if (byte[].class.equals(clazz)) {
                try (is) {
                    return (E) is.readAllBytes();
                }
            }
            throw new IllegalArgumentException();
        }

        public final int checkHttpStatus() throws Exception {
            int status = statusCode();
            if (status / 100 != 2) {
                String msg = "HTTP" + String.valueOf(status);
                throw new Exception(msg);
            }
            return status;
        }

        @Override
        public final void close() throws Exception {
            InputStream is = getInputStream();
            if (is != null) {
                is.close();
            }
        }

        protected InputStream getInputStream() throws IOException {
            return statusCode() < 400 ? con.getInputStream() : con.getErrorStream();
        }

        public int statusCode() throws IOException {
            return con.getResponseCode();
        }

        public String getHeaderFirstValue(String key) {
            List<String> values = con.getHeaderFields().get(key);
            return values != null ? values.stream().findFirst().orElse(null) : null;
        }

        public String contentType() {
            return getHeaderFirstValue(CONTENT_TYPE);
        }
    }

}
