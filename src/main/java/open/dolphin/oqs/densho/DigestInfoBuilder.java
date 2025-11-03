package open.dolphin.oqs.densho;

import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Map;

/**
 * DigestInfoBuilder.
 * 
 * @author masuda, Masudana Ika
 */
public class DigestInfoBuilder {

    // 各ハッシュアルゴリズムに対応するDERプレフィックス
    private static final Map<String, byte[]> DIGEST_INFO_PREFIXES = Map.ofEntries(
            Map.entry("SHA-1",
                    new byte[]{
                        0x30, 0x21,
                        0x30, 0x09,
                        0x06, 0x05,
                        0x2b, 0x0e, 0x03, 0x02, 0x1a,
                        0x05, 0x00,
                        0x04, 0x14
                    // 20-byte hash
                    }),
            Map.entry("SHA-256",
                    new byte[]{
                        0x30, 0x31, // SEQUENCE, LENGTH
                        0x30, 0x0d, // SEQUENCE, LENGTH
                        0x06, 0x09, // OBJECT IDENTIFIER, LENGTH
                        0x60, (byte) 0x86, 0x48, 0x01, 0x65, 0x03, 0x04, 0x02, 0x01,// OID
                        0x05, 0x00, // NULL, NULL parameter
                        0x04, 0x20 // OCTET STRING, HASH LENGTH
                    // 32-byte hash
                    }),
            Map.entry("SHA-384",
                    new byte[]{
                        0x30, 0x41,
                        0x30, 0x0d,
                        0x06, 0x09,
                        0x60, (byte) 0x86, 0x48, 0x01, 0x65, 0x03, 0x04, 0x02, 0x02,
                        0x05, 0x00,
                        0x04, 0x30
                    // 48-byte hash
                    }),
            Map.entry("SHA-512",
                    new byte[]{
                        0x30, 0x51,
                        0x30, 0x0d,
                        0x06, 0x09,
                        0x60, (byte) 0x86, 0x48, 0x01, 0x65, 0x03, 0x04, 0x02, 0x03,
                        0x05, 0x00,
                        0x04, 0x40
                    // 64-byte hash
                    })
    );

    public static byte[] createDigestInfo(byte[] bytes, String hashAlgorithm) throws Exception {
        // ハッシュ生成
        MessageDigest md = MessageDigest.getInstance(hashAlgorithm);
        byte[] hash = md.digest(bytes);

        // プレフィックス取得
        byte[] prefix = DIGEST_INFO_PREFIXES.get(hashAlgorithm.toUpperCase());
        if (prefix == null) {
            throw new IllegalArgumentException("Unsupported hash algorithm: " + hashAlgorithm);
        }

        // DigestInfo = prefix + hash
        byte[] digestInfo = new byte[prefix.length + hash.length];
        System.arraycopy(prefix, 0, digestInfo, 0, prefix.length);
        System.arraycopy(hash, 0, digestInfo, prefix.length, hash.length);

        return digestInfo;
    }

    public static byte[] getDigestWithPadding(byte[] bytes, String hashAlgorithm) throws Exception {
        
        byte[] digest = createDigestInfo(bytes, hashAlgorithm);
        // 00 01 FF..FF 00 DigestInfo PKCS#1 v1.5形式のパディング
        byte[] ret = new byte[256];
        int start = ret.length - digest.length;
        ret[0] = 0;
        ret[1] = 1;
        Arrays.fill(ret, 2, start - 1, (byte) 0xFF);
        ret[start - 1] = 0;
        System.arraycopy(digest, 0, ret, start, digest.length);
        
        return ret;
    }
}
