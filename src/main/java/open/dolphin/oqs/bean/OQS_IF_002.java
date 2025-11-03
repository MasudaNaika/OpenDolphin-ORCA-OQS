package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;
import open.dolphin.common.util.ToNumberSerializer;

/**
 * 資格確認結果 OQS-IF-002 OQSsiquc01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class OQS_IF_002 {

    public OQS_IF_002() {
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
         * ProcessExecutionTime (YYYYMMDDHHmmss).
         * 処理実行日時
         * オンライン資格確認システムにて処理が実行された日時
         */
        private String ProcessExecutionTime;

        /**
         * QualificationConfirmationDate (YYYYMMDD).
         * 資格確認日
         * 保険資格を確認する日付
         * ※初診・再診では本日日付、後日精算では受診日を設定する。資格確認要求の情報をそのまま転記する。
         */
        private String QualificationConfirmationDate;

        /**
         * MedicalInstitutionCode.
         * 医療機関コード
         * 保険医療機関について定められた10桁のコード
         * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））資格確認要求の情報をそのまま転記する。
         */
        private String MedicalInstitutionCode;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）資格確認要求の情報をそのまま転記する。
         * 顔認証連携の場合、サーバで作成した識別子を設定する。
         */
        private String ArbitraryFileIdentifier;

        /**
         * ReferenceClassification.
         * 照会区分
         * 患者の提示した券情報の区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD002]を参照※医療扶助で医療券・調剤券の公費負担者番号・受給者番号で資格確認を行った場合、2：被保険者証情報を設定する。
         */
        private String ReferenceClassification;

        /**
         * SegmentOfResult.
         * 処理結果区分
         * ファイル単位でオンライン資格確認システムの処理結果を表す区分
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

        /**
         * CharacterCodeIdentifier.
         * 文字コード識別
         * 結果ファイル出力用の文字コードを指定する識別コード
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD005]を参照医療機関が予めオンライン資格確認システムに登録している文字コード識別を設定する。
         */
        private String CharacterCodeIdentifier;

        public String getProcessExecutionTime() {
            return ProcessExecutionTime;
        }

        public void setProcessExecutionTime(String ProcessExecutionTime) {
            this.ProcessExecutionTime = ProcessExecutionTime;
        }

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

        public String getReferenceClassification() {
            return ReferenceClassification;
        }

        public void setReferenceClassification(String ReferenceClassification) {
            this.ReferenceClassification = ReferenceClassification;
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

        public String getCharacterCodeIdentifier() {
            return CharacterCodeIdentifier;
        }

        public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
            this.CharacterCodeIdentifier = CharacterCodeIdentifier;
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
         * 資格確認要求の情報をそのまま転記する。
         * 顔認証連携およびWebアプリケーション連携の場合は、設定しない。
         */
        private QualificationConfirmSearchInfo QualificationConfirmSearchInfo;

        /**
         * PrescriptionIssueSelect.
         * 処方箋発行形態
         * 患者が選択した処方箋の発行形態
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD017]を参照要求情報をそのまま設定　または
         * 顔認証機器により患者が選択した処方箋の発行形態
         */
        private String PrescriptionIssueSelect;

        /**
         * ProcessingResultStatus.
         * 処理結果状況
         * 個人単位でオンライン資格確認システムの処理結果を表す区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD004]を参照
         */
        private String ProcessingResultStatus;

        /**
         * ProcessingResultCode.
         * 処理結果コード
         * 処理結果状況がエラーを示す場合、エラー内容に準ずるコードを返却する。正常処理を示すコードが設定された場合は、処理状況に付帯情報が存在する時のみコードを返却する。（例：マイナンバーカードの失効期限3か月前）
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
         * QualificationValidity.
         * 資格有効性
         * 処理結果状況が正常処理を示す場合に、患者の保険情報について、資格の有効性を示す。
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD006]を参照※医療扶助で資格は有効だが、要求医療機関（薬局）コードの医療券・調剤券情報が未登録の場合、6：有効（未登録）を設定する。
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String QualificationValidity;

        /**
         * ResultList.
         * 資格確認結果リスト
         */
        private ResultList ResultList;

        /**
         * PrescriptionInfo.
         * 処方箋情報
         * 顔認証機器による資格確認かつ電子処方箋が選択された場合のみ設定する。
         */
        private PrescriptionInfo PrescriptionInfo;

        /**
         * MedicalReferralDocumentInfo.
         * 閲覧保留文書情報
         * 顔認証機器による資格確認かつ閲覧保留文書が選択された場合のみ設定する。
         */
        private MedicalReferralDocumentInfo MedicalReferralDocumentInfo;

        /**
         * PmhInfo.
         * ＰＭＨ情報
         * 資格確認要求医療機関が助成等利用情報対応医療機関、かつ、資格確認対象者に有効な助成等利用情報が存在した場合、かつ、顔認証機器による助成等利用情報提供可否に同意した場合のみ設定する
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<PmhInfo> PmhInfo;

        /**
         * PmhRequestInfo.
         * ＰＭＨリクエスト用情報
         * 資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
         * HIS(レセコン含む)からPMHへリクエストする際に利用する情報
         * ※当インターフェイスは、今後使用を開始する予定です。当インターフェイス利用を開始する際は、デジタル庁HP等でご案内します。
         */
        private PmhRequestInfo PmhRequestInfo;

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

        public String getQualificationValidity() {
            return QualificationValidity;
        }

        public void setQualificationValidity(String QualificationValidity) {
            this.QualificationValidity = QualificationValidity;
        }

        public ResultList getResultList() {
            return ResultList;
        }

        public void setResultList(ResultList ResultList) {
            this.ResultList = ResultList;
        }

        public PrescriptionInfo getPrescriptionInfo() {
            return PrescriptionInfo;
        }

        public void setPrescriptionInfo(PrescriptionInfo PrescriptionInfo) {
            this.PrescriptionInfo = PrescriptionInfo;
        }

        public MedicalReferralDocumentInfo getMedicalReferralDocumentInfo() {
            return MedicalReferralDocumentInfo;
        }

        public void setMedicalReferralDocumentInfo(MedicalReferralDocumentInfo MedicalReferralDocumentInfo) {
            this.MedicalReferralDocumentInfo = MedicalReferralDocumentInfo;
        }

        public List<PmhInfo> getPmhInfo() {
            return PmhInfo;
        }

        public void setPmhInfo(List<PmhInfo> PmhInfo) {
            this.PmhInfo = PmhInfo;
        }

        public PmhRequestInfo getPmhRequestInfo() {
            return PmhRequestInfo;
        }

        public void setPmhRequestInfo(PmhRequestInfo PmhRequestInfo) {
            this.PmhRequestInfo = PmhRequestInfo;
        }

        /**
         * 資格確認照会用情報.
         * 資格確認要求の情報をそのまま転記する。
         * 顔認証連携およびWebアプリケーション連携の場合は、設定しない。
         */
        public static class QualificationConfirmSearchInfo {

            public QualificationConfirmSearchInfo() {
            }

            /**
             * InsurerNumber.
             * 保険者番号
             * 券面記載の保険者番号
             * 医療扶助の場合、券面記載の公費負担者番号
             */
            private String InsurerNumber;

            /**
             * InsuredCardSymbol.
             * 被保険者証記号
             * 券面記載の被保険者証記号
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
             * 加入者の被保険者証記号・番号単位に設定した枝番（2桁の番号）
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
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD001]を参照
             */
            private String LimitApplicationCertificateRelatedConsFlg;

            /**
             * ArbitraryIdentifier.
             * 任意のファイル識別子（医療機関固有項目）
             * 医療機関ごとに使用できる項目（使用は任意）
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

        /**
         * 資格確認結果リスト.
         */
        public static class ResultList {

            public ResultList() {
            }

            /**
             * ResultOfQualificationConfirmation.
             * 資格確認結果
             * 医療保険で、枝番を未設定で照会し、生年月日が一致する人が複数いた場合、一致した人数分の資格情報を設定する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、1件目に医療保険の資格確認結果、2件目に医療扶助の資格確認結果を設定する。
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<ResultOfQualificationConfirmation> ResultOfQualificationConfirmation;

            public List<ResultOfQualificationConfirmation> getResultOfQualificationConfirmation() {
                return ResultOfQualificationConfirmation;
            }

            public void setResultOfQualificationConfirmation(List<ResultOfQualificationConfirmation> ResultOfQualificationConfirmation) {
                this.ResultOfQualificationConfirmation = ResultOfQualificationConfirmation;
            }

        }

        /**
         * 資格確認結果.
         * 医療保険で、枝番を未設定で照会し、生年月日が一致する人が複数いた場合、一致した人数分の資格情報を設定する。
         * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、1件目に医療保険の資格確認結果、2件目に医療扶助の資格確認結果を設定する。
         */
        public static class ResultOfQualificationConfirmation {

            public ResultOfQualificationConfirmation() {
            }

            /**
             * InsuredCardClassification.
             * 被保険者証区分
             * 被保険者証の種類
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD010]を参照※オンライン資格確認等システムで定義した区分を設定する。
             * ※医療扶助の場合、A1：医療扶助を設定する。
             * ※令和6年12月2日の制度改正（健康保険証の発行終了）以降、一部の区分の名称を変更する。
             */
            private String InsuredCardClassification;

            /**
             * InsurerNumber.
             * 保険者番号
             * 保険者が登録した券面記載の保険者番号
             * 医療扶助の場合、福祉事務所が登録した券面記載の公費負担者番号保険者番号が8桁に満たない場合は、先頭からスペースを記録し、8桁で設定する。
             * ※医療扶助で、要求情報の医療機関コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsurerNumber;

            /**
             * InsuredCardSymbol.
             * 被保険者証記号
             * 保険者が登録した券面記載の被保険者証記号全半角。
             * ※医療扶助の場合、設定しない（出現しない）。
             */
            private String InsuredCardSymbol;

            /**
             * InsuredIdentificationNumber.
             * 被保険者証番号
             * 保険者が登録した券面記載の被保険者証番号
             * ※医療扶助の場合、福祉事務所が登録した券面記載の受給者番号（半角数字7桁）※医療扶助で、要求情報の医療機関コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsuredIdentificationNumber;

            /**
             * InsuredBranchNumber.
             * 被保険者証枝番
             * 保険者が登録した加入者の被保険者証記号・番号単位に設定される枝番（2桁の番号）後期高齢者医療制度と医療扶助以外の場合に設定する。
             */
            private String InsuredBranchNumber;

            /**
             * PersonalFamilyClassification.
             * 本人・家族の別
             * 本人・家族の別
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD009]を参照※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String PersonalFamilyClassification;

            /**
             * InsuredName.
             * 被保険者氏名(世帯主氏名)
             * 被保険者の氏名（世帯主氏名）※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String InsuredName;

            /**
             * Name.
             * 氏名
             * 対象者本人から保険者等へ届出された券面記載の氏名
             */
            private String Name;

            /**
             * NameOfOther.
             * 氏名（その他）
             * 対象者本人から、通称等の理由で券面記載氏名とは別の氏名が届出されている場合に設定される加入者から、氏名（その他）の登録を希望する旨の申し出がある場合に設定する。
             */
            private String NameOfOther;

            /**
             * NameKana.
             * 氏名カナ
             * 対象者本人から保険者等へ届出された券面記載の氏名（半角カナ）保険者等が登録したカナ氏名を編集せずに設定する。
             * レセプト請求時には空白を除去する必要があるため医療機関等側で適宜対応が必要。
             */
            private String NameKana;

            /**
             * NameOfOtherKana.
             * 氏名カナ（その他）
             * 氏名（その他）の読み仮名（半角カナ）保険者等が登録したカナ氏名を編集せずに設定する。
             * レセプト請求時には空白を除去する必要があるため医療機関等側で適宜対応が必要。
             */
            private String NameOfOtherKana;

            /**
             * Sex1.
             * 性別1
             * 券面表面の性別
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD007]を参照
             */
            private String Sex1;

            /**
             * Sex2.
             * 性別2
             * 性別
             * 「平成24年9月21日事務連絡　被保険者証の性別表記について」または「生活保護法による医療券等の記載要領について」（平成11年8月27日社援保第41号）に基づく取り扱いを実施している場合に設定する。
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD007]を参照
             */
            private String Sex2;

            /**
             * Birthdate (YYYYMMDD).
             * 生年月日
             * 券面の生年月日住基照会の結果、生年月日不明の場合は「19000101」を設定する。
             */
            private String Birthdate;

            /**
             * Address.
             * 住所
             * 保険者等に届出されている住所「自己情報提供不可フラグ」「不開示該当フラグ」が設定されている患者の場合、設定しない。設定される値は保険者等に届け出を行った情報であるため、患者が問診票に記入した情報と異なる場合がある。
             */
            private String Address;

            /**
             * PostNumber (nnn-nnnn).
             * 郵便番号
             * 対象者本人の郵便番号半角英数（3桁「-」4桁で設定する）
             * 「自己情報提供不可フラグ」「不開示該当フラグ」が設定されている患者の場合、設定しない。設定される値は保険者等に届け出を行った情報であるため、患者が問診票に記入した情報と異なる場合がある。
             */
            private String PostNumber;

            /**
             * QualificationDate (YYYYMMDD).
             * 資格取得年月日
             * 加入者資格の取得日
             * 医療扶助の場合、生活保護が開始、または再開した年月日※医療扶助対応に合わせて、医療保険分についても項目を追加。
             */
            private String QualificationDate;

            /**
             * DisqualificationDate (YYYYMMDD).
             * 資格喪失年月日
             * 加入者資格の喪失日
             * 医療扶助の場合、生活保護を停止、また廃止した年月日※医療扶助対応に合わせて、医療保険分についても項目を追加。
             */
            private String DisqualificationDate;

            /**
             * InsuredCertificateIssuanceDate (YYYYMMDD).
             * 被保険者証交付年月日
             * 被保険者証が交付された日※医療保険の独自項目。医療扶助の場合、設定しない。
             * ※令和6年12月2日の制度改正（健康保険証の発行終了）以降、「被保険者証有効開始年月日」と同じ日付を設定する。
             */
            private String InsuredCertificateIssuanceDate;

            /**
             * InsuredCardValidDate (YYYYMMDD).
             * 被保険者証有効開始年月日
             * 被保険者証が有効である最初の日※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String InsuredCardValidDate;

            /**
             * InsuredCardExpirationDate (YYYYMMDD).
             * 被保険者証有効終了年月日
             * 被保険者証が有効である最後の日※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String InsuredCardExpirationDate;

            /**
             * InsuredPartialContributionRatio.
             * 被保険者証一部負担金割合
             * 後期高齢者の一部負担割合
             * （例）1割負担の時は、"010"と設定する。後期高齢者医療制度の場合に設定する。
             * 令和4年10月の制度改正（後期高齢者の窓口負担2割化）以降、2割負担の時は"020"を設定する。
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String InsuredPartialContributionRatio;

            /**
             * PreschoolClassification.
             * 未就学区分
             * 未就学区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD015]を参照※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String PreschoolClassification;

            /**
             * ReasonOfLoss.
             * 資格喪失事由
             * 資格喪失事由
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD008]を参照
             */
            private String ReasonOfLoss;

            /**
             * InsurerName.
             * 保険者名称
             * 券面の保険者名称
             * ※医療扶助の場合、自治体・福祉事務所名を設定する。全半角。
             * １つの福祉事務所が、部署・支所等で分かれている場合、部署・支所等を含む名称で設定する。
             * （例）○○区△△福祉事務所××センター
             */
            private String InsurerName;

            /**
             * ElderlyRecipientCertificateInfo.
             * 高齢受給者証情報
             * 有効な高齢受給者証情報が存在する場合に設定する。
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private ElderlyRecipientCertificateInfo ElderlyRecipientCertificateInfo;

            /**
             * LimitApplicationCertificateRelatedConsFlg.
             * 限度額適用認定証提供同意フラグ
             * 限度額適用認定証の情報について、患者の提供同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD001]を参照医療保険の場合、同意、非同意に関わらず設定する。
             * ※医療扶助の場合、設定しない。
             */
            private String LimitApplicationCertificateRelatedConsFlg;

            /**
             * LimitApplicationCertificateRelatedConsTime (YYYYMMDDHHmmss).
             * 限度額適用認定証提供同意日時
             * 限度額適用認定証の情報について、患者の提供同意が得られた日時限度額適用認定証同意フラグに提供同意を示す値が設定された場合に設定する。
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String LimitApplicationCertificateRelatedConsTime;

            /**
             * LimitApplicationCertificateRelatedInfo.
             * 限度額適用認定証関連情報
             * 下記をすべて満たす場合に設定する。
             * ・限度額適用認定証同意フラグに同意を示す値が設定されている
             * ・限度額適用認定証情報が存在する
             * ・資格有効性が有効
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private LimitApplicationCertificateRelatedInfo LimitApplicationCertificateRelatedInfo;

            /**
             * SpecificDiseasesCertificateRelatedConsFlg.
             * 特定疾病療養受療証提供同意フラグ
             * 特定疾病療養受療証の情報について、患者の提供同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String SpecificDiseasesCertificateRelatedConsFlg;

            /**
             * SpecificDiseasesCertificateRelatedConsTime (YYYYMMDDHHmmss).
             * 特定疾病療養受療証提供同意日時
             * 特定疾病療養受療証の情報について、患者の提供同意が得られた日時マイナンバーカードによる資格確認時、特定疾病療養受療証提供同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private String SpecificDiseasesCertificateRelatedConsTime;

            /**
             * SpecificDiseasesCertificateList.
             * 特定疾病療養受療証情報リスト
             * 下記をすべて満たす場合に設定する。
             * ・マイナンバーカードによる資格確認
             * ・特定疾病療養受療証提供同意フラグに提供同意を示す値が設定された場合。
             * ・資格有効性が有効
             * ※医療保険の独自項目。医療扶助の場合、設定しない。
             */
            private SpecificDiseasesCertificateList SpecificDiseasesCertificateList;

            /**
             * PublicExpenseResultList.
             * 医療扶助資格確認結果リスト
             * ※医療扶助の独自項目。医療保険の場合、設定しない。
             */
            private PublicExpenseResultList PublicExpenseResultList;

            /**
             * SpecificHealthCheckupsInfoConsFlg.
             * 特定健診情報閲覧同意フラグ
             * 保険者が設定する特定健診情報、または、健診実施機関が電子カルテ共有サービス経由で設定する健診情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の健診情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String SpecificHealthCheckupsInfoConsFlg;

            /**
             * SpecificHealthCheckupsInfoConsTime (YYYYMMDDHHmmss).
             * 特定健診情報閲覧同意日時
             * 患者から特定健診情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、特定健診情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の健診情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String SpecificHealthCheckupsInfoConsTime;

            /**
             * SpecificHealthCheckupsInfoAvailableTime (YYYYMMDDHHmmss).
             * 特定健診情報閲覧有効期限
             * 対象患者の特定健診情報を閲覧できる期限日時マイナンバーカードによる資格確認時、特定健診情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の健診情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String SpecificHealthCheckupsInfoAvailableTime;

            /**
             * PharmacistsInfoConsFlg.
             * 薬剤情報閲覧同意フラグ
             * 薬剤情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PharmacistsInfoConsFlg;

            /**
             * PharmacistsInfoConsTime (YYYYMMDDHHmmss).
             * 薬剤情報閲覧同意日時
             * 患者から薬剤情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、薬剤情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PharmacistsInfoConsTime;

            /**
             * PharmacistsInfoAvailableTime (YYYYMMDDHHmmss).
             * 薬剤情報閲覧有効期限
             * 対象患者の薬剤情報を閲覧できる期限日時マイナンバーカードによる資格確認時、薬剤情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PharmacistsInfoAvailableTime;

            /**
             * DiagnosisInfoConsFlg.
             * 診療情報閲覧同意フラグ
             * 診療情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の診療情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisInfoConsFlg;

            /**
             * DiagnosisInfoConsTime (YYYYMMDDHHmmss).
             * 診療情報閲覧同意日時
             * 患者から診療情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、診療情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の診療情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisInfoConsTime;

            /**
             * DiagnosisInfoAvailableTime (YYYYMMDDHHmmss).
             * 診療情報閲覧有効期限
             * 対象患者の診療情報を閲覧できる期限日時マイナンバーカードによる資格確認時、診療情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の診療情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisInfoAvailableTime;

            /**
             * OperationInfoConsFlg.
             * 手術情報閲覧同意フラグ
             * 手術情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の手術情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String OperationInfoConsFlg;

            /**
             * OperationInfoConsTime (YYYYMMDDHHmmss).
             * 手術情報閲覧同意日時
             * 患者から手術情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、手術情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の手術情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String OperationInfoConsTime;

            /**
             * OperationInfoAvailableTime (YYYYMMDDHHmmss).
             * 手術情報閲覧有効期限
             * 対象患者の手術情報を閲覧できる期限日時マイナンバーカードによる資格確認時、手術情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の手術情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String OperationInfoAvailableTime;

            /**
             * DiagnosisNameConsFlg.
             * 傷病名閲覧同意フラグ
             * 傷病名について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の傷病名の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisNameConsFlg;

            /**
             * DiagnosisNameConsTime (YYYYMMDDHHmmss).
             * 傷病名閲覧同意日時
             * 患者から傷病名の閲覧同意を得られた日時マイナンバーカードによる資格確認時、傷病名閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の傷病名の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisNameConsTime;

            /**
             * DiagnosisNameAvailableTime (YYYYMMDDHHmmss).
             * 傷病名閲覧有効期限
             * 対象患者の傷病名を閲覧できる期限日時マイナンバーカードによる資格確認時、傷病名閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の傷病名の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String DiagnosisNameAvailableTime;

            /**
             * InfectiousInfoConsFlg.
             * 感染症情報閲覧同意フラグ
             * 感染症情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の感染症情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String InfectiousInfoConsFlg;

            /**
             * InfectiousInfoConsTime (YYYYMMDDHHmmss).
             * 感染症情報閲覧同意日時
             * 患者から感染症情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、感染症情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の感染症情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String InfectiousInfoConsTime;

            /**
             * InfectiousInfoAvailableTime (YYYYMMDDHHmmss).
             * 感染症情報閲覧有効期限
             * 対象患者の感染症情報を閲覧できる期限日時マイナンバーカードによる資格確認時、感染症情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の感染症情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String InfectiousInfoAvailableTime;

            /**
             * AllergyInfoConsFlg.
             * その他アレルギー等情報閲覧同意フラグ
             * その他アレルギー等情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助のその他アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String AllergyInfoConsFlg;

            /**
             * AllergyInfoConsTime (YYYYMMDDHHmmss).
             * その他アレルギー等情報閲覧同意日時
             * 患者からその他アレルギー等情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、その他アレルギー等情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助のその他アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String AllergyInfoConsTime;

            /**
             * AllergyInfoAvailableTime (YYYYMMDDHHmmss).
             * その他アレルギー等情報閲覧有効期限
             * 対象患者のその他アレルギー等情報を閲覧できる期限日時マイナンバーカードによる資格確認時、その他アレルギー等情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助のその他アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String AllergyInfoAvailableTime;

            /**
             * ContraindicationInfoConsFlg.
             * 薬剤アレルギー等情報閲覧同意フラグ
             * 薬剤アレルギー等情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String ContraindicationInfoConsFlg;

            /**
             * ContraindicationInfoConsTime (YYYYMMDDHHmmss).
             * 薬剤アレルギー等情報閲覧同意日時
             * 患者から薬剤アレルギー等情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、薬剤アレルギー等情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String ContraindicationInfoConsTime;

            /**
             * ContraindicationInfoAvailableTime (YYYYMMDDHHmmss).
             * 薬剤アレルギー等情報閲覧有効期限
             * 対象患者の薬剤アレルギー等情報を閲覧できる期限日時マイナンバーカードによる資格確認時、薬剤アレルギー等情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の薬剤アレルギー等情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String ContraindicationInfoAvailableTime;

            /**
             * TestInfoConsFlg.
             * 検査情報閲覧同意フラグ
             * 検査情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の検査情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String TestInfoConsFlg;

            /**
             * TestInfoConsTime (YYYYMMDDHHmmss).
             * 検査情報閲覧同意日時
             * 患者から検査情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、検査情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の検査情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String TestInfoConsTime;

            /**
             * TestInfoAvailableTime (YYYYMMDDHHmmss).
             * 検査情報閲覧有効期限
             * 対象患者の検査情報を閲覧できる期限日時マイナンバーカードによる資格確認時、検査情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の検査情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String TestInfoAvailableTime;

            /**
             * PrescriptionInfoConsFlg.
             * 処方情報閲覧同意フラグ
             * 処方情報について、患者の閲覧同意を示す区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD016]を参照マイナンバーカードによる資格確認時に同意、非同意に関わらず設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の処方情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PrescriptionInfoConsFlg;

            /**
             * PrescriptionInfoConsTime (YYYYMMDDHHmmss).
             * 処方情報閲覧同意日時
             * 患者から処方情報の閲覧同意を得られた日時マイナンバーカードによる資格確認時、処方情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の処方情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PrescriptionInfoConsTime;

            /**
             * PrescriptionInfoAvailableTime (YYYYMMDDHHmmss).
             * 処方情報閲覧有効期限
             * 対象患者の処方情報を閲覧できる期限日時マイナンバーカードによる資格確認時、処方情報閲覧同意フラグに提供同意を示す値が設定された場合に設定する。
             * 被保険者証による資格確認時には設定しない。
             * 医療扶助の処方情報の閲覧においても当該項目を利用する。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String PrescriptionInfoAvailableTime;

            /**
             * ArbitraryIdentifier.
             * 任意のファイル識別子（医療機関固有項目）
             * 医療機関ごとに使用できる項目（使用は任意）資格確認照会用情報の同名項目が設定されている場合に設定される。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String ArbitraryIdentifier;

            /**
             * ReferenceNumber.
             * 照会番号
             * 医療機関にて登録する任意の番号空白が設定されている場合は、登録なしと見なし設定しない。
             * マイナンバーカードによる資格確認で、医療保険と医療扶助の併用であった場合、それぞれ同じ値を設定する。
             */
            private String ReferenceNumber;

            /**
             * QualificationConfirmationKey.
             * 資格確認キー
             * 患者の資格情報の変更有無を判定するためのキー
             * 
             * 返却された資格確認キーと前回受診時に返却された資格確認キー（レセコン側に保存）を突合して、患者の資格情報の変更有無の判定を行う。
             * 
             * ※オンライン資格確認等システム側で保有する資格情報をハッシュ化した値のため、医療機関側で氏名の●等を修正してハッシュ化した場合、資格確認キ―の値は、異なる可能性があります。・医療保険の「資格情報」「高齢受給者証情報」「限度額適用認定証関連情報」の35項目（「資格確認キー連結対象項目」列に○がある項目）を連結しSHA-256の方式を用いてハッシュ化したものを設定する。
             * 
             * ・医療保険の独自項目。医療扶助の場合、設定しない（出現しない）。
             */
            private String QualificationConfirmationKey;

            public String getInsuredCardClassification() {
                return InsuredCardClassification;
            }

            public void setInsuredCardClassification(String InsuredCardClassification) {
                this.InsuredCardClassification = InsuredCardClassification;
            }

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

            public String getPersonalFamilyClassification() {
                return PersonalFamilyClassification;
            }

            public void setPersonalFamilyClassification(String PersonalFamilyClassification) {
                this.PersonalFamilyClassification = PersonalFamilyClassification;
            }

            public String getInsuredName() {
                return InsuredName;
            }

            public void setInsuredName(String InsuredName) {
                this.InsuredName = InsuredName;
            }

            public String getName() {
                return Name;
            }

            public void setName(String Name) {
                this.Name = Name;
            }

            public String getNameOfOther() {
                return NameOfOther;
            }

            public void setNameOfOther(String NameOfOther) {
                this.NameOfOther = NameOfOther;
            }

            public String getNameKana() {
                return NameKana;
            }

            public void setNameKana(String NameKana) {
                this.NameKana = NameKana;
            }

            public String getNameOfOtherKana() {
                return NameOfOtherKana;
            }

            public void setNameOfOtherKana(String NameOfOtherKana) {
                this.NameOfOtherKana = NameOfOtherKana;
            }

            public String getSex1() {
                return Sex1;
            }

            public void setSex1(String Sex1) {
                this.Sex1 = Sex1;
            }

            public String getSex2() {
                return Sex2;
            }

            public void setSex2(String Sex2) {
                this.Sex2 = Sex2;
            }

            public String getBirthdate() {
                return Birthdate;
            }

            public void setBirthdate(String Birthdate) {
                this.Birthdate = Birthdate;
            }

            public String getAddress() {
                return Address;
            }

            public void setAddress(String Address) {
                this.Address = Address;
            }

            public String getPostNumber() {
                return PostNumber;
            }

            public void setPostNumber(String PostNumber) {
                this.PostNumber = PostNumber;
            }

            public String getQualificationDate() {
                return QualificationDate;
            }

            public void setQualificationDate(String QualificationDate) {
                this.QualificationDate = QualificationDate;
            }

            public String getDisqualificationDate() {
                return DisqualificationDate;
            }

            public void setDisqualificationDate(String DisqualificationDate) {
                this.DisqualificationDate = DisqualificationDate;
            }

            public String getInsuredCertificateIssuanceDate() {
                return InsuredCertificateIssuanceDate;
            }

            public void setInsuredCertificateIssuanceDate(String InsuredCertificateIssuanceDate) {
                this.InsuredCertificateIssuanceDate = InsuredCertificateIssuanceDate;
            }

            public String getInsuredCardValidDate() {
                return InsuredCardValidDate;
            }

            public void setInsuredCardValidDate(String InsuredCardValidDate) {
                this.InsuredCardValidDate = InsuredCardValidDate;
            }

            public String getInsuredCardExpirationDate() {
                return InsuredCardExpirationDate;
            }

            public void setInsuredCardExpirationDate(String InsuredCardExpirationDate) {
                this.InsuredCardExpirationDate = InsuredCardExpirationDate;
            }

            public String getInsuredPartialContributionRatio() {
                return InsuredPartialContributionRatio;
            }

            public void setInsuredPartialContributionRatio(String InsuredPartialContributionRatio) {
                this.InsuredPartialContributionRatio = InsuredPartialContributionRatio;
            }

            public String getPreschoolClassification() {
                return PreschoolClassification;
            }

            public void setPreschoolClassification(String PreschoolClassification) {
                this.PreschoolClassification = PreschoolClassification;
            }

            public String getReasonOfLoss() {
                return ReasonOfLoss;
            }

            public void setReasonOfLoss(String ReasonOfLoss) {
                this.ReasonOfLoss = ReasonOfLoss;
            }

            public String getInsurerName() {
                return InsurerName;
            }

            public void setInsurerName(String InsurerName) {
                this.InsurerName = InsurerName;
            }

            public ElderlyRecipientCertificateInfo getElderlyRecipientCertificateInfo() {
                return ElderlyRecipientCertificateInfo;
            }

            public void setElderlyRecipientCertificateInfo(ElderlyRecipientCertificateInfo ElderlyRecipientCertificateInfo) {
                this.ElderlyRecipientCertificateInfo = ElderlyRecipientCertificateInfo;
            }

            public String getLimitApplicationCertificateRelatedConsFlg() {
                return LimitApplicationCertificateRelatedConsFlg;
            }

            public void setLimitApplicationCertificateRelatedConsFlg(String LimitApplicationCertificateRelatedConsFlg) {
                this.LimitApplicationCertificateRelatedConsFlg = LimitApplicationCertificateRelatedConsFlg;
            }

            public String getLimitApplicationCertificateRelatedConsTime() {
                return LimitApplicationCertificateRelatedConsTime;
            }

            public void setLimitApplicationCertificateRelatedConsTime(String LimitApplicationCertificateRelatedConsTime) {
                this.LimitApplicationCertificateRelatedConsTime = LimitApplicationCertificateRelatedConsTime;
            }

            public LimitApplicationCertificateRelatedInfo getLimitApplicationCertificateRelatedInfo() {
                return LimitApplicationCertificateRelatedInfo;
            }

            public void setLimitApplicationCertificateRelatedInfo(LimitApplicationCertificateRelatedInfo LimitApplicationCertificateRelatedInfo) {
                this.LimitApplicationCertificateRelatedInfo = LimitApplicationCertificateRelatedInfo;
            }

            public String getSpecificDiseasesCertificateRelatedConsFlg() {
                return SpecificDiseasesCertificateRelatedConsFlg;
            }

            public void setSpecificDiseasesCertificateRelatedConsFlg(String SpecificDiseasesCertificateRelatedConsFlg) {
                this.SpecificDiseasesCertificateRelatedConsFlg = SpecificDiseasesCertificateRelatedConsFlg;
            }

            public String getSpecificDiseasesCertificateRelatedConsTime() {
                return SpecificDiseasesCertificateRelatedConsTime;
            }

            public void setSpecificDiseasesCertificateRelatedConsTime(String SpecificDiseasesCertificateRelatedConsTime) {
                this.SpecificDiseasesCertificateRelatedConsTime = SpecificDiseasesCertificateRelatedConsTime;
            }

            public SpecificDiseasesCertificateList getSpecificDiseasesCertificateList() {
                return SpecificDiseasesCertificateList;
            }

            public void setSpecificDiseasesCertificateList(SpecificDiseasesCertificateList SpecificDiseasesCertificateList) {
                this.SpecificDiseasesCertificateList = SpecificDiseasesCertificateList;
            }

            public PublicExpenseResultList getPublicExpenseResultList() {
                return PublicExpenseResultList;
            }

            public void setPublicExpenseResultList(PublicExpenseResultList PublicExpenseResultList) {
                this.PublicExpenseResultList = PublicExpenseResultList;
            }

            public String getSpecificHealthCheckupsInfoConsFlg() {
                return SpecificHealthCheckupsInfoConsFlg;
            }

            public void setSpecificHealthCheckupsInfoConsFlg(String SpecificHealthCheckupsInfoConsFlg) {
                this.SpecificHealthCheckupsInfoConsFlg = SpecificHealthCheckupsInfoConsFlg;
            }

            public String getSpecificHealthCheckupsInfoConsTime() {
                return SpecificHealthCheckupsInfoConsTime;
            }

            public void setSpecificHealthCheckupsInfoConsTime(String SpecificHealthCheckupsInfoConsTime) {
                this.SpecificHealthCheckupsInfoConsTime = SpecificHealthCheckupsInfoConsTime;
            }

            public String getSpecificHealthCheckupsInfoAvailableTime() {
                return SpecificHealthCheckupsInfoAvailableTime;
            }

            public void setSpecificHealthCheckupsInfoAvailableTime(String SpecificHealthCheckupsInfoAvailableTime) {
                this.SpecificHealthCheckupsInfoAvailableTime = SpecificHealthCheckupsInfoAvailableTime;
            }

            public String getPharmacistsInfoConsFlg() {
                return PharmacistsInfoConsFlg;
            }

            public void setPharmacistsInfoConsFlg(String PharmacistsInfoConsFlg) {
                this.PharmacistsInfoConsFlg = PharmacistsInfoConsFlg;
            }

            public String getPharmacistsInfoConsTime() {
                return PharmacistsInfoConsTime;
            }

            public void setPharmacistsInfoConsTime(String PharmacistsInfoConsTime) {
                this.PharmacistsInfoConsTime = PharmacistsInfoConsTime;
            }

            public String getPharmacistsInfoAvailableTime() {
                return PharmacistsInfoAvailableTime;
            }

            public void setPharmacistsInfoAvailableTime(String PharmacistsInfoAvailableTime) {
                this.PharmacistsInfoAvailableTime = PharmacistsInfoAvailableTime;
            }

            public String getDiagnosisInfoConsFlg() {
                return DiagnosisInfoConsFlg;
            }

            public void setDiagnosisInfoConsFlg(String DiagnosisInfoConsFlg) {
                this.DiagnosisInfoConsFlg = DiagnosisInfoConsFlg;
            }

            public String getDiagnosisInfoConsTime() {
                return DiagnosisInfoConsTime;
            }

            public void setDiagnosisInfoConsTime(String DiagnosisInfoConsTime) {
                this.DiagnosisInfoConsTime = DiagnosisInfoConsTime;
            }

            public String getDiagnosisInfoAvailableTime() {
                return DiagnosisInfoAvailableTime;
            }

            public void setDiagnosisInfoAvailableTime(String DiagnosisInfoAvailableTime) {
                this.DiagnosisInfoAvailableTime = DiagnosisInfoAvailableTime;
            }

            public String getOperationInfoConsFlg() {
                return OperationInfoConsFlg;
            }

            public void setOperationInfoConsFlg(String OperationInfoConsFlg) {
                this.OperationInfoConsFlg = OperationInfoConsFlg;
            }

            public String getOperationInfoConsTime() {
                return OperationInfoConsTime;
            }

            public void setOperationInfoConsTime(String OperationInfoConsTime) {
                this.OperationInfoConsTime = OperationInfoConsTime;
            }

            public String getOperationInfoAvailableTime() {
                return OperationInfoAvailableTime;
            }

            public void setOperationInfoAvailableTime(String OperationInfoAvailableTime) {
                this.OperationInfoAvailableTime = OperationInfoAvailableTime;
            }

            public String getDiagnosisNameConsFlg() {
                return DiagnosisNameConsFlg;
            }

            public void setDiagnosisNameConsFlg(String DiagnosisNameConsFlg) {
                this.DiagnosisNameConsFlg = DiagnosisNameConsFlg;
            }

            public String getDiagnosisNameConsTime() {
                return DiagnosisNameConsTime;
            }

            public void setDiagnosisNameConsTime(String DiagnosisNameConsTime) {
                this.DiagnosisNameConsTime = DiagnosisNameConsTime;
            }

            public String getDiagnosisNameAvailableTime() {
                return DiagnosisNameAvailableTime;
            }

            public void setDiagnosisNameAvailableTime(String DiagnosisNameAvailableTime) {
                this.DiagnosisNameAvailableTime = DiagnosisNameAvailableTime;
            }

            public String getInfectiousInfoConsFlg() {
                return InfectiousInfoConsFlg;
            }

            public void setInfectiousInfoConsFlg(String InfectiousInfoConsFlg) {
                this.InfectiousInfoConsFlg = InfectiousInfoConsFlg;
            }

            public String getInfectiousInfoConsTime() {
                return InfectiousInfoConsTime;
            }

            public void setInfectiousInfoConsTime(String InfectiousInfoConsTime) {
                this.InfectiousInfoConsTime = InfectiousInfoConsTime;
            }

            public String getInfectiousInfoAvailableTime() {
                return InfectiousInfoAvailableTime;
            }

            public void setInfectiousInfoAvailableTime(String InfectiousInfoAvailableTime) {
                this.InfectiousInfoAvailableTime = InfectiousInfoAvailableTime;
            }

            public String getAllergyInfoConsFlg() {
                return AllergyInfoConsFlg;
            }

            public void setAllergyInfoConsFlg(String AllergyInfoConsFlg) {
                this.AllergyInfoConsFlg = AllergyInfoConsFlg;
            }

            public String getAllergyInfoConsTime() {
                return AllergyInfoConsTime;
            }

            public void setAllergyInfoConsTime(String AllergyInfoConsTime) {
                this.AllergyInfoConsTime = AllergyInfoConsTime;
            }

            public String getAllergyInfoAvailableTime() {
                return AllergyInfoAvailableTime;
            }

            public void setAllergyInfoAvailableTime(String AllergyInfoAvailableTime) {
                this.AllergyInfoAvailableTime = AllergyInfoAvailableTime;
            }

            public String getContraindicationInfoConsFlg() {
                return ContraindicationInfoConsFlg;
            }

            public void setContraindicationInfoConsFlg(String ContraindicationInfoConsFlg) {
                this.ContraindicationInfoConsFlg = ContraindicationInfoConsFlg;
            }

            public String getContraindicationInfoConsTime() {
                return ContraindicationInfoConsTime;
            }

            public void setContraindicationInfoConsTime(String ContraindicationInfoConsTime) {
                this.ContraindicationInfoConsTime = ContraindicationInfoConsTime;
            }

            public String getContraindicationInfoAvailableTime() {
                return ContraindicationInfoAvailableTime;
            }

            public void setContraindicationInfoAvailableTime(String ContraindicationInfoAvailableTime) {
                this.ContraindicationInfoAvailableTime = ContraindicationInfoAvailableTime;
            }

            public String getTestInfoConsFlg() {
                return TestInfoConsFlg;
            }

            public void setTestInfoConsFlg(String TestInfoConsFlg) {
                this.TestInfoConsFlg = TestInfoConsFlg;
            }

            public String getTestInfoConsTime() {
                return TestInfoConsTime;
            }

            public void setTestInfoConsTime(String TestInfoConsTime) {
                this.TestInfoConsTime = TestInfoConsTime;
            }

            public String getTestInfoAvailableTime() {
                return TestInfoAvailableTime;
            }

            public void setTestInfoAvailableTime(String TestInfoAvailableTime) {
                this.TestInfoAvailableTime = TestInfoAvailableTime;
            }

            public String getPrescriptionInfoConsFlg() {
                return PrescriptionInfoConsFlg;
            }

            public void setPrescriptionInfoConsFlg(String PrescriptionInfoConsFlg) {
                this.PrescriptionInfoConsFlg = PrescriptionInfoConsFlg;
            }

            public String getPrescriptionInfoConsTime() {
                return PrescriptionInfoConsTime;
            }

            public void setPrescriptionInfoConsTime(String PrescriptionInfoConsTime) {
                this.PrescriptionInfoConsTime = PrescriptionInfoConsTime;
            }

            public String getPrescriptionInfoAvailableTime() {
                return PrescriptionInfoAvailableTime;
            }

            public void setPrescriptionInfoAvailableTime(String PrescriptionInfoAvailableTime) {
                this.PrescriptionInfoAvailableTime = PrescriptionInfoAvailableTime;
            }

            public String getArbitraryIdentifier() {
                return ArbitraryIdentifier;
            }

            public void setArbitraryIdentifier(String ArbitraryIdentifier) {
                this.ArbitraryIdentifier = ArbitraryIdentifier;
            }

            public String getReferenceNumber() {
                return ReferenceNumber;
            }

            public void setReferenceNumber(String ReferenceNumber) {
                this.ReferenceNumber = ReferenceNumber;
            }

            public String getQualificationConfirmationKey() {
                return QualificationConfirmationKey;
            }

            public void setQualificationConfirmationKey(String QualificationConfirmationKey) {
                this.QualificationConfirmationKey = QualificationConfirmationKey;
            }

        }

        /**
         * 高齢受給者証情報.
         * 有効な高齢受給者証情報が存在する場合に設定する。
         * ※医療保険の独自項目。医療扶助の場合、設定しない。
         */
        public static class ElderlyRecipientCertificateInfo {

            public ElderlyRecipientCertificateInfo() {
            }

            /**
             * ElderlyRecipientCertificateDate (YYYYMMDD).
             * 高齢受給者証交付年月日
             * 高齢受給者証が交付された日※令和6年12月2日の制度改正（健康保険証の発行終了）以降、「高齢受給者証有効開始年月日」と同じ日付を設定する。
             */
            private String ElderlyRecipientCertificateDate;

            /**
             * ElderlyRecipientValidStartDate (YYYYMMDD).
             * 高齢受給者証有効開始年月日
             * 高齢受給者証が有効である最初の日
             */
            private String ElderlyRecipientValidStartDate;

            /**
             * ElderlyRecipientValidEndDate (YYYYMMDD).
             * 高齢受給者証有効終了年月日
             * 高齢受給者証が有効である最後の日
             */
            private String ElderlyRecipientValidEndDate;

            /**
             * ElderlyRecipientContributionRatio.
             * 高齢受給者証一部負担金割合
             * 高齢受給者証に記載されている一部負担金の割合
             * （例）2割負担の時は、"020"と設定する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ElderlyRecipientContributionRatio;

            public String getElderlyRecipientCertificateDate() {
                return ElderlyRecipientCertificateDate;
            }

            public void setElderlyRecipientCertificateDate(String ElderlyRecipientCertificateDate) {
                this.ElderlyRecipientCertificateDate = ElderlyRecipientCertificateDate;
            }

            public String getElderlyRecipientValidStartDate() {
                return ElderlyRecipientValidStartDate;
            }

            public void setElderlyRecipientValidStartDate(String ElderlyRecipientValidStartDate) {
                this.ElderlyRecipientValidStartDate = ElderlyRecipientValidStartDate;
            }

            public String getElderlyRecipientValidEndDate() {
                return ElderlyRecipientValidEndDate;
            }

            public void setElderlyRecipientValidEndDate(String ElderlyRecipientValidEndDate) {
                this.ElderlyRecipientValidEndDate = ElderlyRecipientValidEndDate;
            }

            public String getElderlyRecipientContributionRatio() {
                return ElderlyRecipientContributionRatio;
            }

            public void setElderlyRecipientContributionRatio(String ElderlyRecipientContributionRatio) {
                this.ElderlyRecipientContributionRatio = ElderlyRecipientContributionRatio;
            }

        }

        /**
         * 限度額適用認定証関連情報.
         * 下記をすべて満たす場合に設定する。
         * ・限度額適用認定証同意フラグに同意を示す値が設定されている
         * ・限度額適用認定証情報が存在する
         * ・資格有効性が有効
         * ※医療保険の独自項目。医療扶助の場合、設定しない。
         */
        public static class LimitApplicationCertificateRelatedInfo {

            public LimitApplicationCertificateRelatedInfo() {
            }

            /**
             * LimitApplicationCertificateClassification.
             * 限度額適用認定証区分
             * 証の種類
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD011]を参照
             */
            private String LimitApplicationCertificateClassification;

            /**
             * LimitApplicationCertificateClassificationFlag.
             * 限度額適用認定証適用区分
             * 自己負担限度額を算出する際に適用する分類
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD012]を参照令和4年10月の制度改正（後期高齢者の窓口負担2割化）以降、区分が増える。
             */
            private String LimitApplicationCertificateClassificationFlag;

            /**
             * LimitApplicationCertificateDate (YYYYMMDD).
             * 限度額適用認定証交付年月日
             * 限度額適用認定証が交付された日※令和6年12月2日の制度改正（健康保険証の発行終了）以降、「限度額適用認定証有効開始年月日」と同じ日付を設定する。
             */
            private String LimitApplicationCertificateDate;

            /**
             * LimitApplicationCertificateValidStartDate (YYYYMMDD).
             * 限度額適用認定証有効開始年月日
             * 限度額適用認定証が有効である最初の日
             */
            private String LimitApplicationCertificateValidStartDate;

            /**
             * LimitApplicationCertificateValidEndDate (YYYYMMDD).
             * 限度額適用認定証有効終了年月日
             * 限度額適用認定証が有効である最後の日
             */
            private String LimitApplicationCertificateValidEndDate;

            /**
             * LimitApplicationCertificateLongTermDate (YYYYMMDD).
             * 限度額適用認定証長期入院該当年月日
             * 過去12か月で区分Ⅱの交付を受けていた期間の入院日数が90日を超えた場合に、申請日の翌月1日が設定される。加入者からの申請により、長期入院該当年月日が設定された場合に設定する。
             */
            private String LimitApplicationCertificateLongTermDate;

            public String getLimitApplicationCertificateClassification() {
                return LimitApplicationCertificateClassification;
            }

            public void setLimitApplicationCertificateClassification(String LimitApplicationCertificateClassification) {
                this.LimitApplicationCertificateClassification = LimitApplicationCertificateClassification;
            }

            public String getLimitApplicationCertificateClassificationFlag() {
                return LimitApplicationCertificateClassificationFlag;
            }

            public void setLimitApplicationCertificateClassificationFlag(String LimitApplicationCertificateClassificationFlag) {
                this.LimitApplicationCertificateClassificationFlag = LimitApplicationCertificateClassificationFlag;
            }

            public String getLimitApplicationCertificateDate() {
                return LimitApplicationCertificateDate;
            }

            public void setLimitApplicationCertificateDate(String LimitApplicationCertificateDate) {
                this.LimitApplicationCertificateDate = LimitApplicationCertificateDate;
            }

            public String getLimitApplicationCertificateValidStartDate() {
                return LimitApplicationCertificateValidStartDate;
            }

            public void setLimitApplicationCertificateValidStartDate(String LimitApplicationCertificateValidStartDate) {
                this.LimitApplicationCertificateValidStartDate = LimitApplicationCertificateValidStartDate;
            }

            public String getLimitApplicationCertificateValidEndDate() {
                return LimitApplicationCertificateValidEndDate;
            }

            public void setLimitApplicationCertificateValidEndDate(String LimitApplicationCertificateValidEndDate) {
                this.LimitApplicationCertificateValidEndDate = LimitApplicationCertificateValidEndDate;
            }

            public String getLimitApplicationCertificateLongTermDate() {
                return LimitApplicationCertificateLongTermDate;
            }

            public void setLimitApplicationCertificateLongTermDate(String LimitApplicationCertificateLongTermDate) {
                this.LimitApplicationCertificateLongTermDate = LimitApplicationCertificateLongTermDate;
            }

        }

        /**
         * 特定疾病療養受療証情報リスト.
         * 下記をすべて満たす場合に設定する。
         * ・マイナンバーカードによる資格確認
         * ・特定疾病療養受療証提供同意フラグに提供同意を示す値が設定された場合。
         * ・資格有効性が有効
         * ※医療保険の独自項目。医療扶助の場合、設定しない。
         */
        public static class SpecificDiseasesCertificateList {

            public SpecificDiseasesCertificateList() {
            }

            /**
             * SpecificDiseasesCertificateInfo.
             * 特定疾病療養受療証情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<SpecificDiseasesCertificateInfo> SpecificDiseasesCertificateInfo;

            public List<SpecificDiseasesCertificateInfo> getSpecificDiseasesCertificateInfo() {
                return SpecificDiseasesCertificateInfo;
            }

            public void setSpecificDiseasesCertificateInfo(List<SpecificDiseasesCertificateInfo> SpecificDiseasesCertificateInfo) {
                this.SpecificDiseasesCertificateInfo = SpecificDiseasesCertificateInfo;
            }

        }

        /**
         * 特定疾病療養受療証情報.
         */
        public static class SpecificDiseasesCertificateInfo {

            public SpecificDiseasesCertificateInfo() {
            }

            /**
             * SpecificDiseasesDiseaseCategory.
             * 特定疾病療養受療証認定疾病区分
             * 証が発行される際に認定された疾病に係る分類
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD013]を参照
             */
            private String SpecificDiseasesDiseaseCategory;

            /**
             * SpecificDiseasesCertificateDate (YYYYMMDD).
             * 特定疾病療養受療証交付年月日
             * 特定疾病療養受療証が交付された日※令和6年12月2日の制度改正（健康保険証の発行終了）以降、「特定疾病療養受療証有効開始年月日」と同じ日付を設定する。
             */
            private String SpecificDiseasesCertificateDate;

            /**
             * SpecificDiseasesValidStartDate (YYYYMMDD).
             * 特定疾病療養受療証有効開始年月日
             * 特定疾病療養受療証が有効である最初の日
             */
            private String SpecificDiseasesValidStartDate;

            /**
             * SpecificDiseasesValidEndDate (YYYYMMDD).
             * 特定疾病療養受療証有効終了年月日
             * 自己負担限度額変更、治癒により証を回収した場合に回収の理由が発生した日付
             */
            private String SpecificDiseasesValidEndDate;

            /**
             * SpecificDiseasesSelfPay.
             * 特定疾病療養受療証自己負担限度額
             * 1ヶ月あたりの自己負担限度額
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String SpecificDiseasesSelfPay;

            public String getSpecificDiseasesDiseaseCategory() {
                return SpecificDiseasesDiseaseCategory;
            }

            public void setSpecificDiseasesDiseaseCategory(String SpecificDiseasesDiseaseCategory) {
                this.SpecificDiseasesDiseaseCategory = SpecificDiseasesDiseaseCategory;
            }

            public String getSpecificDiseasesCertificateDate() {
                return SpecificDiseasesCertificateDate;
            }

            public void setSpecificDiseasesCertificateDate(String SpecificDiseasesCertificateDate) {
                this.SpecificDiseasesCertificateDate = SpecificDiseasesCertificateDate;
            }

            public String getSpecificDiseasesValidStartDate() {
                return SpecificDiseasesValidStartDate;
            }

            public void setSpecificDiseasesValidStartDate(String SpecificDiseasesValidStartDate) {
                this.SpecificDiseasesValidStartDate = SpecificDiseasesValidStartDate;
            }

            public String getSpecificDiseasesValidEndDate() {
                return SpecificDiseasesValidEndDate;
            }

            public void setSpecificDiseasesValidEndDate(String SpecificDiseasesValidEndDate) {
                this.SpecificDiseasesValidEndDate = SpecificDiseasesValidEndDate;
            }

            public String getSpecificDiseasesSelfPay() {
                return SpecificDiseasesSelfPay;
            }

            public void setSpecificDiseasesSelfPay(String SpecificDiseasesSelfPay) {
                this.SpecificDiseasesSelfPay = SpecificDiseasesSelfPay;
            }

        }

        /**
         * 医療扶助資格確認結果リスト.
         * ※医療扶助の独自項目。医療保険の場合、設定しない。
         */
        public static class PublicExpenseResultList {

            public PublicExpenseResultList() {
            }

            /**
             * MedicalTicketInfo.
             * 医療券・調剤券情報
             * 医療券・調剤券情報の並び順は下記の①～④に基づいて決定する。
             * ①指定医療機関確認フラグの昇順
             * ※同一医療機関だが、要求のあった（ヘッダ部記載の）医療機関コードと医療券・調剤券の指定医療機関コードが不一致でないかを示すフラグ。
             * ②指定医療機関コードの昇順
             * ③医療券・調剤券有効開始年月日の降順
             * ④医療券・調剤券有効終了年月日の降順
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<MedicalTicketInfo> MedicalTicketInfo;

            public List<MedicalTicketInfo> getMedicalTicketInfo() {
                return MedicalTicketInfo;
            }

            public void setMedicalTicketInfo(List<MedicalTicketInfo> MedicalTicketInfo) {
                this.MedicalTicketInfo = MedicalTicketInfo;
            }

        }

        /**
         * 医療券・調剤券情報.
         * 医療券・調剤券情報の並び順は下記の①～④に基づいて決定する。
         * ①指定医療機関確認フラグの昇順
         * ※同一医療機関だが、要求のあった（ヘッダ部記載の）医療機関コードと医療券・調剤券の指定医療機関コードが不一致でないかを示すフラグ。
         * ②指定医療機関コードの昇順
         * ③医療券・調剤券有効開始年月日の降順
         * ④医療券・調剤券有効終了年月日の降順
         */
        public static class MedicalTicketInfo {

            public MedicalTicketInfo() {
            }

            /**
             * TicketType.
             * 医療券・調剤券別
             * 医療券・調剤券別
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD018]を参照
             */
            private String TicketType;

            /**
             * MedicalTicketValidDate (YYYYMMDD).
             * 医療券・調剤券有効開始年月日
             * 医療券・調剤券に記す診療年月において、有効開始となる日付
             */
            private String MedicalTicketValidDate;

            /**
             * MedicalTicketExpirationDate (YYYYMMDD).
             * 医療券・調剤券有効終了年月日
             * 医療券・調剤券に記す診療年月において、有効終了となる日付
             */
            private String MedicalTicketExpirationDate;

            /**
             * IssueNumber.
             * 交付番号
             * 交付番号全角。
             */
            private String IssueNumber;

            /**
             * MedicalTreatmentMonth (YYYYMM).
             * 診療年月
             * 被保護者が診療を受ける年月
             */
            private String MedicalTreatmentMonth;

            /**
             * DesignatedMedicalInstitutionCode.
             * 指定医療機関コード
             * 被保護者を委託する指定医療機関コード半角数字。
             */
            private String DesignatedMedicalInstitutionCode;

            /**
             * DesignatedMedicalInstitutionFlag.
             * 指定医療機関確認フラグ
             * 同一医療機関だが、要求のあった（ヘッダ部記載の）医療機関コードと医療券・調剤券の指定医療機関コードが不一致でないかを示すフラグ。
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD026]を参照同一医療機関だが不一致となる例
             * ・承継等により医療機関コードが変更となるケースにおいて、旧医療機関コードで要求があった場合、新しい医療機関コードの医療券・調剤券も返却するケース
             * ・医科歯科併設医療機関において、医科の医療機関コードで要求があった場合、歯科の医療機関コードの医療券も返却するケース
             */
            private String DesignatedMedicalInstitutionFlag;

            /**
             * DesignatedMedicalInstitutionName.
             * 指定医療機関名
             * 被保護者を委託する指定医療機関名全半角。
             * 医療機関等マスタから設定する。
             */
            private String DesignatedMedicalInstitutionName;

            /**
             * PrescriptionIssuerMedicalInstitutionCode.
             * 処方箋発行元医療機関コード
             * 処方箋発行元医療機関コード半角数字。
             * 医療券・調剤券別が「01：医療券」の場合、設定しない。
             * 医療券・調剤券別が「02：調剤券」の場合、処方箋の発行なく、外来服薬支援のみを薬局へ委託するケース等においては設定しない。（令和6年7月末～）
             */
            private String PrescriptionIssuerMedicalInstitutionCode;

            /**
             * PrescriptionIssuerMedicalInstitutionName.
             * 処方箋発行元医療機関名
             * 処方箋発行元医療機関名全半角。
             * 医療機関等マスタから設定する。
             * 医療券・調剤券別が「01：医療券」の場合、設定しない。
             * 医療券・調剤券別が「02：調剤券」の場合、処方箋の発行なく、外来服薬支援のみを薬局へ委託するケース等においては設定しない。（令和6年7月末～）
             */
            private String PrescriptionIssuerMedicalInstitutionName;

            /**
             * InjuryName1.
             * 傷病名1
             * 医療券・調剤券に記す傷病名全半角。
             */
            private String InjuryName1;

            /**
             * InjuryName2.
             * 傷病名2
             * 医療券・調剤券に記す傷病名全半角。
             */
            private String InjuryName2;

            /**
             * InjuryName3.
             * 傷病名3
             * 医療券・調剤券に記す傷病名全半角。
             */
            private String InjuryName3;

            /**
             * MedicalTreatmentType.
             * 診療別
             * 診療別
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD019]を参照
             */
            private String MedicalTreatmentType;

            /**
             * SelfPayAmount.
             * 本人支払額（自己負担額）
             * 医療券・調剤券に記す本人支払額（自己負担額）半角数字。
             * 値なし：本人支払額未決定
             * 本人支払額なし：0円
             * 本人支払額あり：1円以上
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String SelfPayAmount;

            /**
             * DistrictContactName.
             * 地区担当員名
             * 医療券・調剤券の内容点検を行った地区担当員名全角。
             */
            private String DistrictContactName;

            /**
             * HandlingContactName.
             * 取扱担当者名
             * 医療券・調剤券の交付事務における取扱責任者名(医療事務担当者名)全角。
             */
            private String HandlingContactName;

            /**
             * SingleOrCombinedUse.
             * 単独・併用別
             * 医療券・調剤券に記す診療年月における単独・併用別
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD020]を参照
             */
            private String SingleOrCombinedUse;

            /**
             * StatusOfSocialInsurance.
             * 社会保険状況
             * 社会保険の該当有無
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD021]を参照※福祉事務所が登録した値を設定する。
             */
            private String StatusOfSocialInsurance;

            /**
             * ConsistencyFlag.
             * 社会保険状況の整合性フラグ
             * マイナンバーカードによる資格確認では、医療券・調剤券情報の社会保険状況が「あり」で、有効な医療保険の資格データが存在しない場合、不整合が起きている旨を通知する。逆に「なし」で、有効な医療保険の資格データが存在する場合も同様に、不整合が起きている旨を通知する。
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD022]を参照※マイナンバーカードによる資格確認の場合、設定する。（被保険者証、医療券・調剤券による資格確認の場合、設定しない。）
             * ※不整合なしの場合、設定しない。
             */
            private String ConsistencyFlag;

            /**
             * StatusOfInfecton.
             * 感染症の予防及び感染症の患者に対する
             * 医療に関する法律第37条の2の該当状況
             * 被保護者の感染症の予防及び感染症の患者に対する医療に関する法律第37条の2の該当有無
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD023]を参照※福祉事務所が登録した値を設定する。
             */
            private String StatusOfInfecton;

            /**
             * StatusOfElderlyMedicalCare.
             * 後期高齢者医療の該当状況
             * 被保護者の後期高齢者医療の該当有無
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD024]を参照※福祉事務所が登録した値を設定する。
             */
            private String StatusOfElderlyMedicalCare;

            /**
             * StatusOfPrefecturalExpenses.
             * 都道府県費の該当状況
             * 被保護者の都道府県費の該当有無
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD025]を参照※福祉事務所が登録した値を設定する。
             */
            private String StatusOfPrefecturalExpenses;

            /**
             * Remarks1.
             * 備考1
             * 以下のいずれかに該当する場合に、備考欄に傷病名、または公費医療の名称を設定する。
             * ①傷病名1～3以外に、医療券/調剤券に記す傷病名がある。
             * ②障害者自立支援法等の公費負担医療が適用される被保護者である。全半角。
             */
            private String Remarks1;

            /**
             * Remarks2.
             * 備考2
             * 以下のいずれかに該当する場合に、備考欄に傷病名、または公費医療の名称を設定する。
             * ①傷病名1～3以外に、医療券・調剤券に記す傷病名がある。
             * ②障害者自立支援法等の公費負担医療が適用される被保護者である全半角。
             */
            private String Remarks2;

            /**
             * Remarks3.
             * 備考3
             * 以下のいずれかに該当する場合に、備考欄に傷病名、または公費医療の名称を設定する。
             * ①傷病名1～3以外に、医療券・調剤券に記す傷病名がある。
             * ②障害者自立支援法等の公費負担医療が適用される被保護者である。全半角。
             */
            private String Remarks3;

            public String getTicketType() {
                return TicketType;
            }

            public void setTicketType(String TicketType) {
                this.TicketType = TicketType;
            }

            public String getMedicalTicketValidDate() {
                return MedicalTicketValidDate;
            }

            public void setMedicalTicketValidDate(String MedicalTicketValidDate) {
                this.MedicalTicketValidDate = MedicalTicketValidDate;
            }

            public String getMedicalTicketExpirationDate() {
                return MedicalTicketExpirationDate;
            }

            public void setMedicalTicketExpirationDate(String MedicalTicketExpirationDate) {
                this.MedicalTicketExpirationDate = MedicalTicketExpirationDate;
            }

            public String getIssueNumber() {
                return IssueNumber;
            }

            public void setIssueNumber(String IssueNumber) {
                this.IssueNumber = IssueNumber;
            }

            public String getMedicalTreatmentMonth() {
                return MedicalTreatmentMonth;
            }

            public void setMedicalTreatmentMonth(String MedicalTreatmentMonth) {
                this.MedicalTreatmentMonth = MedicalTreatmentMonth;
            }

            public String getDesignatedMedicalInstitutionCode() {
                return DesignatedMedicalInstitutionCode;
            }

            public void setDesignatedMedicalInstitutionCode(String DesignatedMedicalInstitutionCode) {
                this.DesignatedMedicalInstitutionCode = DesignatedMedicalInstitutionCode;
            }

            public String getDesignatedMedicalInstitutionFlag() {
                return DesignatedMedicalInstitutionFlag;
            }

            public void setDesignatedMedicalInstitutionFlag(String DesignatedMedicalInstitutionFlag) {
                this.DesignatedMedicalInstitutionFlag = DesignatedMedicalInstitutionFlag;
            }

            public String getDesignatedMedicalInstitutionName() {
                return DesignatedMedicalInstitutionName;
            }

            public void setDesignatedMedicalInstitutionName(String DesignatedMedicalInstitutionName) {
                this.DesignatedMedicalInstitutionName = DesignatedMedicalInstitutionName;
            }

            public String getPrescriptionIssuerMedicalInstitutionCode() {
                return PrescriptionIssuerMedicalInstitutionCode;
            }

            public void setPrescriptionIssuerMedicalInstitutionCode(String PrescriptionIssuerMedicalInstitutionCode) {
                this.PrescriptionIssuerMedicalInstitutionCode = PrescriptionIssuerMedicalInstitutionCode;
            }

            public String getPrescriptionIssuerMedicalInstitutionName() {
                return PrescriptionIssuerMedicalInstitutionName;
            }

            public void setPrescriptionIssuerMedicalInstitutionName(String PrescriptionIssuerMedicalInstitutionName) {
                this.PrescriptionIssuerMedicalInstitutionName = PrescriptionIssuerMedicalInstitutionName;
            }

            public String getInjuryName1() {
                return InjuryName1;
            }

            public void setInjuryName1(String InjuryName1) {
                this.InjuryName1 = InjuryName1;
            }

            public String getInjuryName2() {
                return InjuryName2;
            }

            public void setInjuryName2(String InjuryName2) {
                this.InjuryName2 = InjuryName2;
            }

            public String getInjuryName3() {
                return InjuryName3;
            }

            public void setInjuryName3(String InjuryName3) {
                this.InjuryName3 = InjuryName3;
            }

            public String getMedicalTreatmentType() {
                return MedicalTreatmentType;
            }

            public void setMedicalTreatmentType(String MedicalTreatmentType) {
                this.MedicalTreatmentType = MedicalTreatmentType;
            }

            public String getSelfPayAmount() {
                return SelfPayAmount;
            }

            public void setSelfPayAmount(String SelfPayAmount) {
                this.SelfPayAmount = SelfPayAmount;
            }

            public String getDistrictContactName() {
                return DistrictContactName;
            }

            public void setDistrictContactName(String DistrictContactName) {
                this.DistrictContactName = DistrictContactName;
            }

            public String getHandlingContactName() {
                return HandlingContactName;
            }

            public void setHandlingContactName(String HandlingContactName) {
                this.HandlingContactName = HandlingContactName;
            }

            public String getSingleOrCombinedUse() {
                return SingleOrCombinedUse;
            }

            public void setSingleOrCombinedUse(String SingleOrCombinedUse) {
                this.SingleOrCombinedUse = SingleOrCombinedUse;
            }

            public String getStatusOfSocialInsurance() {
                return StatusOfSocialInsurance;
            }

            public void setStatusOfSocialInsurance(String StatusOfSocialInsurance) {
                this.StatusOfSocialInsurance = StatusOfSocialInsurance;
            }

            public String getConsistencyFlag() {
                return ConsistencyFlag;
            }

            public void setConsistencyFlag(String ConsistencyFlag) {
                this.ConsistencyFlag = ConsistencyFlag;
            }

            public String getStatusOfInfecton() {
                return StatusOfInfecton;
            }

            public void setStatusOfInfecton(String StatusOfInfecton) {
                this.StatusOfInfecton = StatusOfInfecton;
            }

            public String getStatusOfElderlyMedicalCare() {
                return StatusOfElderlyMedicalCare;
            }

            public void setStatusOfElderlyMedicalCare(String StatusOfElderlyMedicalCare) {
                this.StatusOfElderlyMedicalCare = StatusOfElderlyMedicalCare;
            }

            public String getStatusOfPrefecturalExpenses() {
                return StatusOfPrefecturalExpenses;
            }

            public void setStatusOfPrefecturalExpenses(String StatusOfPrefecturalExpenses) {
                this.StatusOfPrefecturalExpenses = StatusOfPrefecturalExpenses;
            }

            public String getRemarks1() {
                return Remarks1;
            }

            public void setRemarks1(String Remarks1) {
                this.Remarks1 = Remarks1;
            }

            public String getRemarks2() {
                return Remarks2;
            }

            public void setRemarks2(String Remarks2) {
                this.Remarks2 = Remarks2;
            }

            public String getRemarks3() {
                return Remarks3;
            }

            public void setRemarks3(String Remarks3) {
                this.Remarks3 = Remarks3;
            }

        }

        /**
         * 処方箋情報.
         * 顔認証機器による資格確認かつ電子処方箋が選択された場合のみ設定する。
         */
        public static class PrescriptionInfo {

            public PrescriptionInfo() {
            }

            /**
             * SelectPrescriptionList.
             * 選択処方箋リスト
             * 顔認証機器で患者が選択した電子処方箋リスト
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<SelectPrescriptionList> SelectPrescriptionList;

            public List<SelectPrescriptionList> getSelectPrescriptionList() {
                return SelectPrescriptionList;
            }

            public void setSelectPrescriptionList(List<SelectPrescriptionList> SelectPrescriptionList) {
                this.SelectPrescriptionList = SelectPrescriptionList;
            }

        }

        /**
         * 選択処方箋リスト.
         * 顔認証機器で患者が選択した電子処方箋リスト
         */
        public static class SelectPrescriptionList {

            public SelectPrescriptionList() {
            }

            /**
             * PrescriptionId.
             * 処方箋ＩＤ
             * 患者が選択した未受付電子処方箋の処方箋ＩＤ
             */
            private String PrescriptionId;

            /**
             * RequestPrescriptionFileName.
             * リクエストファイル名
             * 資格確認の結果得られたアクセスコードを基に電子処方箋取得要求を行った結果により格納される電子処方箋情報のファイル名を設定。顔認証機器による資格確認結果から連携アプリが生成したファイル名を設定。
             */
            private String RequestPrescriptionFileName;

            public String getPrescriptionId() {
                return PrescriptionId;
            }

            public void setPrescriptionId(String PrescriptionId) {
                this.PrescriptionId = PrescriptionId;
            }

            public String getRequestPrescriptionFileName() {
                return RequestPrescriptionFileName;
            }

            public void setRequestPrescriptionFileName(String RequestPrescriptionFileName) {
                this.RequestPrescriptionFileName = RequestPrescriptionFileName;
            }

        }

        /**
         * 閲覧保留文書情報.
         * 顔認証機器による資格確認かつ閲覧保留文書が選択された場合のみ設定する。
         */
        public static class MedicalReferralDocumentInfo {

            public MedicalReferralDocumentInfo() {
            }

            /**
             * SelectMedicalReferralDocumentList.
             * 選択文書リスト
             * 顔認証機器で患者が選択した閲覧保留文書リスト
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<SelectMedicalReferralDocumentList> SelectMedicalReferralDocumentList;

            public List<SelectMedicalReferralDocumentList> getSelectMedicalReferralDocumentList() {
                return SelectMedicalReferralDocumentList;
            }

            public void setSelectMedicalReferralDocumentList(List<SelectMedicalReferralDocumentList> SelectMedicalReferralDocumentList) {
                this.SelectMedicalReferralDocumentList = SelectMedicalReferralDocumentList;
            }

        }

        /**
         * 選択文書リスト.
         * 顔認証機器で患者が選択した閲覧保留文書リスト
         */
        public static class SelectMedicalReferralDocumentList {

            public SelectMedicalReferralDocumentList() {
            }

            /**
             * MedicalReferralDocumentId.
             * 文書情報ＩＤ
             * 患者が選択した閲覧保留文書の文書情報ＩＤ技術解説書 3.2 機能
             * 「機能3：Bundle.identifierの付与」の記載内容を参照
             */
            private String MedicalReferralDocumentId;

            /**
             * RequestMedicalReferralDocumentFileName.
             * リクエストファイル名
             * 資格確認の結果得られたアクセスコードを基に閲覧保留文書受付要求を行った結果により格納される電子カルテ情報共有のファイル名を設定。顔認証機器による資格確認結果から連携アプリが生成したファイル名を設定。
             */
            private String RequestMedicalReferralDocumentFileName;

            public String getMedicalReferralDocumentId() {
                return MedicalReferralDocumentId;
            }

            public void setMedicalReferralDocumentId(String MedicalReferralDocumentId) {
                this.MedicalReferralDocumentId = MedicalReferralDocumentId;
            }

            public String getRequestMedicalReferralDocumentFileName() {
                return RequestMedicalReferralDocumentFileName;
            }

            public void setRequestMedicalReferralDocumentFileName(String RequestMedicalReferralDocumentFileName) {
                this.RequestMedicalReferralDocumentFileName = RequestMedicalReferralDocumentFileName;
            }

        }

        /**
         * ＰＭＨ情報.
         * 資格確認要求医療機関が助成等利用情報対応医療機関、かつ、資格確認対象者に有効な助成等利用情報が存在した場合、かつ、顔認証機器による助成等利用情報提供可否に同意した場合のみ設定する
         */
        public static class PmhInfo {

            public PmhInfo() {
            }

            /**
             * LinkageSystemId.
             * 連携システムＩＤ
             * 連携システムのID
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD044]を参照資格確認要求医療機関が助成等利用情報対応医療機関、かつ、資格確認対象者に有効な助成等利用情報が存在した場合、かつ、顔認証機器による助成等利用情報提供可否に同意した場合のみ設定する。
             */
            private String LinkageSystemId;

            /**
             * LinkageKey.
             * 連携キー
             * PMHから取得した情報をもとに生成した連携キー
             * PMH-ID、連携システムID、資格確認日時分秒ミリ秒（資格確認日+時分秒ミリ秒）、医療機関コードをPMHから提供された共通鍵で暗号化したものを設定する。資格確認要求医療機関が助成等利用情報対応医療機関、かつ、資格確認対象者に有効な助成等利用情報が存在した場合、かつ、顔認証機器による助成等利用情報提供可否に同意した場合のみ設定する。
             */
            private String LinkageKey;

            /**
             * RequestPmhFileName.
             * リクエストファイル名
             * 資格確認の結果得られたPMH-IDを基に助成等利用情報有無要求をオンライン資格確認システムが行い、その結果から顔認証連携アプリにより格納される助成等利用情報の要求ファイル名を設定。
             * 
             * 格納されるファイル名形式は以下となる。
             * 
             * API識別ID:13桁：PMHXXXXXXXreq
             * 区切り文字:1桁：_
             * PMH情報連携ID:16桁：XXXXXXXXXXXXXXXX
             * 年月日時分秒ミリ秒:16桁：YYYYMMDDHHmmssms
             * 区切り文字:1桁：_
             * 顔認証識別:4桁：face
             * 拡張子:4桁：.xml もしくは .zip
             * 例：PMHXXXXXXXreq_XXXXXXXXXXXXXXXXYYYYMMDDHHmmssms_face.xml顔認証機器による資格確認結果から顔認証連携アプリが生成したファイル名を設定。
             */
            private String RequestPmhFileName;

            public String getLinkageSystemId() {
                return LinkageSystemId;
            }

            public void setLinkageSystemId(String LinkageSystemId) {
                this.LinkageSystemId = LinkageSystemId;
            }

            public String getLinkageKey() {
                return LinkageKey;
            }

            public void setLinkageKey(String LinkageKey) {
                this.LinkageKey = LinkageKey;
            }

            public String getRequestPmhFileName() {
                return RequestPmhFileName;
            }

            public void setRequestPmhFileName(String RequestPmhFileName) {
                this.RequestPmhFileName = RequestPmhFileName;
            }

        }

        /**
         * ＰＭＨリクエスト用情報.
         * 資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
         * HIS(レセコン含む)からPMHへリクエストする際に利用する情報
         * ※当インターフェイスは、今後使用を開始する予定です。当インターフェイス利用を開始する際は、デジタル庁HP等でご案内します。
         */
        public static class PmhRequestInfo {

            public PmhRequestInfo() {
            }

            /**
             * PmhRequestLinkageSystemId.
             * 連携システムＩＤ
             * 情報取得可能な連携システムIDの和
             * オンライン資格確認システムがPMHから取得した連携システムIDの情報によって、下記のように値を設定する。
             * PMHは連携システムIDの和を元に、連携システムIDに応じた照会結果を返却する。（例として連携システムID和が6の場合、母子保険と予防接種の照会結果がPMHから返却される）
             * 
             * 例：
             * 母子保健情報のみ情報取得可能：2
             * 予防接種情報のみ情報取得可能：4
             * 介護保険情報のみ情報取得可能：8
             * 母子保健と予防接種の情報取得可能：6(2+4)
             * 母子保健と介護保険の情報取得可能：10(2+8)
             * 予防接種と介護保険の情報取得可能：12(4+8)
             * 母子保健と予防接種と介護保険の情報取得可能：14(2+4+8)
             * 
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD044]を参照資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String PmhRequestLinkageSystemId;

            /**
             * PmhRequestLinkageKey.
             * 連携キー
             * PMHから取得した情報をもとに生成した連携キー
             * PMH-ID、連携システムID、資格確認日時分秒ミリ秒（資格確認日+時分秒ミリ秒）、医療機関コードをPMHから提供された共通鍵で暗号化したものを設定する。資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
             */
            private String PmhRequestLinkageKey;

            /**
             * PmhRequestInitializationVector.
             * 初期化ベクトル
             * 連携キーを共通鍵方式で暗号化する乱数値資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
             */
            private String PmhRequestInitializationVector;

            /**
             * PmhRequestSequenceNumber.
             * シーケンスNo
             * PMHシステムのAPIを呼出した際にPMHシステム側で処理を一意に識別するために採番するシーケンス番号資格確認要求医療機関がPMHサービス利用設定済、かつ、資格確認対象者に有効なPMHの情報が存在した場合のみ設定する。
             */
            private String PmhRequestSequenceNumber;

            public String getPmhRequestLinkageSystemId() {
                return PmhRequestLinkageSystemId;
            }

            public void setPmhRequestLinkageSystemId(String PmhRequestLinkageSystemId) {
                this.PmhRequestLinkageSystemId = PmhRequestLinkageSystemId;
            }

            public String getPmhRequestLinkageKey() {
                return PmhRequestLinkageKey;
            }

            public void setPmhRequestLinkageKey(String PmhRequestLinkageKey) {
                this.PmhRequestLinkageKey = PmhRequestLinkageKey;
            }

            public String getPmhRequestInitializationVector() {
                return PmhRequestInitializationVector;
            }

            public void setPmhRequestInitializationVector(String PmhRequestInitializationVector) {
                this.PmhRequestInitializationVector = PmhRequestInitializationVector;
            }

            public String getPmhRequestSequenceNumber() {
                return PmhRequestSequenceNumber;
            }

            public void setPmhRequestSequenceNumber(String PmhRequestSequenceNumber) {
                this.PmhRequestSequenceNumber = PmhRequestSequenceNumber;
            }

        }

    }

}
