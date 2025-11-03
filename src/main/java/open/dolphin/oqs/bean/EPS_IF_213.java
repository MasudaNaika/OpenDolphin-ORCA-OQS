package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋状況及び調剤結果リスト要求 EPS-IF-213 EPSsiDIM04req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_213 {

    public EPS_IF_213() {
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
         * DispensingResultListStartDate (YYYYMMDDhhmmss).
         * 調剤結果リスト取得開始日時
         * 調剤結果リストの取得期間を指定するための開始日時
         * ※当該指定日時以降を取得対象とする（指定した秒を含む）。
         */
        private String DispensingResultListStartDate;

        /**
         * DispensingResultListEndDate (YYYYMMDDhhmmss).
         * 調剤結果リスト取得終了日時
         * 調剤結果リストの取得期間を指定するための終了日時
         * ※当該指定日時より前を取得対象とする（指定した秒は含まれない）。＜使用例＞
         * 2013年1月1日分をすべて取得したい場合は以下を設定する。
         * 調剤結果リスト取得開始日時：
         * 20130101000000
         * 調剤結果リスト取得終了日時：
         * 20130102000000
         */
        private String DispensingResultListEndDate;

        public String getDispensingResultListStartDate() {
            return DispensingResultListStartDate;
        }

        public void setDispensingResultListStartDate(String DispensingResultListStartDate) {
            this.DispensingResultListStartDate = DispensingResultListStartDate;
        }

        public String getDispensingResultListEndDate() {
            return DispensingResultListEndDate;
        }

        public void setDispensingResultListEndDate(String DispensingResultListEndDate) {
            this.DispensingResultListEndDate = DispensingResultListEndDate;
        }

    }

}
