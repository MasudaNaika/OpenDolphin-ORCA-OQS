package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;
import open.dolphin.common.util.ToNumberSerializer;

/**
 * 特定健診情報閲覧結果 TKK-IF-002 TKKsiquc01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class TKK_IF_002 {

    public TKK_IF_002() {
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
         * 処理実行日時
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String ProcessExecutionTime;

        /**
         * RequestInfo.
         * 要求情報
         * 出現回数によらず、要求の情報をそのまま転記する。
         */
        private RequestInfo RequestInfo;

        /**
         * QualificationsInfo.
         * 資格情報
         * 資格情報が取得できた場合に設定する。
         * ※医療保険と医療扶助の両方の資格情報が取得できた場合、医療保険の資格情報を設定する。
         */
        private QualificationsInfo QualificationsInfo;

        /**
         * ResultCode.
         * 処理結果区分（特定健診）
         * 処理結果を表す区分
         * ※コード値は、別紙5-2 業務コード仕様[TKKCD003]を参照
         */
        private String ResultCode;

        /**
         * MessageId.
         * メッセージＩＤ
         * 処理結果に対するメッセージコードを設定する。
         * ※コード値は、別紙6-2 処理結果コードを参照
         */
        private String MessageId;

        /**
         * MessageContents.
         * メッセージ内容
         * メッセージコードに対応するメッセージ内容を設定する。
         * ※メッセージ内容は、別紙6-2 処理結果コードを参照
         */
        private String MessageContents;

        /**
         * CharacterCodeIdentifier.
         * 文字コード識別
         * 結果ファイル出力用の文字コードを指定する識別コード
         * ※コード値は、別紙5-1_業務コード仕様（オンライン資格確認）[OQSCD005]を参照医療機関が予めオンライン資格確認システムに登録している文字コード識別を設定する。
         * ※要求情報にエラーがある場合、「0：UTF-8」とする。
         */
        private String CharacterCodeIdentifier;

        public String getProcessExecutionTime() {
            return ProcessExecutionTime;
        }

        public void setProcessExecutionTime(String ProcessExecutionTime) {
            this.ProcessExecutionTime = ProcessExecutionTime;
        }

        public RequestInfo getRequestInfo() {
            return RequestInfo;
        }

        public void setRequestInfo(RequestInfo RequestInfo) {
            this.RequestInfo = RequestInfo;
        }

        public QualificationsInfo getQualificationsInfo() {
            return QualificationsInfo;
        }

        public void setQualificationsInfo(QualificationsInfo QualificationsInfo) {
            this.QualificationsInfo = QualificationsInfo;
        }

        public String getResultCode() {
            return ResultCode;
        }

        public void setResultCode(String ResultCode) {
            this.ResultCode = ResultCode;
        }

        public String getMessageId() {
            return MessageId;
        }

        public void setMessageId(String MessageId) {
            this.MessageId = MessageId;
        }

        public String getMessageContents() {
            return MessageContents;
        }

        public void setMessageContents(String MessageContents) {
            this.MessageContents = MessageContents;
        }

        public String getCharacterCodeIdentifier() {
            return CharacterCodeIdentifier;
        }

        public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
            this.CharacterCodeIdentifier = CharacterCodeIdentifier;
        }

        /**
         * 要求情報.
         * 出現回数によらず、要求の情報をそのまま転記する。
         */
        public static class RequestInfo {

            public RequestInfo() {
            }

            /**
             * ReqMedicalInstitutionCode.
             * 要求医療機関コード
             * 保険医療機関について定められた10桁のコード
             * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関コード（7桁））要求の情報をそのまま転記する。
             */
            private String ReqMedicalInstitutionCode;

            /**
             * ReqInsurerNumber.
             * 要求保険者番号
             * 券面記載の保険者番号
             * 医療扶助の場合、券面記載の公費負担者番号要求の情報をそのまま転記する。
             * 救急時医療情報閲覧における被保険者証情報による検索の場合、オン資に登録されている最新の保険者番号を設定する。
             * 救急時医療情報閲覧における4情報による検索の場合、4情報で特定した個人の最新の保険者番号を設定する。
             */
            private String ReqInsurerNumber;

            /**
             * ReqInsuranceCardSymbol.
             * 要求被保険者証等記号
             * 券面記載の被保険者証等記号要求の情報をそのまま転記する。
             * 救急時医療情報閲覧における被保険者証情報による検索の場合、オン資に登録されている最新の被保険者証等記号を設定する。
             * 救急時医療情報閲覧における4情報による検索の場合、4情報で特定した個人の最新の被保険者証等記号を設定する。
             */
            private String ReqInsuranceCardSymbol;

            /**
             * ReqInsuredPersonIdentificationNumber.
             * 要求被保険者証等番号
             * 券面記載の被保険者証等番号
             * 医療扶助の場合、券面記載の受給者番号（7桁固定）要求の情報をそのまま転記する。
             * 救急時医療情報閲覧における被保険者証情報による検索の場合、オン資に登録されている最新の被保険者証等番号を設定する。
             * 救急時医療情報閲覧における4情報による検索の場合、4情報で特定した個人の最新の被保険者証等番号を設定する。
             */
            private String ReqInsuredPersonIdentificationNumber;

            /**
             * ReqBranchNumber.
             * 要求枝番
             * 券面記載の枝番（2桁の番号）要求の情報をそのまま転記する。
             * 救急時医療情報閲覧における被保険者証情報による検索の場合、オン資に登録されている最新の枝番を設定する。
             * 救急時医療情報閲覧における4情報による検索の場合、4情報で特定した個人の最新の枝番を設定する。
             */
            private String ReqBranchNumber;

            /**
             * ReqArbitraryFileIdentifier.
             * 要求任意のファイル識別子（医療機関固有項目）
             * 医療機関ごとに使用できる項目（使用は任意）要求の情報をそのまま転記する。
             */
            private String ReqArbitraryFileIdentifier;

            /**
             * ReqFileCategory.
             * 要求ファイル種別
             * 取得要求対象のファイル種別を設定する区分
             * ※コード値は、別紙5-2 業務コード仕様[TKKCD001]を参照要求の情報をそのまま転記する。
             */
            private String ReqFileCategory;

            /**
             * ReqMedicalTreatmentFlag.
             * 要求診療区分
             * 診療の種類
             * 「1:外来」「2:訪問診療等」「3:オンライン診療等」「4:救急時」
             * ※詳細は、別紙5-2_業務コード仕様（薬剤情報等・特定健診情報）[TKKCD005]を参照要求の情報をそのまま転記する。
             */
            private String ReqMedicalTreatmentFlag;

            public String getReqMedicalInstitutionCode() {
                return ReqMedicalInstitutionCode;
            }

            public void setReqMedicalInstitutionCode(String ReqMedicalInstitutionCode) {
                this.ReqMedicalInstitutionCode = ReqMedicalInstitutionCode;
            }

            public String getReqInsurerNumber() {
                return ReqInsurerNumber;
            }

            public void setReqInsurerNumber(String ReqInsurerNumber) {
                this.ReqInsurerNumber = ReqInsurerNumber;
            }

            public String getReqInsuranceCardSymbol() {
                return ReqInsuranceCardSymbol;
            }

            public void setReqInsuranceCardSymbol(String ReqInsuranceCardSymbol) {
                this.ReqInsuranceCardSymbol = ReqInsuranceCardSymbol;
            }

            public String getReqInsuredPersonIdentificationNumber() {
                return ReqInsuredPersonIdentificationNumber;
            }

            public void setReqInsuredPersonIdentificationNumber(String ReqInsuredPersonIdentificationNumber) {
                this.ReqInsuredPersonIdentificationNumber = ReqInsuredPersonIdentificationNumber;
            }

            public String getReqBranchNumber() {
                return ReqBranchNumber;
            }

            public void setReqBranchNumber(String ReqBranchNumber) {
                this.ReqBranchNumber = ReqBranchNumber;
            }

            public String getReqArbitraryFileIdentifier() {
                return ReqArbitraryFileIdentifier;
            }

            public void setReqArbitraryFileIdentifier(String ReqArbitraryFileIdentifier) {
                this.ReqArbitraryFileIdentifier = ReqArbitraryFileIdentifier;
            }

            public String getReqFileCategory() {
                return ReqFileCategory;
            }

            public void setReqFileCategory(String ReqFileCategory) {
                this.ReqFileCategory = ReqFileCategory;
            }

            public String getReqMedicalTreatmentFlag() {
                return ReqMedicalTreatmentFlag;
            }

            public void setReqMedicalTreatmentFlag(String ReqMedicalTreatmentFlag) {
                this.ReqMedicalTreatmentFlag = ReqMedicalTreatmentFlag;
            }

        }

        /**
         * 資格情報.
         * 資格情報が取得できた場合に設定する。
         * ※医療保険と医療扶助の両方の資格情報が取得できた場合、医療保険の資格情報を設定する。
         */
        public static class QualificationsInfo {

            public QualificationsInfo() {
            }

            /**
             * InsurerNumber.
             * 保険者番号
             * 最新の保険者番号
             * 医療扶助の場合、最新の公費負担者番号オンライン資格確認システムより情報を取得
             * 保険者番号が8桁に満たない場合は、先頭から"スペース"を記録し、8桁で設定する。（市町村国保の保険者番号は、退職（「67」）を除き有効桁数6桁であるため、先頭2桁は先頭スペース詰とする。）
             * ※医療扶助で、要求医療機関（薬局）コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsurerNumber;

            /**
             * InsuranceCardSymbol.
             * 被保険者証等記号
             * 最新の被保険者証等記号オンライン資格確認システムより情報を取得
             * ※被保険者証等記号の設定が無い保険者の場合、設定しない（出現しない）。
             * ※医療扶助の場合、設定しない（出現しない）。
             * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
             */
            private String InsuranceCardSymbol;

            /**
             * InsuredPersonIdentificationNumber.
             * 被保険者証等番号
             * 最新の被保険者証等番号
             * 医療扶助の場合、最新の受給者番号（半角数字7桁）オンライン資格確認システムより情報を取得
             * ※医療扶助で、要求医療機関（薬局）コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsuredPersonIdentificationNumber;

            /**
             * BranchNumber.
             * 枝番
             * 最新の枝番オンライン資格確認システムより情報を取得
             * ※後期高齢者と医療扶助の場合、設定しない（出現しない）こと。後期高齢者と医療扶助以外の場合、必ず設定する（出現する）こと。
             * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
             */
            private String BranchNumber;

            /**
             * KanasName.
             * カナ氏名
             * 最新のカナ氏名
             * 券面の加入者の氏名カナオンライン資格確認システムより情報を取得
             */
            private String KanasName;

            /**
             * KanasName2.
             * カナ氏名（その他）
             * 最新のカナ氏名
             * 通称等の理由で券面記載氏名とは別の氏名カナオンライン資格確認システムより情報を取得
             */
            private String KanasName2;

            /**
             * Name.
             * 氏名
             * 最新の氏名
             * 券面の加入者の氏名オンライン資格確認システムより情報を取得
             */
            private String Name;

            /**
             * Name2.
             * 氏名（その他）
             * 最新の氏名
             * 通称等の理由で券面記載氏名とは別の氏名オンライン資格確認システムより情報を取得
             */
            private String Name2;

            /**
             * Birthday (YYYYMMDD).
             * 生年月日
             * 最新の生年月日
             * 券面の生年月日オンライン資格確認システムより情報を取得
             * 西暦で設定する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Birthday;

            /**
             * Age.
             * 年齢
             * 年齢オンライン資格確認システムより取得した生年月日から算出
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Age;

            /**
             * AdministrativeGenderCode.
             * 男女区分１
             * 男女の別を示す区分
             * 券面表面の性別を表すコード
             * ※コード値は、別紙5-2 業務コード仕様[TKKCD002]を参照オンライン資格確認システムより情報を取得
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String AdministrativeGenderCode;

            /**
             * AdministrativeGenderCode2.
             * 男女区分２
             * 男女の別を示す区分
             * 「平成24年9月21日事務連絡　被保険者証の性別表記について」に基づく取り扱いを設定している場合に設定
             * ※コード値は、別紙5-2 業務コード仕様[TKKCD004]を参照オンライン資格確認システムより情報を取得
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String AdministrativeGenderCode2;

            /**
             * ReferenceNumber.
             * 照会番号
             * 医療機関にて登録する任意の番号空白が設定されている場合は、登録なしと見なし設定しない。
             */
            private String ReferenceNumber;

            public String getInsurerNumber() {
                return InsurerNumber;
            }

            public void setInsurerNumber(String InsurerNumber) {
                this.InsurerNumber = InsurerNumber;
            }

            public String getInsuranceCardSymbol() {
                return InsuranceCardSymbol;
            }

            public void setInsuranceCardSymbol(String InsuranceCardSymbol) {
                this.InsuranceCardSymbol = InsuranceCardSymbol;
            }

            public String getInsuredPersonIdentificationNumber() {
                return InsuredPersonIdentificationNumber;
            }

            public void setInsuredPersonIdentificationNumber(String InsuredPersonIdentificationNumber) {
                this.InsuredPersonIdentificationNumber = InsuredPersonIdentificationNumber;
            }

            public String getBranchNumber() {
                return BranchNumber;
            }

            public void setBranchNumber(String BranchNumber) {
                this.BranchNumber = BranchNumber;
            }

            public String getKanasName() {
                return KanasName;
            }

            public void setKanasName(String KanasName) {
                this.KanasName = KanasName;
            }

            public String getKanasName2() {
                return KanasName2;
            }

            public void setKanasName2(String KanasName2) {
                this.KanasName2 = KanasName2;
            }

            public String getName() {
                return Name;
            }

            public void setName(String Name) {
                this.Name = Name;
            }

            public String getName2() {
                return Name2;
            }

            public void setName2(String Name2) {
                this.Name2 = Name2;
            }

            public String getBirthday() {
                return Birthday;
            }

            public void setBirthday(String Birthday) {
                this.Birthday = Birthday;
            }

            public String getAge() {
                return Age;
            }

            public void setAge(String Age) {
                this.Age = Age;
            }

            public String getAdministrativeGenderCode() {
                return AdministrativeGenderCode;
            }

            public void setAdministrativeGenderCode(String AdministrativeGenderCode) {
                this.AdministrativeGenderCode = AdministrativeGenderCode;
            }

            public String getAdministrativeGenderCode2() {
                return AdministrativeGenderCode2;
            }

            public void setAdministrativeGenderCode2(String AdministrativeGenderCode2) {
                this.AdministrativeGenderCode2 = AdministrativeGenderCode2;
            }

            public String getReferenceNumber() {
                return ReferenceNumber;
            }

            public void setReferenceNumber(String ReferenceNumber) {
                this.ReferenceNumber = ReferenceNumber;
            }

        }

    }

    /**
     * メッセージボディ部.
     * 処理結果区分が正常終了を示す場合のみ、メッセージボディ部を返却する。
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * SpecificHealthCheckupInfo.
         * 特定健診情報
         * 保険者が設定する健診情報、または、健診実施機関が電子カルテ共有サービス経由で設定する健診情報を返却する。
         * 
         * 第37回保険者による健診・保健指導等に関する検討会（令和２年３月23日）資料3-1 P25-26
         * 保険者、マイナポータル及び保険医療機関での特定健診データ等の閲覧項目（健診結果・質問票情報）に示す医療機関への表示可否が「○」の項目を収載。
         * 
         * ※別紙7-2_特定健診情報の返却内容について（薬剤情報等・特定健診情報）を参照
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<SpecificHealthCheckupInfo> SpecificHealthCheckupInfo;

        public List<SpecificHealthCheckupInfo> getSpecificHealthCheckupInfo() {
            return SpecificHealthCheckupInfo;
        }

        public void setSpecificHealthCheckupInfo(List<SpecificHealthCheckupInfo> SpecificHealthCheckupInfo) {
            this.SpecificHealthCheckupInfo = SpecificHealthCheckupInfo;
        }

        /**
         * 特定健診情報.
         * 保険者が設定する健診情報、または、健診実施機関が電子カルテ共有サービス経由で設定する健診情報を返却する。
         * 
         * 第37回保険者による健診・保健指導等に関する検討会（令和２年３月23日）資料3-1 P25-26
         * 保険者、マイナポータル及び保険医療機関での特定健診データ等の閲覧項目（健診結果・質問票情報）に示す医療機関への表示可否が「○」の項目を収載。
         * 
         * ※別紙7-2_特定健診情報の返却内容について（薬剤情報等・特定健診情報）を参照
         */
        public static class SpecificHealthCheckupInfo {

            public SpecificHealthCheckupInfo() {
            }

            /**
             * EffectiveTime (YYYYMMDD).
             * 実施年月日
             * 特定健診の実施日（西暦）
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String EffectiveTime;

            /**
             * HealthCheckupResultAndQuestionInfos.
             * 健診結果・質問票情報群
             */
            private HealthCheckupResultAndQuestionInfos HealthCheckupResultAndQuestionInfos;

            public String getEffectiveTime() {
                return EffectiveTime;
            }

            public void setEffectiveTime(String EffectiveTime) {
                this.EffectiveTime = EffectiveTime;
            }

            public HealthCheckupResultAndQuestionInfos getHealthCheckupResultAndQuestionInfos() {
                return HealthCheckupResultAndQuestionInfos;
            }

            public void setHealthCheckupResultAndQuestionInfos(HealthCheckupResultAndQuestionInfos HealthCheckupResultAndQuestionInfos) {
                this.HealthCheckupResultAndQuestionInfos = HealthCheckupResultAndQuestionInfos;
            }

        }

        /**
         * 健診結果・質問票情報群.
         */
        public static class HealthCheckupResultAndQuestionInfos {

            public HealthCheckupResultAndQuestionInfos() {
            }

            /**
             * HealthCheckupResultAndQuestionInfo.
             * 健診結果・質問票情報
             * 特定健診の健診結果・問診結果情報「健診情報のセクション（検査結果・問診結果・任意追加項目）に収載された内容を設定する。」
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<HealthCheckupResultAndQuestionInfo> HealthCheckupResultAndQuestionInfo;

            public List<HealthCheckupResultAndQuestionInfo> getHealthCheckupResultAndQuestionInfo() {
                return HealthCheckupResultAndQuestionInfo;
            }

            public void setHealthCheckupResultAndQuestionInfo(List<HealthCheckupResultAndQuestionInfo> HealthCheckupResultAndQuestionInfo) {
                this.HealthCheckupResultAndQuestionInfo = HealthCheckupResultAndQuestionInfo;
            }

        }

        /**
         * 健診結果・質問票情報.
         * 特定健診の健診結果・問診結果情報「健診情報のセクション（検査結果・問診結果・任意追加項目）に収載された内容を設定する。」
         */
        public static class HealthCheckupResultAndQuestionInfo {

            public HealthCheckupResultAndQuestionInfo() {
            }

            /**
             * ItemCode.
             * 項目コード
             * 特定健診の検査項目コード(JLAC10・17桁コード)「XML用特定健診項目情報」の「項目コード(17桁)」
             */
            private String ItemCode;

            /**
             * ItemName.
             * 項目名
             * 特定健診の項目名「XML用特定健診項目情報」の「項目名」に該当する保険者が設定してきた項目名
             */
            private String ItemName;

            /**
             * DataType.
             * データ型
             * 特定健診の検査結果データ型「XML用特定健診項目情報」の「XMLデータ型」
             */
            private String DataType;

            /**
             * DataValue.
             * データ値
             * 特定健診のデータ内容測定値の実数部、結果を示す文字列またはコード
             * ※質問票等の「結果を示すコード」については、「OID(オブジェクトＩＤ）表」の結果コードOIDに対する「コード：値 または説明」を参照
             */
            private String DataValue;

            /**
             * Unit.
             * 単位
             * 特定健診のデータ値の単位「XML用特定健診項目情報」の「表示用単位」に該当する保険者が設定してきた表示用単位
             */
            private String Unit;

            /**
             * Oid.
             * OID
             * 特定健診の結果コードOIDを指す「XML用特定健診項目情報」の「結果コードOID」
             */
            private String Oid;

            /**
             * DataValueName.
             * データ値（名称）
             * 特定健診のデータ内容について、データ型が「CD」「CO」の場合、コード値を説明に置き換えたもの
             * ※データ型が「PQ」「ST」の場合はデータ値（DataValue）と同じ値を設定する。測定値の実数部、結果を示す文字列
             * ※質問票等の「結果を示すコード」については、「OID(オブジェクトＩＤ）表」の結果コードOIDに対する「コード：値 または説明」の内容を設定する。
             */
            private String DataValueName;

            public String getItemCode() {
                return ItemCode;
            }

            public void setItemCode(String ItemCode) {
                this.ItemCode = ItemCode;
            }

            public String getItemName() {
                return ItemName;
            }

            public void setItemName(String ItemName) {
                this.ItemName = ItemName;
            }

            public String getDataType() {
                return DataType;
            }

            public void setDataType(String DataType) {
                this.DataType = DataType;
            }

            public String getDataValue() {
                return DataValue;
            }

            public void setDataValue(String DataValue) {
                this.DataValue = DataValue;
            }

            public String getUnit() {
                return Unit;
            }

            public void setUnit(String Unit) {
                this.Unit = Unit;
            }

            public String getOid() {
                return Oid;
            }

            public void setOid(String Oid) {
                this.Oid = Oid;
            }

            public String getDataValueName() {
                return DataValueName;
            }

            public void setDataValueName(String DataValueName) {
                this.DataValueName = DataValueName;
            }

        }

    }

}
