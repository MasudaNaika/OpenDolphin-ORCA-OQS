package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋ID検索要求（医療機関） EPS-IF-220 EPSsiPIR12req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_220 {

    public EPS_IF_220() {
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
         * InsurerNumber.
         * 保険者番号
         * 券面記載の保険者番号
         * 医療扶助の場合、券面記載の公費負担者番号保険者番号が8桁に満たない場合は、先頭からスペースを記録し、8桁で設定する。
         */
        private String InsurerNumber;

        /**
         * InsuredCardSymbol.
         * 被保険者証記号
         * 券面記載の被保険者証記号全半角。
         * ※医療扶助の場合、設定しない（出現しない）。
         */
        private String InsuredCardSymbol;

        /**
         * InsuredIdentificationNumber.
         * 被保険者証番号
         * 券面記載の被保険者証番号
         * 医療扶助の場合、券面記載の受給者番号（7桁固定）
         */
        private String InsuredIdentificationNumber;

        /**
         * InsuredBranchNumber.
         * 被保険者証枝番
         * 加入者の被保険者証記号・番号単位に設定した枝番（2桁の番号）※医療扶助の場合、設定しない（出現しない）。
         */
        private String InsuredBranchNumber;

        /**
         * IssueDateFrom (YYYYMMDD).
         * 処方箋交付年月日（FROM）
         * 処方箋交付年月日の検索開始年月日
         * ※当該指定日以降を取得対象とする（指定した日を含む）半角。
         */
        private String IssueDateFrom;

        /**
         * IssueDateTo (YYYYMMDD).
         * 処方箋交付年月日（TO）
         * 処方箋交付年月日の検索終了年月日
         * ※当該指定日以前を取得対象とする（指定した日を含む）半角。
         */
        private String IssueDateTo;

        public String getInsurerNumber() {
            return InsurerNumber;
        }

        public void setInsurerNumber(String InsurerNumber) {
            this.InsurerNumber = InsurerNumber;
        }

        public String getInsuredCardSymbol() {
            return InsuredCardSymbol;
        }

        public void setInsuredCardSymbol(String InsuredCardSymbol) {
            this.InsuredCardSymbol = InsuredCardSymbol;
        }

        public String getInsuredIdentificationNumber() {
            return InsuredIdentificationNumber;
        }

        public void setInsuredIdentificationNumber(String InsuredIdentificationNumber) {
            this.InsuredIdentificationNumber = InsuredIdentificationNumber;
        }

        public String getInsuredBranchNumber() {
            return InsuredBranchNumber;
        }

        public void setInsuredBranchNumber(String InsuredBranchNumber) {
            this.InsuredBranchNumber = InsuredBranchNumber;
        }

        public String getIssueDateFrom() {
            return IssueDateFrom;
        }

        public void setIssueDateFrom(String IssueDateFrom) {
            this.IssueDateFrom = IssueDateFrom;
        }

        public String getIssueDateTo() {
            return IssueDateTo;
        }

        public void setIssueDateTo(String IssueDateTo) {
            this.IssueDateTo = IssueDateTo;
        }

    }

}
