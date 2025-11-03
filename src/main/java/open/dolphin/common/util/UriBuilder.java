package open.dolphin.common.util;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 *
 * @author masuda, Masudana Ika
 */
public class UriBuilder {

    private Map<String, List<String>> queryParams;
    private List<String> pathParams;
    private String baseUrl;
    private String path;
    private String fragment;

    public UriBuilder setBaseUrl(String baseUrl) {
        this.baseUrl = trimSlash(baseUrl);
        return this;
    }

    public UriBuilder path(String path) {
        this.path = trimSlash(path);
        return this;
    }

    public UriBuilder pathParam(String pathParam) {
        if (pathParam != null) {
            if (pathParams == null) {
                pathParams = new ArrayList<>();
            }
            pathParams.add(urlEncode(trimSlash(pathParam)));
        }
        return this;
    }

    public UriBuilder fragment(String fragment) {
        this.fragment = urlEncode(fragment);
        return this;
    }

    public UriBuilder queryParam(String key, Object obj) {

        key = urlEncode(key);

        if (key == null) {
            if (queryParams != null) {
                queryParams.remove(key);
            }
        } else if (obj != null) {
            if (queryParams == null) {
                queryParams = new LinkedHashMap<>();
            }
            List<String> values = queryParams.get(key);
            if (values == null) {
                values = new ArrayList<>();
                queryParams.put(key, values);
            }
            String value = urlEncode(String.valueOf(obj));
            values.add(value);
        }

        return this;
    }

    public URI build() {

        StringBuilder sb = new StringBuilder();
        if (baseUrl != null) {
            sb.append(baseUrl);
            if (path != null && !path.isEmpty()) {
                sb.append('/').append(path);
            }
        } else {
            if (path != null && !path.isEmpty()) {
                sb.append(path);
            }
        }
        if (pathParams != null && !pathParams.isEmpty()) {
            for (String pathParam : pathParams) {
                sb.append('/').append(pathParam);
            }
        }
        if (queryParams != null && !queryParams.isEmpty()) {
            boolean first = true;
            for (Map.Entry<String, List<String>> entry : queryParams.entrySet()) {
                List<String> values = entry.getValue();
                if (values != null && !values.isEmpty()) {
                    for (String value : values) {
                        if (value != null) {
                            if (first) {
                                sb.append('?');
                                first = false;
                            } else {
                                sb.append('&');
                            }
                            sb.append(entry.getKey()).append('=').append(value);
                        }
                    }
                }
            }
        }
        if (fragment != null) {
            sb.append('#').append(fragment);
        }
        return URI.create(sb.toString());
    }

    private String trimSlash(String str) {
        if (str == null) {
            return null;
        }
        int from = str.startsWith("/") ? 1 : 0;
        int to = str.endsWith("/") ? str.length() - 1 : str.length();
        return str.substring(from, to);
    }

    public static <V extends Object> URI buildURI(String path, Map<String, List<V>> queries) {
        UriBuilder builder = new UriBuilder();
        builder.path(path);
        for (Map.Entry<String, List<V>> entry : queries.entrySet()) {
            for (V obj : entry.getValue()) {
                builder.queryParam(entry.getKey(), obj);
            }
        }
        return builder.build();
    }

    public static String urlEncode(String url) {
        return urlEncode(url, false);
    }

    public static String urlEncode(String url, boolean omitUrlReserved) {
        return url != null
                ? url.codePoints()
                        .mapToObj(cp -> codePointToUrlSafeString(cp, omitUrlReserved))
                        .collect(Collectors.joining())
                : null;
    }

    private static final IntPredicate URL_RESERVED = test
            -> IntStream.of(
                    '%', '!', '#', '$', '&', '\'', '(', ')', '*', '+',
                    ',', '/', ':', ';', '=', '?', '@', '[', ']')
                    .anyMatch(c -> c == test);

    private static String codePointToUrlSafeString(int cp, boolean omitUrlReserved) {
        boolean noConv = ('0' <= cp && cp <= '9')
                || ('A' <= cp && cp <= 'Z')
                || ('a' <= cp && cp <= 'z')
                || '-' == cp || '.' == cp || '_' == cp || '~' == cp
                || (omitUrlReserved && URL_RESERVED.test(cp));
        String str = Character.toString(cp);
        return noConv ? str
                : HexFormat.of().withUpperCase().withPrefix("%")
                        .formatHex(str.getBytes(StandardCharsets.UTF_8));
    }

}
