package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋変更要求 EPS-IF-205 EPSsiPIR03req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_205 {

    public EPS_IF_205() {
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
         * 変更対象の処方箋情報を一意に決定する文字列（UUID)半角。
         */
        private String PrescriptionId;

        /**
         * PrescriptionInfo.
         * 処方箋情報
         * 変更内容を記載した電子処方箋ファイルまたは処方箋情報提供ファイル（XML）をbase64エンコードした文字列エンコード前のレイアウト詳細は「電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）」を参照
         */
        private String PrescriptionInfo;

        /**
         * IssueType.
         * 処方箋発行形態
         * 実際に発行する処方箋の形態を表す
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD017]を参照
         */
        private String IssueType;

        public String getPrescriptionId() {
            return PrescriptionId;
        }

        public void setPrescriptionId(String PrescriptionId) {
            this.PrescriptionId = PrescriptionId;
        }

        public String getPrescriptionInfo() {
            return PrescriptionInfo;
        }

        public void setPrescriptionInfo(String PrescriptionInfo) {
            this.PrescriptionInfo = PrescriptionInfo;
        }

        public String getIssueType() {
            return IssueType;
        }

        public void setIssueType(String IssueType) {
            this.IssueType = IssueType;
        }

    }

}
