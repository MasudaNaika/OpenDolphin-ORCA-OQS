package open.dolphin.oqs.densho;

import java.awt.Component;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.smartcardio.Card;
import javax.smartcardio.CardChannel;
import javax.smartcardio.CardException;
import javax.smartcardio.CardTerminal;
import javax.smartcardio.CommandAPDU;
import javax.smartcardio.ResponseAPDU;
import javax.smartcardio.TerminalFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

/**
 * HPKICardReader.
 *
 * @author masuda, Masudana Ika
 */
public class HPKICardReader implements AutoCloseable {

    private static final String HEX_SIGNATURE_AP_HPKI = "E828BD080FA000000391000000000001";
    private static final byte[] DF_SIGNATURE_AP_HPKI = HexFormat.of()
            .parseHex(HEX_SIGNATURE_AP_HPKI);

    private static final byte[] EF_CD = {0x00, 0x04};
    private static final byte[] WEF_CD = {0x00, 0x16};
    private static final byte[] IEF_PrKD = {0x00, 0x0C};
    private static final byte VERIFY_P1 = 0x00;
    private static final byte VERIFY_P2 = (byte) 0x88;

    private static final Map<String, HPKICardInfo> CARD_CACHE = new HashMap<>();
    private static final AtomicBoolean BUSY_FLG = new AtomicBoolean();
    private static final boolean DEBUG = false;

    private Card card;

    private HPKICardReader() {
    }

    // カードリーダーの初期化
    private void init() throws CardException, IOException {
        try {
            TerminalFactory factory = TerminalFactory.getDefault();
            List<CardTerminal> terminals = factory.terminals().list();
            CardTerminal terminal = terminals.get(0);
            card = terminal.connect("*");
        } catch (CardException ex) {
            throw new CardException("カードリーダーに接続できません。");
        }
    }

    @Override
    public void close() throws Exception {
        if (card != null) {
            card.disconnect(false);
        }
        BUSY_FLG.set(false);
    }

    public static HPKICardReader newReader() throws Exception {
        if (BUSY_FLG.get()) {
            throw new CardException("The card reader is currently busy.");
        } else {
            HPKICardReader reader = new HPKICardReader();
            reader.init();
            BUSY_FLG.set(true);
            return reader;
        }
    }

