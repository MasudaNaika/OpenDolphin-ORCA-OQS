package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 資格確認要求 OQS-IF-001 OQSsiquc01req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class OQS_IF_001 {

    public OQS_IF_001() {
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
         * QualificationConfirmationDate (YYYYMMDD).
         * 資格確認日
         * 保険資格を確認する日付
         * ※初診・再診では本日日付、後日精算では受診日を設定する。
         */
        private String QualificationConfirmationDate;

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
         * 既存システムで固有に管理する項目で対となる要求ファイルと結果ファイルを紐付することが可能。
         */
        private String ArbitraryFileIdentifier;

        public String getQualificationConfirmationDate() {
            return QualificationConfirmationDate;
        }

        public void setQualificationConfirmationDate(String QualificationConfirmationDate) {
            this.QualificationConfirmationDate = QualificationConfirmationDate;
        }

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
         * QualificationConfirmSearchInfo.
         * 資格確認照会用情報
         */
        private QualificationConfirmSearchInfo QualificationConfirmSearchInfo;

        /**
         * PrescriptionIssueSelect.
         * 処方箋発行形態
         * 患者が選択した処方箋の発行形態
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD017]を参照来院時等に患者が選択した処方箋発行形態。
         * 資格確認時に処方箋発行形態を選択していただく医療機関では患者が選択した処方箋発行形態を設定する。
         * 資格確認時に処方箋発行形態を選択しない医療機関では省略可能。
         */
        private String PrescriptionIssueSelect;

        public QualificationConfirmSearchInfo getQualificationConfirmSearchInfo() {
            return QualificationConfirmSearchInfo;
        }

        public void setQualificationConfirmSearchInfo(QualificationConfirmSearchInfo QualificationConfirmSearchInfo) {
            this.QualificationConfirmSearchInfo = QualificationConfirmSearchInfo;
        }

        public String getPrescriptionIssueSelect() {
            return PrescriptionIssueSelect;
        }

        public void setPrescriptionIssueSelect(String PrescriptionIssueSelect) {
            this.PrescriptionIssueSelect = PrescriptionIssueSelect;
        }

        /**
         * 資格確認照会用情報.
         */
        public static class QualificationConfirmSearchInfo {

            public QualificationConfirmSearchInfo() {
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
             * Birthdate (YYYYMMDD).
             * 生年月日
             * 券面の生年月日
             */
            private String Birthdate;

            /**
             * LimitApplicationCertificateRelatedConsFlg.
             * 限度額適用認定証提供同意フラグ
             * 限度額適用認定証の情報について、患者の提供同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD001]を参照限度額適用認定証関連情報の開示に係る同意有無を設定する。
             * ※医療扶助の場合、0：未同意を設定する。
             */
            private String LimitApplicationCertificateRelatedConsFlg;

            /**
             * ArbitraryIdentifier.
             * 任意のファイル識別子（医療機関固有項目）
             * 医療機関ごとに使用できる項目（使用は任意）要求ファイルの明細ごとに設定した値が結果ファイルの明細で返却される。
             * 既存システムで固有に管理する項目で対となる要求ファイルの明細と結果ファイルの明細を紐付することが可能。
             */
            private String ArbitraryIdentifier;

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

            public String getBirthdate() {
                return Birthdate;
            }

            public void setBirthdate(String Birthdate) {
                this.Birthdate = Birthdate;
            }

            public String getLimitApplicationCertificateRelatedConsFlg() {
                return LimitApplicationCertificateRelatedConsFlg;
            }

            public void setLimitApplicationCertificateRelatedConsFlg(String LimitApplicationCertificateRelatedConsFlg) {
                this.LimitApplicationCertificateRelatedConsFlg = LimitApplicationCertificateRelatedConsFlg;
            }

            public String getArbitraryIdentifier() {
                return ArbitraryIdentifier;
            }

            public void setArbitraryIdentifier(String ArbitraryIdentifier) {
                this.ArbitraryIdentifier = ArbitraryIdentifier;
            }

        }

    }

}
