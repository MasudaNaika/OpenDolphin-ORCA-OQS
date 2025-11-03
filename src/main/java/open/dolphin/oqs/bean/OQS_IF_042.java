package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 医療機関環境設定情報照会結果 OQS-IF-042 OQSsiinq01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class OQS_IF_042 {

    public OQS_IF_042() {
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
         * MedicalInstitutionCode.
         * 医療機関コード
         * 保険医療機関について定められた10桁のコード
         * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））医療機関環境設定情報照会要求の情報をそのまま転記する
         */
        private String MedicalInstitutionCode;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）医療機関環境設定情報照会要求の情報をそのまま転記する
         */
        private String ArbitraryFileIdentifier;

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
         * InquiryFlag.
         * 照会区分
         * 固定値で「00」を設定する。
         */
        private String InquiryFlag;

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
         * EnvironmentSettingSearchResultInfo.
         * 環境設定情報照会結果情報
         * 資格設定情報の照会結果を返却する。
         */
        private EnvironmentSettingSearchResultInfo EnvironmentSettingSearchResultInfo;

        public String getInquiryFlag() {
            return InquiryFlag;
        }

        public void setInquiryFlag(String InquiryFlag) {
            this.InquiryFlag = InquiryFlag;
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

        public EnvironmentSettingSearchResultInfo getEnvironmentSettingSearchResultInfo() {
            return EnvironmentSettingSearchResultInfo;
        }

        public void setEnvironmentSettingSearchResultInfo(EnvironmentSettingSearchResultInfo EnvironmentSettingSearchResultInfo) {
            this.EnvironmentSettingSearchResultInfo = EnvironmentSettingSearchResultInfo;
        }

        /**
         * 環境設定情報照会結果情報.
         * 資格設定情報の照会結果を返却する。
         */
        public static class EnvironmentSettingSearchResultInfo {

            public EnvironmentSettingSearchResultInfo() {
            }

            /**
             * EnvironmentDependentInfo.
             * 環境依存項目情報
             * 環境依存項目の照会結果を返却する。
             */
            private EnvironmentDependentInfo EnvironmentDependentInfo;

            /**
             * ConsUsageInfoList.
             * 閲覧同意利用有無情報リスト
             */
            private ConsUsageInfoList ConsUsageInfoList;

            /**
             * PrescriptionServiceInfo.
             * 電子処方箋管理サービス情報
             * 電子処方箋管理サービス情報の照会結果を返却する。
             */
            private PrescriptionServiceInfo PrescriptionServiceInfo;

            /**
             * MedicalAssistanceInfo.
             * 医療扶助管理関連項目
             * 医療扶助管理関連項目の照会結果を返却する。
             */
            private MedicalAssistanceInfo MedicalAssistanceInfo;

            /**
             * PublicMedicalHubInfo.
             * 助成等利用関連項目
             * 助成等利用関連項目の照会結果を返却する。リリースのタイミングで先行医療機関のみ表示
             */
            private PublicMedicalHubInfo PublicMedicalHubInfo;

            /**
             * VisitAndOnlineInfo.
             * 訪問診療等・オンライン診療等関連項目
             * 訪問診療等・オンライン診療等関連項目の照会結果を返却する。
             */
            private VisitAndOnlineInfo VisitAndOnlineInfo;

            /**
             * MedicalInstitutionInfoForWeb.
             * Webサービス用医療機関等情報
             * 医療機関毎に、Webサービス表示用に設定された名称を返却する。未設定の場合は空の情報が設定される。
             */
            private String MedicalInstitutionInfoForWeb;

            /**
             * EmergencyMedicalInfo.
             * 救急時医療情報関連項目
             * 救急時医療情報関連項目の照会結果を返却する。※令和6年10月以降に出力される項目です。
             */
            private EmergencyMedicalInfo EmergencyMedicalInfo;

            /**
             * ClinicalInformationSharingServiceInfo.
             * 電子カルテ情報共有サービス情報
             * 電子カルテ情報共有サービス情報の照会結果を返却する。
             */
            private ClinicalInformationSharingServiceInfo ClinicalInformationSharingServiceInfo;

            /**
             * ConsiderationsForAll.
             * 留意事項（全体）
             * 留意事項（全体）を返却する。
             */
            private String ConsiderationsForAll;

            public EnvironmentDependentInfo getEnvironmentDependentInfo() {
                return EnvironmentDependentInfo;
            }

            public void setEnvironmentDependentInfo(EnvironmentDependentInfo EnvironmentDependentInfo) {
                this.EnvironmentDependentInfo = EnvironmentDependentInfo;
            }

            public ConsUsageInfoList getConsUsageInfoList() {
                return ConsUsageInfoList;
            }

            public void setConsUsageInfoList(ConsUsageInfoList ConsUsageInfoList) {
                this.ConsUsageInfoList = ConsUsageInfoList;
            }

            public PrescriptionServiceInfo getPrescriptionServiceInfo() {
                return PrescriptionServiceInfo;
            }

            public void setPrescriptionServiceInfo(PrescriptionServiceInfo PrescriptionServiceInfo) {
                this.PrescriptionServiceInfo = PrescriptionServiceInfo;
            }

            public MedicalAssistanceInfo getMedicalAssistanceInfo() {
                return MedicalAssistanceInfo;
            }

            public void setMedicalAssistanceInfo(MedicalAssistanceInfo MedicalAssistanceInfo) {
                this.MedicalAssistanceInfo = MedicalAssistanceInfo;
            }

            public PublicMedicalHubInfo getPublicMedicalHubInfo() {
                return PublicMedicalHubInfo;
            }

            public void setPublicMedicalHubInfo(PublicMedicalHubInfo PublicMedicalHubInfo) {
                this.PublicMedicalHubInfo = PublicMedicalHubInfo;
            }

            public VisitAndOnlineInfo getVisitAndOnlineInfo() {
                return VisitAndOnlineInfo;
            }

            public void setVisitAndOnlineInfo(VisitAndOnlineInfo VisitAndOnlineInfo) {
                this.VisitAndOnlineInfo = VisitAndOnlineInfo;
            }

            public String getMedicalInstitutionInfoForWeb() {
                return MedicalInstitutionInfoForWeb;
            }

            public void setMedicalInstitutionInfoForWeb(String MedicalInstitutionInfoForWeb) {
                this.MedicalInstitutionInfoForWeb = MedicalInstitutionInfoForWeb;
            }

            public EmergencyMedicalInfo getEmergencyMedicalInfo() {
                return EmergencyMedicalInfo;
            }

            public void setEmergencyMedicalInfo(EmergencyMedicalInfo EmergencyMedicalInfo) {
                this.EmergencyMedicalInfo = EmergencyMedicalInfo;
            }

            public ClinicalInformationSharingServiceInfo getClinicalInformationSharingServiceInfo() {
                return ClinicalInformationSharingServiceInfo;
            }

            public void setClinicalInformationSharingServiceInfo(ClinicalInformationSharingServiceInfo ClinicalInformationSharingServiceInfo) {
                this.ClinicalInformationSharingServiceInfo = ClinicalInformationSharingServiceInfo;
            }

            public String getConsiderationsForAll() {
                return ConsiderationsForAll;
            }

            public void setConsiderationsForAll(String ConsiderationsForAll) {
                this.ConsiderationsForAll = ConsiderationsForAll;
            }

        }

        /**
         * 環境依存項目情報.
         * 環境依存項目の照会結果を返却する。
         */
        public static class EnvironmentDependentInfo {

            public EnvironmentDependentInfo() {
            }

            /**
             * CharacterCodeIdentifier.
             * 利用文字コード
             * 医療機関にて使用する文字コードを指定する識別コード
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD005]を参照
             */
            private String CharacterCodeIdentifier;

            public String getCharacterCodeIdentifier() {
                return CharacterCodeIdentifier;
            }

            public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
                this.CharacterCodeIdentifier = CharacterCodeIdentifier;
            }

        }

        /**
         * 閲覧同意利用有無情報リスト.
         */
        public static class ConsUsageInfoList {

            public ConsUsageInfoList() {
            }

            /**
             * ConsUsageInfo.
             * 閲覧同意利用有無情報
             * 閲覧同意の利用有無の更新要求を設定する。
             * 閲覧同意種別ごとに照会情報を設定する。閲覧利用区分ごとに閲覧同意情報種別、同意情報利用設定を返却する
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<ConsUsageInfo> ConsUsageInfo;

            public List<ConsUsageInfo> getConsUsageInfo() {
                return ConsUsageInfo;
            }

            public void setConsUsageInfo(List<ConsUsageInfo> ConsUsageInfo) {
                this.ConsUsageInfo = ConsUsageInfo;
            }

        }

        /**
         * 閲覧同意利用有無情報.
         * 閲覧同意の利用有無の更新要求を設定する。
         * 閲覧同意種別ごとに照会情報を設定する。閲覧利用区分ごとに閲覧同意情報種別、同意情報利用設定を返却する
         */
        public static class ConsUsageInfo {

            public ConsUsageInfo() {
            }

            /**
             * ConsInfoType.
             * 閲覧同意情報種別
             * 要求情報種別を確認するための区分
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD036]を参照
             */
            private String ConsInfoType;

            /**
             * ConsUsageSetting.
             * 同意情報種別利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照電子カルテ情報共有サービスが「1:利用する」に設定されていた場合は、各閲覧同意情報種別に含まれる臨床情報の利用区分も「1:利用する」に設定されている
             */
            private String ConsUsageSetting;

            public String getConsInfoType() {
                return ConsInfoType;
            }

            public void setConsInfoType(String ConsInfoType) {
                this.ConsInfoType = ConsInfoType;
            }

            public String getConsUsageSetting() {
                return ConsUsageSetting;
            }

            public void setConsUsageSetting(String ConsUsageSetting) {
                this.ConsUsageSetting = ConsUsageSetting;
            }

        }

        /**
         * 電子処方箋管理サービス情報.
         * 電子処方箋管理サービス情報の照会結果を返却する。
         */
        public static class PrescriptionServiceInfo {

            public PrescriptionServiceInfo() {
            }

            /**
             * PrescriptionFlag.
             * 電子処方箋利用区分
             * 電子処方箋の利用状態を確認するための区分
             * 
             * ※薬局以外の場合コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD038]を参照
             * ※薬局の場合コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String PrescriptionFlag;

            /**
             * IssueTypeSelectTiming.
             * 処方箋発行形態選択タイミング
             * 電子処方箋の発行形態を選択するタイミングを確認するための区分
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD039]を参照※薬局の場合、設定しない（出現しない）。
             */
            private String IssueTypeSelectTiming;

            /**
             * RefillFlag.
             * リフィル処方箋利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照※薬局以外の場合、設定しない（出現しない）。
             */
            private String RefillFlag;

            public String getPrescriptionFlag() {
                return PrescriptionFlag;
            }

            public void setPrescriptionFlag(String PrescriptionFlag) {
                this.PrescriptionFlag = PrescriptionFlag;
            }

            public String getIssueTypeSelectTiming() {
                return IssueTypeSelectTiming;
            }

            public void setIssueTypeSelectTiming(String IssueTypeSelectTiming) {
                this.IssueTypeSelectTiming = IssueTypeSelectTiming;
            }

            public String getRefillFlag() {
                return RefillFlag;
            }

            public void setRefillFlag(String RefillFlag) {
                this.RefillFlag = RefillFlag;
            }

        }

        /**
         * 医療扶助管理関連項目.
         * 医療扶助管理関連項目の照会結果を返却する。
         */
        public static class MedicalAssistanceInfo {

            public MedicalAssistanceInfo() {
            }

            /**
             * MedicalAssistanceUsageSetting.
             * 医療扶助情報利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String MedicalAssistanceUsageSetting;

            public String getMedicalAssistanceUsageSetting() {
                return MedicalAssistanceUsageSetting;
            }

            public void setMedicalAssistanceUsageSetting(String MedicalAssistanceUsageSetting) {
                this.MedicalAssistanceUsageSetting = MedicalAssistanceUsageSetting;
            }

        }

        /**
         * 助成等利用関連項目.
         * 助成等利用関連項目の照会結果を返却する。リリースのタイミングで先行医療機関のみ表示
         */
        public static class PublicMedicalHubInfo {

            public PublicMedicalHubInfo() {
            }

            /**
             * ConsiderationsForPmh.
             * 留意事項（助成等利用関連項目）
             * 留意事項（助成等利用関連項目）を返却する。
             */
            private String ConsiderationsForPmh;

            /**
             * MedicalSubsidyUsageSetting.
             * 医療費助成情報利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String MedicalSubsidyUsageSetting;

            /**
             * MaternalHealthUsageSetting.
             * 母子保健情報利用設定（仮）
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照※予防接種と母子保健は検討中のため記載内容が変更となる可能性がございます。
             */
            private String MaternalHealthUsageSetting;

            /**
             * VaccinationUsageSetting.
             * 予防接種情報利用設定（仮）
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照※予防接種と母子保健は検討中のため記載内容が変更となる可能性がございます。
             */
            private String VaccinationUsageSetting;

            /**
             * CareInsuranceUsageSetting.
             * 介護保険情報利用設定（仮）
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照※当インターフェイスは、今後使用を開始する予定です。当インターフェイス利用を開始する際は、デジタル庁HP等でご案内します。
             */
            private String CareInsuranceUsageSetting;

            public String getConsiderationsForPmh() {
                return ConsiderationsForPmh;
            }

            public void setConsiderationsForPmh(String ConsiderationsForPmh) {
                this.ConsiderationsForPmh = ConsiderationsForPmh;
            }

            public String getMedicalSubsidyUsageSetting() {
                return MedicalSubsidyUsageSetting;
            }

            public void setMedicalSubsidyUsageSetting(String MedicalSubsidyUsageSetting) {
                this.MedicalSubsidyUsageSetting = MedicalSubsidyUsageSetting;
            }

            public String getMaternalHealthUsageSetting() {
                return MaternalHealthUsageSetting;
            }

            public void setMaternalHealthUsageSetting(String MaternalHealthUsageSetting) {
                this.MaternalHealthUsageSetting = MaternalHealthUsageSetting;
            }

            public String getVaccinationUsageSetting() {
                return VaccinationUsageSetting;
            }

            public void setVaccinationUsageSetting(String VaccinationUsageSetting) {
                this.VaccinationUsageSetting = VaccinationUsageSetting;
            }

            public String getCareInsuranceUsageSetting() {
                return CareInsuranceUsageSetting;
            }

            public void setCareInsuranceUsageSetting(String CareInsuranceUsageSetting) {
                this.CareInsuranceUsageSetting = CareInsuranceUsageSetting;
            }

        }

        /**
         * 訪問診療等・オンライン診療等関連項目.
         * 訪問診療等・オンライン診療等関連項目の照会結果を返却する。
         */
        public static class VisitAndOnlineInfo {

            public VisitAndOnlineInfo() {
            }

            /**
             * VisitUsageSetting.
             * 訪問診療等機能利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String VisitUsageSetting;

            /**
             * OnlineUsageSetting.
             * オンライン診療等機能利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String OnlineUsageSetting;

            /**
             * Considerations.
             * 留意事項
             * 留意事項（訪問診療等・オンライン診療等に関連する項目）を返却する。
             */
            private String Considerations;

            public String getVisitUsageSetting() {
                return VisitUsageSetting;
            }

            public void setVisitUsageSetting(String VisitUsageSetting) {
                this.VisitUsageSetting = VisitUsageSetting;
            }

            public String getOnlineUsageSetting() {
                return OnlineUsageSetting;
            }

            public void setOnlineUsageSetting(String OnlineUsageSetting) {
                this.OnlineUsageSetting = OnlineUsageSetting;
            }

            public String getConsiderations() {
                return Considerations;
            }

            public void setConsiderations(String Considerations) {
                this.Considerations = Considerations;
            }

        }

        /**
         * 救急時医療情報関連項目.
         * 救急時医療情報関連項目の照会結果を返却する。※令和6年10月以降に出力される項目です。
         */
        public static class EmergencyMedicalInfo {

            public EmergencyMedicalInfo() {
            }

            /**
             * EmergencyMedicalUsageSetting.
             * 救急時医療情報利用設定
             * 要求情報の利用設定を返却する区分
             * 「0:利用しない」「1:利用する」
             * 
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照※令和6年10月以降に出力される項目です。
             */
            private String EmergencyMedicalUsageSetting;

            public String getEmergencyMedicalUsageSetting() {
                return EmergencyMedicalUsageSetting;
            }

            public void setEmergencyMedicalUsageSetting(String EmergencyMedicalUsageSetting) {
                this.EmergencyMedicalUsageSetting = EmergencyMedicalUsageSetting;
            }

        }

        /**
         * 電子カルテ情報共有サービス情報.
         * 電子カルテ情報共有サービス情報の照会結果を返却する。
         */
        public static class ClinicalInformationSharingServiceInfo {

            public ClinicalInformationSharingServiceInfo() {
            }

            /**
             * ClinicalInformationSharingFlag.
             * 電子カルテ情報共有サービス利用区分
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD037]を参照
             */
            private String ClinicalInformationSharingFlag;

            public String getClinicalInformationSharingFlag() {
                return ClinicalInformationSharingFlag;
            }

            public void setClinicalInformationSharingFlag(String ClinicalInformationSharingFlag) {
                this.ClinicalInformationSharingFlag = ClinicalInformationSharingFlag;
            }

        }

    }

}
