package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 重複投薬等チェック要求（確定前院内処方等情報） EPS-IF-409 EPSsiDMP04req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_409 {

    public EPS_IF_409() {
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
         * （都道府県番号（2桁）＋点数表番号（1桁）＋医療機関コード（7桁））半角。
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
         * InPrescriptionInfo.
         * 確定前院内処方等情報
         * 記録条件仕様に従い作成された確定前院内処方等情報のCSVファイルをbase64エンコードした文字列デコード後の詳細は「電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）」を参照
         */
        private String InPrescriptionInfo;

        /**
         * SameMedicalInstitutionAlertFlg.
         * 同一処方箋発行医療機関チェックフラグ
         * 同一処方箋発行医療機関のデータをチェック対象にするか否かを表す。
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD001]を参照
         * ※省略された場合は同一処方箋発行医療機関のデータを重複投薬等チェックの対象にしない
         */
        private String SameMedicalInstitutionAlertFlg;

        /**
         * OralBrowsingConsent.
         * 口頭同意区分
         * 患者からの口頭等による重複投薬等チェックの過去の処方/調剤結果/院内処方等情報表示同意の取得有無を示す
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD007]を参照
         * ※当該タグが省略の場合は口頭等による同意を得ていないものとする。
         * 
         * 口頭等による同意を得ている場合（当該タグが1の場合）、同意ありとして処理する。
         */
        private String OralBrowsingConsent;

        public String getInPrescriptionInfo() {
            return InPrescriptionInfo;
        }

        public void setInPrescriptionInfo(String InPrescriptionInfo) {
            this.InPrescriptionInfo = InPrescriptionInfo;
        }

        public String getSameMedicalInstitutionAlertFlg() {
            return SameMedicalInstitutionAlertFlg;
        }

        public void setSameMedicalInstitutionAlertFlg(String SameMedicalInstitutionAlertFlg) {
            this.SameMedicalInstitutionAlertFlg = SameMedicalInstitutionAlertFlg;
        }

        public String getOralBrowsingConsent() {
            return OralBrowsingConsent;
        }

        public void setOralBrowsingConsent(String OralBrowsingConsent) {
            this.OralBrowsingConsent = OralBrowsingConsent;
        }

    }

}
