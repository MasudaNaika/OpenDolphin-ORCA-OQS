package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋状況及び調剤結果要求（処方箋ID） EPS-IF-217 EPSsiDIM06req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_217 {

    public EPS_IF_217() {
    }

    /**
     * メッセージヘッダ部.
     */
    private MessageHeader MessageHeader;

    /**
     * メッセージボディ部.
     */
    private MessageBody MessageBody;

    public MessageHeader getMessageHeader() {
        if (MessageHeader == null) {
            MessageHeader = new MessageHeader();
        }
        return MessageHeader;
    }

    public void setMessageHeader(MessageHeader MessageHeader) {
        this.MessageHeader = MessageHeader;
    }

    public MessageBody getMessageBody() {
        if (MessageBody == null) {
            MessageBody = new MessageBody();
        }
        return MessageBody;
    }

    public void setMessageBody(MessageBody MessageBody) {
        this.MessageBody = MessageBody;
    }

    /**
     * メッセージヘッダ部.
     */
    public static class MessageHeader {

        public MessageHeader() {
        }

        /**
         * MedicalInstitutionCode.
         * 医療機関コード
         * 保険医療機関について定められた10桁のコード
         * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））半角。
         */
        private String MedicalInstitutionCode;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）要求ファイルに設定した値が結果ファイルで返却される。
         * 既存システムで固有に管理する項目で対となる要求ファイルと結果ファイルを紐付することが可能
         */
        private String ArbitraryFileIdentifier;

        public String getMedicalInstitutionCode() {
            return MedicalInstitutionCode;
        }

        public void setMedicalInstitutionCode(String MedicalInstitutionCode) {
            this.MedicalInstitutionCode = MedicalInstitutionCode;
        }

        public String getArbitraryFileIdentifier() {
            return ArbitraryFileIdentifier;
        }

        public void setArbitraryFileIdentifier(String ArbitraryFileIdentifier) {
            this.ArbitraryFileIdentifier = ArbitraryFileIdentifier;
        }

    }

    /**
     * メッセージボディ部.
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * PrescriptionId.
         * 処方箋ID
         * 処方箋情報を一意に決定する文字列（UUID)半角。
         */
        private String PrescriptionId;

        /**
         * RefillSupported.
         * リフィル対応済みフラグ
         * リフィル対応済みの医療機関か否かを示す
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD008]を参照
         * ※当該タグが省略の場合はリフィル未対応医療機関とする。
         * 
         * リフィル未対応の医療機関の場合、EPS-IF-218-1で定義するレイアウトで結果を返却する。
         * リフィル対応済み医療機関の場合、EPS-IF-218-2で定義するレイアウトで結果を返却する。
         */
        private String RefillSupported;

        public String getPrescriptionId() {
            return PrescriptionId;
        }

        public void setPrescriptionId(String PrescriptionId) {
            this.PrescriptionId = PrescriptionId;
        }

        public String getRefillSupported() {
            return RefillSupported;
        }

        public void setRefillSupported(String RefillSupported) {
            this.RefillSupported = RefillSupported;
        }

    }

}