    // HPKIカード情報を読み込み必要ならPIN入力させる
    public static HPKICardInfo askSignaturePIN(Component parent) throws Exception {

        HPKICardInfo cardInfo;
        try (HPKICardReader reader = HPKICardReader.newReader()) {
            // HPKIカードの情報を取得
            cardInfo = reader.getCardInfo();
            // PIN照合済みであればそれを利用する
            if (cardInfo.getPin() != null) {
                return cardInfo;
            }
        }

        // PIN入力ダイアログで入力する
        String msg = String.format("%s - %s (残:%d)", cardInfo.getLicenseId(),
                cardInfo.getDoctorName(), cardInfo.getAllowedRetry());
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel(msg));
        JPasswordField jpf = new JPasswordField(10);
        final char echoChar = jpf.getEchoChar();
        jpf.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                jpf.setEchoChar(echoChar);
                super.mouseReleased(e);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                jpf.setEchoChar((char) 0);
                super.mousePressed(e);
            }
        });
        panel.add(jpf);

        Toolkit.getDefaultToolkit().beep();
        int selection = JOptionPane.showConfirmDialog(parent,
                panel, "HPKIカードの署名用PINを入力してください(４文字以上)",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (selection != JOptionPane.OK_OPTION) {
            return null;
        }

        // PIN照合する
        try (HPKICardReader reader = HPKICardReader.newReader()) {
            String pin = String.valueOf(jpf.getPassword());
            boolean verified = reader.verifyPIN(pin);
            if (verified) {
                // Verify成功したらCardInfoにPINを設定
                cardInfo.setPin(pin);
                return cardInfo;
            } else {
                // Verify失敗したらCardInfoからPINを消去
                cardInfo.setPin(null);
                Toolkit.getDefaultToolkit().beep();
                JOptionPane.showMessageDialog(parent,
                        "PINが異なります。", "HPKIカード", JOptionPane.ERROR_MESSAGE);
            }
        }
        throw new CardException("HPKIカードエラー");

    }

    // xmlの署名を作成する
    public static byte[] getHPKISignature(HPKICardInfo cardInfo, byte[] signedInfoXml) throws Exception {
        try (HPKICardReader cardReader = HPKICardReader.newReader()) {
            return cardReader.getSignature(cardInfo, signedInfoXml);
        }
    }

    // 署名APを選択
    private void selectSignatureDF() throws Exception {

        CardChannel channel = card.getBasicChannel();
        CommandAPDU cmd = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, DF_SIGNATURE_AP_HPKI, 256);
        ResponseAPDU res = transmit(channel, cmd);

        byte[] resBytes = res.getData();
        if (resBytes.length < DF_SIGNATURE_AP_HPKI.length
                || !Arrays.equals(resBytes, resBytes.length - DF_SIGNATURE_AP_HPKI.length, resBytes.length,
                        DF_SIGNATURE_AP_HPKI, 0, DF_SIGNATURE_AP_HPKI.length)) {
            throw new CardException("HPKIカードであるか確認してください。");
        }
    }

    // 医籍番号・氏名・PIN・公開鍵を収集する
    private HPKICardInfo getCardInfo() throws Exception {

        // 署名APを選択
        selectSignatureDF();
        
        CardChannel channel = card.getBasicChannel();
        CommandAPDU cmd;
        ResponseAPDU res;

        // EF.CDを読み込む。これのSHA-256のBase64をHPKIカードの識別子とする。
        cmd = new CommandAPDU(0x00, 0xA4, 0x02, 0x0C, EF_CD);
        transmit(channel, cmd);
        cmd = new CommandAPDU(0x00, 0xB0, 0x00, 0x00, 256);
        res = transmit(channel, cmd);
        
        byte[] efCD = res.getData();
        String digest = getDigest(efCD);
        HPKICardInfo cardInfo = CARD_CACHE.get(digest);
        if (cardInfo != null) {
            return cardInfo;
        }

        // 署名証明書を取得する
        cmd = new CommandAPDU(0x00, 0xA4, 0x02, 0x0C, WEF_CD);
        transmit(channel, cmd);
        // current EFからまず256bytes読み込んでDER長を取得する
        cmd = new CommandAPDU(0x00, 0xB0, 0x00, 0x00, 256);
        res = transmit(channel, cmd);

        byte[] bytes = res.getData();
        int derLength = getDerTotalLength(bytes);

        // 残りをCurrent EFから読み込む
        int offset = bytes.length;
        byte[] certBytes = new byte[derLength];
        if (derLength > offset) {
            cmd = new CommandAPDU(0x00, 0xB0, (offset & 0x7FF) >> 8, offset & 0xFF, derLength - offset);
            res = transmit(channel, cmd);
            System.arraycopy(bytes, 0, certBytes, 0, offset);
            System.arraycopy(res.getData(), 0, certBytes, offset, derLength - offset);
        } else {
            System.arraycopy(bytes, 0, certBytes, 0, derLength);
        }

        // CardInfoを新規に作成し設定していく
        cardInfo = new HPKICardInfo();
        cardInfo.setX509certs(certBytes);

        ByteArrayInputStream bais = new ByteArrayInputStream(certBytes);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        X509Certificate cert = (X509Certificate) cf.generateCertificate(bais);

        // 有効期限チェック
        try {
            cert.checkValidity();
        } catch (CertificateExpiredException | CertificateNotYetValidException ex) {
            throw new CardException("HPKIカードの期限が無効です。");
        }

        // 氏名などを取得する
        cardInfo.setCardId(cert.getSerialNumber().longValue());
        String[] tokens1 = cert.getSubjectX500Principal().toString().split(",");
        for (String token1 : tokens1) {
            String[] tokens2 = token1.trim().split("=");
            String key = tokens2[0];
            if (key != null) {
                String value = tokens2[1];
                if ("CN".equals(key)) {
                    cardInfo.setDoctorName(value);
                } else if (key.contains("SERIALNUMBER")) {
                    cardInfo.setLicenseId(value);
                }
            }
        }

        // 残リトライを取得する
        cmd = new CommandAPDU(0x00, 0x20, VERIFY_P1, VERIFY_P2);
        res = transmit(channel, cmd);
        if (res.getSW1() == 0x63) {
            cardInfo.setAllowedRetry(res.getSW2() & 0x0F);
        } else {
            throw new CardException("PINにアクセスできません。");
        }

        // HPKICardInfoをキャッシュに登録する。EF.CD内容をKEYとする。
        CARD_CACHE.put(digest, cardInfo);

        return cardInfo;

    }
    
    private boolean verifyPIN(String pin) throws Exception {

        if (pin == null || pin.isEmpty()) {
            return false;
        }

        // 署名APを選択
        selectSignatureDF();

        // verify PIN
        CardChannel channel = card.getBasicChannel();
        byte[] pinBytes = pin.getBytes(StandardCharsets.US_ASCII);
        // Verify PIN SHORT_EF_AOD_HPKI(0x08)
        CommandAPDU cmd = new CommandAPDU(0x00, 0x20, VERIFY_P1, VERIFY_P2, pinBytes);
        ResponseAPDU res = transmit(channel, cmd);

        boolean verified = res.getSW1() == 0x90;

        return verified;
    }

    private byte[] getSignature(HPKICardInfo cardInfo, byte[] bytes) throws Exception {

        // Verify PIN
        boolean verified = verifyPIN(cardInfo.getPin());
        if (!verified) {
            throw new CardException("PINが異なります。");
        }

        CardChannel channel = card.getBasicChannel();
        CommandAPDU cmd;
        ResponseAPDU res;

        // MANAGE SECURITY ENVIRONMENT JAHISは81で異なる
        // ISO/IEC 7816-8 MSE SET DST 41-B6-{84-Len-EF_PrKD}
        cmd = new CommandAPDU(0x00, 0x22, 0x41, 0xB6,
                new byte[]{(byte) 0x84, 0x02, IEF_PrKD[0], IEF_PrKD[1]});
        transmit(channel, cmd);

        // COMPUTE DIGITAL SIGNATURE
        byte[] digest = DigestInfoBuilder.getDigestWithPadding(bytes, "SHA-256");
        cmd = new CommandAPDU(0x00, 0x2A, 0x9E, 0x9A, digest, 65536);
        res = transmit(channel, cmd);

        return res.getData();

    }

    private ResponseAPDU transmit(CardChannel channel, CommandAPDU cmd) throws CardException {

        debug("APDU:" + HexFormat.ofDelimiter(" ").formatHex(cmd.getBytes()));

        ResponseAPDU ret = channel.transmit(cmd);
        int sw = ret.getSW();
        if (sw != 0x9000) {
            debug(getResponseMessage(sw));
        }
        return ret;
    }

    private int getDerTotalLength(byte[] data) {
        if (data[0] != 0x30) {
            throw new IllegalArgumentException("DERのSEQUENCEタグが見つかりません (0x30 expected)");
        }
        int lengthByte = data[1] & 0xFF;
        if ((lengthByte & 0x80) == 0) {
            // 短い形式（lengthByte自体が長さ）
            return 2 + lengthByte;
        } else {
            // 長い形式
            int numBytes = lengthByte & 0x7F;
            int length = 0;
            for (int i = 0; i < numBytes; ++i) {
                length = (length << 8) + (data[2 + i] & 0xFF);
            }
            return 2 + numBytes + length;
        }
    }
    
    private String getDigest(byte[] bytes) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
        return Base64.getEncoder().encodeToString(digest);
    }

    private void debug(String msg) {
        if (DEBUG) {
            System.out.println(msg);
        }
    }

    private String getResponseMessage(int sw) {

        int sw1 = (sw >> 8) & 0xFF;
        int sw2 = sw & 0xff;

        if (sw1 == 0x90 && sw2 == 0x00) {
            return "正常終了";
        }

        if (sw1 == 0x62) {
            return switch (sw2) {
                case 0x81 ->
                    "出力データに異常がある";
                case 0x83 ->
                    "DFが閉塞している";
                default ->
                    "警告処理。不揮発性メモリの状態が変化していない";
            };
        }
        if (sw1 == 0x63) {
            return switch (sw2) {
                case 0x00 ->
                    "照合不一致である";
                case 0x81 ->
                    "ファイルが今回の書き込みによっていっぱいになった";
                default -> {
                    if (sw2 >= 0xC0 && sw2 <= 0xCF) {
                        yield String.format("照合不一致である。残りの再試行回数(%d)。", sw2 & 0x0f);
                    } else {
                        yield "警告処理。不揮発性メモリの状態が変化している";
                    }
                }
            };
        }
        if (sw1 == 0x64) {
            return switch (sw2) {
                case 0x00 ->
                    "ファイル制御情報に異常がある";
                default ->
                    "不揮発性メモリの状態が変化していない";
            };
        }
        if (sw1 == 0x65) {
            return switch (sw2) {
                case 0x00 ->
                    "メモリへの書き込みが失敗した";
                default ->
                    "不揮発性メモリの状態が変化していない";
            };
        }
        if (sw1 == 0x67 && sw2 == 0x00) {
            return "Lc/Leフィールドが間違っている";
        }

        if (sw1 == 0x68) {
            return switch (sw2) {
                case 0x81 ->
                    "指定された論理チャンネル番号によるアクセス機能を提供しない";
                case 0x82 ->
                    "CLAバイトで指定されたセキュアメッセージング機能を提供しない";
                default ->
                    "CLAの機能が提供されない";
            };
        }

        if (sw1 == 0x69) {
            return switch (sw2) {
                case 0x81 ->
                    "ファイル構造と矛盾したコマンドである";
                case 0x82 ->
                    "セキュリティステータスが満足されない";
                case 0x83 ->
                    "認証方法を受け付けない";
                case 0x84 ->
                    "参照されたIEFが閉塞している";
                case 0x85 ->
                    "コマンドの使用条件が満足されない";
                case 0x86 ->
                    "ファイルが存在しない";
                case 0x87 ->
                    "セキュアメッセージングに必要なデータオブジェクトが存在しない";
                case 0x88 ->
                    "セキュアメッセージング関連エラー";
                default ->
                    "コマンドは許されない";
            };
        }

        if (sw1 == 0x6a) {
            return switch (sw2) {
                case 0x80 ->
                    "データフィールドのタグが正しくない";
                case 0x81 ->
                    "機能が提供されていない";
                case 0x82 ->
                    "ファイルが存在しない";
                case 0x83 ->
                    "アクセス対象のレコードがない";
                case 0x84 ->
                    "ファイル内に十分なメモリ容量がない";
                case 0x85 ->
                    "Lcの値がTLV構造に矛盾している";
                case 0x86 ->
                    "P1 - P2の値が正しくない";
                case 0x87 ->
                    "Lcの値がP1 - P2に矛盾している";
                case 0x88 ->
                    "参照された鍵が正しく設定されていない";
                default ->
                    "間違ったパラメータP1,P2";
            };
        }
        if (sw1 == 0x6b && sw2 == 0x00) {
            return "EF範囲外にオフセット指定した";
        }
        if (sw1 == 0x6d && sw2 == 0x00) {
            return "INSが提供されていない";
        }
        if (sw1 == 0x6e && sw2 == 0x00) {
            return "CLAが提供されていない";
        }
        if (sw1 == 0x6f && sw2 == 0x00) {
            return "自己診断異常";
        }
        return "不明なエラー";
    }

}
