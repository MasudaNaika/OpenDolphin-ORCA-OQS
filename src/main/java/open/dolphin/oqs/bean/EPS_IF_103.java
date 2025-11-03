package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 重複投薬等チェック結果 EPS-IF-103 EPSsiDMP02res
EPSsiDMP03res
EPSsiDMP04res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_103 {

    public EPS_IF_103() {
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
         * 医療機関ごとに使用できる項目（使用は任意）要求ファイルの情報をそのまま転記する。
         */
        private String ArbitraryFileIdentifier;

        /**
         * CharacterCodeIdentifier.
         * 文字コード識別
         * 結果ファイル出力用の文字コードを指定する識別コード。0（UTF-8）固定とする。
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD005]を参照
         */
        private String CharacterCodeIdentifier;

        /**
         * SegmentOfResult.
         * 処理結果区分
         * ファイル単位で電子処方箋管理サービスの処理結果を表す区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD003]を参照処理結果区分が正常終了を示す場合のみ、メッセージボディ部を返却する。
         */
        private String SegmentOfResult;

        /**
         * ErrorCode.
         * エラーコード
         * 処理結果区分が正常終了以外を示す場合、エラー内容に準ずるコードを設定する。
         * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
         */
        private String ErrorCode;

        /**
         * ErrorMessage.
         * エラーメッセージ
         * 処理結果区分が正常終了以外を示す場合、エラー内容を設定する。全半角。
         */
        private String ErrorMessage;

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

        public String getCharacterCodeIdentifier() {
            return CharacterCodeIdentifier;
        }

        public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
            this.CharacterCodeIdentifier = CharacterCodeIdentifier;
        }

        public String getSegmentOfResult() {
            return SegmentOfResult;
        }

        public void setSegmentOfResult(String SegmentOfResult) {
            this.SegmentOfResult = SegmentOfResult;
        }

        public String getErrorCode() {
            return ErrorCode;
        }

        public void setErrorCode(String ErrorCode) {
            this.ErrorCode = ErrorCode;
        }

        public String getErrorMessage() {
            return ErrorMessage;
        }

        public void setErrorMessage(String ErrorMessage) {
            this.ErrorMessage = ErrorMessage;
        }

    }

    /**
     * メッセージボディ部.
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * ProcessingResultStatus.
         * 処理結果状況
         * 電子処方箋管理サービスシステムの処理結果を表す区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD004]を参照
         */
        private String ProcessingResultStatus;

        /**
         * ProcessingResultCode.
         * 処理結果コード
         * 処理結果状況がエラーを示す場合、エラー内容に準ずるコードを返却する。正常処理を示すコードが設定された場合は、処理状況に付帯情報が存在する時のみコードを返却する。
         * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
         */
        private String ProcessingResultCode;

        /**
         * ProcessingResultMessage.
         * 処理結果メッセージ
         * 処理結果状況がエラーを示す場合、エラー内容を返却する。
         * 処理状況に付帯情報が存在する時のみ、処理結果メッセージを返却する。全半角。
         */
        private String ProcessingResultMessage;

        /**
         * CheckResultBody.
         * 重複投薬等チェック結果情報
         * エラーメッセージ配列
         */
        private CheckResultBody CheckResultBody;

        /**
         * CsvCheckResultBody.
         * CSV形式チェック結果情報
         * CSVの形式チェック結果に関わるエラーメッセージ配列
         */
        private CsvCheckResultBody CsvCheckResultBody;

        public String getProcessingResultStatus() {
            return ProcessingResultStatus;
        }

        public void setProcessingResultStatus(String ProcessingResultStatus) {
            this.ProcessingResultStatus = ProcessingResultStatus;
        }

        public String getProcessingResultCode() {
            return ProcessingResultCode;
        }

        public void setProcessingResultCode(String ProcessingResultCode) {
            this.ProcessingResultCode = ProcessingResultCode;
        }

        public String getProcessingResultMessage() {
            return ProcessingResultMessage;
        }

        public void setProcessingResultMessage(String ProcessingResultMessage) {
            this.ProcessingResultMessage = ProcessingResultMessage;
        }

        public CheckResultBody getCheckResultBody() {
            return CheckResultBody;
        }

        public void setCheckResultBody(CheckResultBody CheckResultBody) {
            this.CheckResultBody = CheckResultBody;
        }

        public CsvCheckResultBody getCsvCheckResultBody() {
            return CsvCheckResultBody;
        }

        public void setCsvCheckResultBody(CsvCheckResultBody CsvCheckResultBody) {
            this.CsvCheckResultBody = CsvCheckResultBody;
        }

        /**
         * 重複投薬等チェック結果情報.
         * エラーメッセージ配列
         */
        public static class CheckResultBody {

            public CheckResultBody() {
            }

            /**
             * InsurerNumber.
             * 保険者番号
             * 確定前処方箋情報の場合、以下の優先度順で有効な資格を1つ設定する
             * 　・保険者番号レコードの保険者番号
             * 　・第一公費レコードの第一公費負担者番号
             * 　・第二公費レコードの第二公費負担者番号
             * 　・第三公費レコードの第三公費負担者番号
             * 確定前調剤結果情報の場合、患者資格情報レコードの保険者番号を設定保険者番号が8桁に満たない場合は、先頭から0を記録し、8桁で設定する。
             */
            private String InsurerNumber;

            /**
             * InsuredIdentificationNumber.
             * 被保険者番号
             * 確定前処方箋情報の場合、以下の優先度順で有効な資格を1つ設定する
             * 　・記号番号レコードの被保険者証番号
             * 　・第一公費レコードの第一公費受給者番号
             * 　・第二公費レコードの第二公費受給者番号
             * 　・第三公費レコードの第三公費受給者番号
             * 確定前調剤結果情報の場合、患者資格情報レコードの被保険者証番号を設定
             */
            private String InsuredIdentificationNumber;

            /**
             * CheckDate.
             * チェック実施日
             * 重複投薬等チェックを実施した日付を設定
             * YYYYMMDD形式
             */
            private String CheckDate;

            /**
             * TargetDate.
             * 今回＿処方箋交付（予定）日
             * チェック対象の薬品の処方箋交付年月日、調剤年月日、院内処方等の場合は処方等年月日を設定
             * YYYYMMDD形式
             */
            private String TargetDate;

            /**
             * TargetMedicalInstitutionName.
             * 今回＿医療機関名称
             * チェック対象の薬品の医療機関名称を設定
             */
            private String TargetMedicalInstitutionName;

            /**
             * CheckResultList.
             * 重複投薬等チェックリスト
             */
            private CheckResultList CheckResultList;

            public String getInsurerNumber() {
                return InsurerNumber;
            }

            public void setInsurerNumber(String InsurerNumber) {
                this.InsurerNumber = InsurerNumber;
            }

            public String getInsuredIdentificationNumber() {
                return InsuredIdentificationNumber;
            }

            public void setInsuredIdentificationNumber(String InsuredIdentificationNumber) {
                this.InsuredIdentificationNumber = InsuredIdentificationNumber;
            }

            public String getCheckDate() {
                return CheckDate;
            }

            public void setCheckDate(String CheckDate) {
                this.CheckDate = CheckDate;
            }

            public String getTargetDate() {
                return TargetDate;
            }

            public void setTargetDate(String TargetDate) {
                this.TargetDate = TargetDate;
            }

            public String getTargetMedicalInstitutionName() {
                return TargetMedicalInstitutionName;
            }

            public void setTargetMedicalInstitutionName(String TargetMedicalInstitutionName) {
                this.TargetMedicalInstitutionName = TargetMedicalInstitutionName;
            }

            public CheckResultList getCheckResultList() {
                return CheckResultList;
            }

            public void setCheckResultList(CheckResultList CheckResultList) {
                this.CheckResultList = CheckResultList;
            }

        }

        /**
         * 重複投薬等チェックリスト.
         */
        public static class CheckResultList {

            public CheckResultList() {
            }

            /**
             * CheckResult.
             * 重複投薬等チェック結果
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<CheckResult> CheckResult;

            public List<CheckResult> getCheckResult() {
                return CheckResult;
            }

            public void setCheckResult(List<CheckResult> CheckResult) {
                this.CheckResult = CheckResult;
            }

        }

        /**
         * 重複投薬等チェック結果.
         */
        public static class CheckResult {

            public CheckResult() {
            }

            /**
             * MessageId.
             * メッセージID（チェック結果内の連番）
             * チェック結果内の連番を1から設定
             */
            private String MessageId;

            /**
             * MessageCategory.
             * メッセージ分類
             * 成分重複の場合、「成分重複」を設定
             * 併用禁忌の場合、チェック対象の医薬品添付文書の記載場所を設定
             */
            private String MessageCategory;

            /**
             * PharmaceuticalsIngredientName.
             * 対象医薬品・成分名称
             * 成分重複の場合、チェック対象の薬品の成分名・投与経路を設定
             * 併用禁忌の場合、チェック対象の薬品の薬品名称を設定
             */
            private String PharmaceuticalsIngredientName;

            /**
             * Message.
             * メッセージ
             * 成分重複の場合、「同一投与経路で成分が重複しています」を設定
             * 併用禁忌の場合、チェック対象の医薬品添付文書の臨床症状・措置方法を設定
             */
            private String Message;

            /**
             * TargetPharmaceuticalCodeType.
             * 今回＿対象薬品コード種別
             * チェック対象の薬品の薬品コード種別を設定
             */
            private String TargetPharmaceuticalCodeType;

            /**
             * TargetPharmaceuticalCode.
             * 今回＿対象薬品コード
             * チェック対象の薬品の薬品コードを設定
             */
            private String TargetPharmaceuticalCode;

            /**
             * TargetPharmaceuticalName.
             * 今回＿対象薬品名称
             * チェック対象の薬品の薬品名称を設定
             */
            private String TargetPharmaceuticalName;

            /**
             * TargetDispensingQuantity.
             * 今回＿調剤数量
             * チェック対象の薬品の調剤数量を設定
             */
            private String TargetDispensingQuantity;

            /**
             * TargetUsage.
             * 今回＿用法
             * チェック対象の薬品の用法名称か投与手技（方法）を設定投与手技（方法）の記録が省略された場合は、タグのみを出力する。
             */
            private String TargetUsage;

            /**
             * TargetDosageForm.
             * 今回＿剤形
             * チェック対象の薬品の剤形名称を設定
             */
            private String TargetDosageForm;

            /**
             * PastDate.
             * 過去＿調剤実施日
             * 服用中の医薬品が調剤または処方された年月日を設定
             * YYYYMMDD形式
             * 閲覧同意なしの場合省略
             */
            private String PastDate;

            /**
             * PastPharmaceuticalCodeType.
             * 過去＿対象薬品コード種別
             * 服用中の医薬品の薬品コード種別を設定
             * 閲覧同意なしの場合省略
             */
            private String PastPharmaceuticalCodeType;

            /**
             * PastPharmaceuticalCode.
             * 過去＿対象薬品コード
             * 服用中の医薬品の薬品コードを設定
             * 閲覧同意なしの場合省略
             */
            private String PastPharmaceuticalCode;

            /**
             * PastPharmaceuticalName.
             * 過去＿対象薬品名称
             * 服用中の医薬品の薬品名称を設定
             * 閲覧同意なしの場合省略
             */
            private String PastPharmaceuticalName;

            /**
             * PastMedicalInstitutionName.
             * 過去＿医療機関名称
             * 服用中の医薬品を処方した医療機関名称を設定
             * 閲覧同意なしの場合省略
             */
            private String PastMedicalInstitutionName;

            /**
             * PastInsurancePharmacyName.
             * 過去＿保険薬局名称
             * 服用中の医薬品を調剤した保険薬局名称を設定
             * 未調剤の処方箋の場合未設定
             * 院内処方等の場合未設定
             * 閲覧同意なしの場合省略
             */
            private String PastInsurancePharmacyName;

            /**
             * PastDispensingQuantity.
             * 過去＿調剤数量
             * 服用中の医薬品の調剤数量を設定
             * 閲覧同意なしの場合省略
             */
            private String PastDispensingQuantity;

            /**
             * PastUsage.
             * 過去＿用法
             * 服用中の医薬品の用法名称か投与手技（方法）を設定
             * 閲覧同意なしの場合省略投与手技（方法）の記録が省略された場合は、タグのみを出力する。
             */
            private String PastUsage;

            /**
             * PastDosageForm.
             * 過去＿剤形
             * 服用中の医薬品の剤形名称を設定
             * 閲覧同意なしの場合省略
             */
            private String PastDosageForm;

            public String getMessageId() {
                return MessageId;
            }

            public void setMessageId(String MessageId) {
                this.MessageId = MessageId;
            }

            public String getMessageCategory() {
                return MessageCategory;
            }

            public void setMessageCategory(String MessageCategory) {
                this.MessageCategory = MessageCategory;
            }

            public String getPharmaceuticalsIngredientName() {
                return PharmaceuticalsIngredientName;
            }

            public void setPharmaceuticalsIngredientName(String PharmaceuticalsIngredientName) {
                this.PharmaceuticalsIngredientName = PharmaceuticalsIngredientName;
            }

            public String getMessage() {
                return Message;
            }

            public void setMessage(String Message) {
                this.Message = Message;
            }

            public String getTargetPharmaceuticalCodeType() {
                return TargetPharmaceuticalCodeType;
            }

            public void setTargetPharmaceuticalCodeType(String TargetPharmaceuticalCodeType) {
                this.TargetPharmaceuticalCodeType = TargetPharmaceuticalCodeType;
            }

            public String getTargetPharmaceuticalCode() {
                return TargetPharmaceuticalCode;
            }

            public void setTargetPharmaceuticalCode(String TargetPharmaceuticalCode) {
                this.TargetPharmaceuticalCode = TargetPharmaceuticalCode;
            }

            public String getTargetPharmaceuticalName() {
                return TargetPharmaceuticalName;
            }

            public void setTargetPharmaceuticalName(String TargetPharmaceuticalName) {
                this.TargetPharmaceuticalName = TargetPharmaceuticalName;
            }

            public String getTargetDispensingQuantity() {
                return TargetDispensingQuantity;
            }

            public void setTargetDispensingQuantity(String TargetDispensingQuantity) {
                this.TargetDispensingQuantity = TargetDispensingQuantity;
            }

            public String getTargetUsage() {
                return TargetUsage;
            }

            public void setTargetUsage(String TargetUsage) {
                this.TargetUsage = TargetUsage;
            }

            public String getTargetDosageForm() {
                return TargetDosageForm;
            }

            public void setTargetDosageForm(String TargetDosageForm) {
                this.TargetDosageForm = TargetDosageForm;
            }

            public String getPastDate() {
                return PastDate;
            }

            public void setPastDate(String PastDate) {
                this.PastDate = PastDate;
            }

            public String getPastPharmaceuticalCodeType() {
                return PastPharmaceuticalCodeType;
            }

            public void setPastPharmaceuticalCodeType(String PastPharmaceuticalCodeType) {
                this.PastPharmaceuticalCodeType = PastPharmaceuticalCodeType;
            }

            public String getPastPharmaceuticalCode() {
                return PastPharmaceuticalCode;
            }

            public void setPastPharmaceuticalCode(String PastPharmaceuticalCode) {
                this.PastPharmaceuticalCode = PastPharmaceuticalCode;
            }

            public String getPastPharmaceuticalName() {
                return PastPharmaceuticalName;
            }

            public void setPastPharmaceuticalName(String PastPharmaceuticalName) {
                this.PastPharmaceuticalName = PastPharmaceuticalName;
            }

            public String getPastMedicalInstitutionName() {
                return PastMedicalInstitutionName;
            }

            public void setPastMedicalInstitutionName(String PastMedicalInstitutionName) {
                this.PastMedicalInstitutionName = PastMedicalInstitutionName;
            }

            public String getPastInsurancePharmacyName() {
                return PastInsurancePharmacyName;
            }

            public void setPastInsurancePharmacyName(String PastInsurancePharmacyName) {
                this.PastInsurancePharmacyName = PastInsurancePharmacyName;
            }

            public String getPastDispensingQuantity() {
                return PastDispensingQuantity;
            }

            public void setPastDispensingQuantity(String PastDispensingQuantity) {
                this.PastDispensingQuantity = PastDispensingQuantity;
            }

            public String getPastUsage() {
                return PastUsage;
            }

            public void setPastUsage(String PastUsage) {
                this.PastUsage = PastUsage;
            }

            public String getPastDosageForm() {
                return PastDosageForm;
            }

            public void setPastDosageForm(String PastDosageForm) {
                this.PastDosageForm = PastDosageForm;
            }

        }

        /**
         * CSV形式チェック結果情報.
         * CSVの形式チェック結果に関わるエラーメッセージ配列
         */
        public static class CsvCheckResultBody {

            public CsvCheckResultBody() {
            }

            /**
             * CsvCheckResultList.
             * CSV形式チェック結果
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<CsvCheckResultList> CsvCheckResultList;

            public List<CsvCheckResultList> getCsvCheckResultList() {
                return CsvCheckResultList;
            }

            public void setCsvCheckResultList(List<CsvCheckResultList> CsvCheckResultList) {
                this.CsvCheckResultList = CsvCheckResultList;
            }

        }

        /**
         * CSV形式チェック結果.
         */
        public static class CsvCheckResultList {

            public CsvCheckResultList() {
            }

            /**
             * ResultCode.
             * 結果コード
             * CSVの形式チェックに関わるエラーコード
             */
            private String ResultCode;

            /**
             * ResultMessage.
             * 結果メッセージ
             * 上記の結果コードに対応するエラーメッセージ全半角。
             */
            private String ResultMessage;

            public String getResultCode() {
                return ResultCode;
            }

            public void setResultCode(String ResultCode) {
                this.ResultCode = ResultCode;
            }

            public String getResultMessage() {
                return ResultMessage;
            }

            public void setResultMessage(String ResultMessage) {
                this.ResultMessage = ResultMessage;
            }

        }

    }

}
