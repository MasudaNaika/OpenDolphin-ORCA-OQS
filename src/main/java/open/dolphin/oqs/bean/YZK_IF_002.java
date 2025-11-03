package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;
import open.dolphin.common.util.ToNumberSerializer;

/**
 * 薬剤情報等閲覧結果 YZK-IF-002 YZKsiquc01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class YZK_IF_002 {

    public YZK_IF_002() {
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
         * QuaInf.
         * 資格情報
         * 資格情報が取得できた場合に設定する。
         * ※医療保険と医療扶助の両方の資格情報が取得できた場合、医療保険の資格情報を設定する。
         */
        private QuaInf QuaInf;

        /**
         * ResultCode.
         * 処理結果区分（薬剤情報等）
         * 処理結果を表す区分
         * ※コード値は、別紙5-2 業務コード仕様[YZKCD003]を参照「メッセージＩＤ」が警告の場合、「1：正常終了」を設定する。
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

        public QuaInf getQuaInf() {
            return QuaInf;
        }

        public void setQuaInf(QuaInf QuaInf) {
            this.QuaInf = QuaInf;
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
             * 要求医療機関（薬局）コード
             * 保険医療機関について定められた10桁のコード
             * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））要求の情報をそのまま転記する。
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
             * 医療機関等ごとに使用できる項目（使用は任意）要求の情報をそのまま転記する。
             */
            private String ReqArbitraryFileIdentifier;

            /**
             * ReqStartDate (YYYYMM).
             * 要求開始年月
             * 取得したい薬剤情報等の開始年月要求の情報をそのまま転記する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ReqStartDate;

            /**
             * ReqEndDate (YYYYMM).
             * 要求終了年月
             * 取得したい薬剤情報等の終了年月要求の情報をそのまま転記する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ReqEndDate;

            /**
             * ReqLastDate (YYYYMMDD).
             * 要求前回取得日
             * 前回薬剤情報等を取得した年月日要求の情報をそのまま転記する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ReqLastDate;

            /**
             * ReqFileCategory.
             * 要求ファイル種別
             * 取得要求対象のファイル種別を設定する区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD001]を参照要求の情報をそのまま転記する。
             */
            private String ReqFileCategory;

            /**
             * ReqMedicalTreatmentFlag.
             * 要求診療区分
             * 診療の種類
             * 「1:外来」　「2:訪問診療等」 「3:オンライン診療等」「4:救急時」
             * ※詳細は、別紙5-2_業務コード仕様（薬剤情報等・特定健診情報）[YZKCD010]を参照要求の情報をそのまま転記する。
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

            public String getReqStartDate() {
                return ReqStartDate;
            }

            public void setReqStartDate(String ReqStartDate) {
                this.ReqStartDate = ReqStartDate;
            }

            public String getReqEndDate() {
                return ReqEndDate;
            }

            public void setReqEndDate(String ReqEndDate) {
                this.ReqEndDate = ReqEndDate;
            }

            public String getReqLastDate() {
                return ReqLastDate;
            }

            public void setReqLastDate(String ReqLastDate) {
                this.ReqLastDate = ReqLastDate;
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
        public static class QuaInf {

            public QuaInf() {
            }

            /**
             * InsNum.
             * 保険者番号
             * 最新の保険者番号
             * 医療扶助の場合、最新の公費負担者番号オンライン資格確認システムより情報を取得
             * 保険者番号が8桁に満たない場合は、先頭から"スペース"を記録し、8桁で設定する。（市町村国保の保険者番号は、退職（「67」）を除き有効桁数6桁であるため、先頭2桁は先頭スペース詰とする。）
             * ※医療扶助で、要求医療機関（薬局）コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsNum;

            /**
             * InsCdSym.
             * 被保険者証等記号
             * 最新の被保険者証等記号オンライン資格確認システムより情報を取得
             * ※被保険者証等記号の設定が無い保険者の場合、設定しない（出現しない）。
             * ※医療扶助の場合、設定しない（出現しない）。
             * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
             */
            private String InsCdSym;

            /**
             * InsCdNum.
             * 被保険者証等番号
             * 最新の被保険者証等番号
             * 医療扶助の場合、最新の受給者番号（半角数字7桁）オンライン資格確認システムより情報を取得
             * ※医療扶助で、要求医療機関（薬局）コードの医療券・調剤券情報が取得できなかった場合、設定しない。
             */
            private String InsCdNum;

            /**
             * BrancNum.
             * 枝番
             * 最新の枝番オンライン資格確認システムより情報を取得
             * ※後期高齢者と医療扶助の場合、設定しない（出現しない）こと。後期高齢者と医療扶助以外の場合、必ず設定する（出現する）こと。
             * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
             */
            private String BrancNum;

            /**
             * KanaName.
             * カナ氏名
             * 最新のカナ氏名
             * 券面の加入者の氏名カナオンライン資格確認システムより情報を取得
             */
            private String KanaName;

            /**
             * KanaName2.
             * カナ氏名（その他）
             * 最新のカナ氏名
             * 通称等の理由で券面記載氏名とは別の氏名カナオンライン資格確認システムより情報を取得
             */
            private String KanaName2;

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
             * Birth (YYYYMMDD).
             * 生年月日
             * 最新の生年月日
             * 券面の生年月日オンライン資格確認システムより情報を取得
             * 西暦で設定する。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Birth;

            /**
             * Age.
             * 年齢
             * 年齢オンライン資格確認システムより取得した生年月日から算出
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Age;

            /**
             * AdmGendCode.
             * 男女区分１
             * 最新の性別を示す区分
             * 券面表面の性別を表すコード
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD002]を参照オンライン資格確認システムより情報を取得
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String AdmGendCode;

            /**
             * AdmGendCode2.
             * 男女区分２
             * 男女の別を示す区分
             * 「平成24年9月21日事務連絡　被保険者証の性別表記について」に基づく取り扱いを設定している場合に設定
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD008]を参照オンライン資格確認システムより情報を取得
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String AdmGendCode2;

            /**
             * RefNum.
             * 照会番号
             * 医療機関等にて登録する任意の番号空白が設定されている場合は、登録なしと見なし設定しない。
             */
            private String RefNum;

            public String getInsNum() {
                return InsNum;
            }

            public void setInsNum(String InsNum) {
                this.InsNum = InsNum;
            }

            public String getInsCdSym() {
                return InsCdSym;
            }

            public void setInsCdSym(String InsCdSym) {
                this.InsCdSym = InsCdSym;
            }

            public String getInsCdNum() {
                return InsCdNum;
            }

            public void setInsCdNum(String InsCdNum) {
                this.InsCdNum = InsCdNum;
            }

            public String getBrancNum() {
                return BrancNum;
            }

            public void setBrancNum(String BrancNum) {
                this.BrancNum = BrancNum;
            }

            public String getKanaName() {
                return KanaName;
            }

            public void setKanaName(String KanaName) {
                this.KanaName = KanaName;
            }

            public String getKanaName2() {
                return KanaName2;
            }

            public void setKanaName2(String KanaName2) {
                this.KanaName2 = KanaName2;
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

            public String getBirth() {
                return Birth;
            }

            public void setBirth(String Birth) {
                this.Birth = Birth;
            }

            public String getAge() {
                return Age;
            }

            public void setAge(String Age) {
                this.Age = Age;
            }

            public String getAdmGendCode() {
                return AdmGendCode;
            }

            public void setAdmGendCode(String AdmGendCode) {
                this.AdmGendCode = AdmGendCode;
            }

            public String getAdmGendCode2() {
                return AdmGendCode2;
            }

            public void setAdmGendCode2(String AdmGendCode2) {
                this.AdmGendCode2 = AdmGendCode2;
            }

            public String getRefNum() {
                return RefNum;
            }

            public void setRefNum(String RefNum) {
                this.RefNum = RefNum;
            }

        }

    }

    /**
     * メッセージボディ部.
     * 処理結果区分が正常終了を示す場合のみ、メッセージボディ部を返却する。
     * ※出力最大件数超過の場合、閲覧期間内の最新から最大件数分のデータを返却する。（最大件数を超えた古いデータは返却しない）
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * MeTrMonthInf.
         * 診療年月別情報
         * 診療年月に対応するマスタ、記録条件仕様に従った情報を設定する。
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<MeTrMonthInf> MeTrMonthInf;

        /**
         * ShPrInf.
         * 処方情報
         * 処方・調剤情報閲覧区分が０（閲覧しない）の場合は、必ず「0」となる。
         */
        private ShPrInf ShPrInf;

        /**
         * CzDiInf.
         * 調剤情報
         * 処方・調剤情報閲覧区分が０（閲覧しない）の場合は、必ず「0」となる。
         */
        private CzDiInf CzDiInf;

        public List<MeTrMonthInf> getMeTrMonthInf() {
            return MeTrMonthInf;
        }

        public void setMeTrMonthInf(List<MeTrMonthInf> MeTrMonthInf) {
            this.MeTrMonthInf = MeTrMonthInf;
        }

        public ShPrInf getShPrInf() {
            return ShPrInf;
        }

        public void setShPrInf(ShPrInf ShPrInf) {
            this.ShPrInf = ShPrInf;
        }

        public CzDiInf getCzDiInf() {
            return CzDiInf;
        }

        public void setCzDiInf(CzDiInf CzDiInf) {
            this.CzDiInf = CzDiInf;
        }

        /**
         * 診療年月別情報.
         * 診療年月に対応するマスタ、記録条件仕様に従った情報を設定する。
         */
        public static class MeTrMonthInf {

            public MeTrMonthInf() {
            }

            /**
             * MeTrMonth (YYYYMM).
             * 診療年月
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String MeTrMonth;

            /**
             * InOut.
             * 入外等の別
             * 入院、外来等を示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD004]を参照入院、外来等をレセプト種別により設定する。
             * 医科用レセプト　：「1:入院」、「2:入院外」
             * ＤＰＣ用レセプト：「1:入院」
             * 歯科用レセプト　：「1:入院」、「2:入院外」
             * 調剤用レセプト　：「4:調剤」
             */
            private String InOut;

            /**
             * GrpNum1.
             * 調剤機関毎連番
             * 要求ファイル種別が2（薬剤情報XML）の場合は必ず１件設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 提供対象となった薬剤情報を、医療機関等を単位として001からの連番を設定する。
             * 調剤した医療機関又は薬局に設定する。
             * 例：
             *                                  調剤機関毎連番    処方機関毎連番
             * 薬局A店舗で調剤した薬剤情報            001               002
             * （処方箋は病院C）
             * 薬局B店舗で調剤した薬剤情報            003               002
             * （処方箋は病院C）
             * 別の医療機関（病院Dにて院内処方）      004               なし※閲覧要求ごとに毎回連番設定するため、同じ医療機関等でも閲覧要求ごとに同じ連番となるとは限らない。
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String GrpNum1;

            /**
             * DiOrg.
             * 調剤機関区分
             * 要求ファイル種別が2（薬剤情報XML）の場合は必ず１件設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 調剤した医療機関等が閲覧要求した医療機関等であるか他の医療機関であるかを示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD006]を参照レセプトの医療機関コードと、閲覧要求においての医療機関コードを突合させ、不一致の場合に「他の医療機関」を設定する。（歯科併設医療機関や医療機関コードが変更になった場合など、同一医療機関でも「他の医療機関」と設定される場合がある）
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String DiOrg;

            /**
             * GrpNum2.
             * 処方機関毎連番
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 提供対象となった薬剤情報を、医療機関等を単位として001からの連番を設定する。
             * 処方箋を発行した医療機関が設定されている場合、設定する。
             * 例：
             *                                  調剤機関毎連番    処方機関毎連番
             * 薬局A店舗で調剤した薬剤情報            001               002
             * （処方箋は病院C）
             * 薬局B店舗で調剤した薬剤情報            003               002
             * （処方箋は病院C）
             * 別の医療機関（病院Dにて院内処方）      004               なし「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             * ※閲覧要求ごとに毎回連番設定するため、同じ医療機関等でも閲覧要求ごとに同じ連番となるとは限らない。
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String GrpNum2;

            /**
             * PrIsOrg.
             * 処方箋発行機関区分
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 処方箋を発行した医療機関が閲覧要求した医療機関等であるか他の医療機関であるかを示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD007]を参照「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             * レセプトの医療機関コードと、閲覧要求においての医療機関コードを突合させ、不一致の場合に「他の医療機関」を設定する。（歯科併設医療機関や医療機関コードが変更になった場合など、同一医療機関でも「他の医療機関」と設定される場合がある）
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String PrIsOrg;

            /**
             * MeTrDiHCd.
             * 医療機関・薬局コード
             * 診療・院内処方した医療機関または調剤した薬局の「都道府県」、「点数表」、「医療機関コード」または「薬局コード」の3項目を連結して10桁で設定する。
             */
            private String MeTrDiHCd;

            /**
             * MeTrDiHNm.
             * 医療機関・薬局名
             * 医療機関・薬局コードが一致する医療機関等マスター情報の医療機関・薬局名を設定する。
             */
            private String MeTrDiHNm;

            /**
             * PrlsHCd.
             * 処方箋発行医療機関コード
             * 処方箋を発行した医療機関の「都道府県」、「点数表」、「医療機関コード」の3項目を連結して10桁で設定する。「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             */
            private String PrlsHCd;

            /**
             * PrlsHNm.
             * 処方箋発行医療機関名
             * 処方箋発行医療機関コードが一致する医療機関等マスター情報の医療機関名を設定する。「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             */
            private String PrlsHNm;

            /**
             * DiDateInfs.
             * 調剤日・診療日別情報群
             * 調剤日または診療日別の情報が設定される。
             */
            private DiDateInfs DiDateInfs;

            public String getMeTrMonth() {
                return MeTrMonth;
            }

            public void setMeTrMonth(String MeTrMonth) {
                this.MeTrMonth = MeTrMonth;
            }

            public String getInOut() {
                return InOut;
            }

            public void setInOut(String InOut) {
                this.InOut = InOut;
            }

            public String getGrpNum1() {
                return GrpNum1;
            }

            public void setGrpNum1(String GrpNum1) {
                this.GrpNum1 = GrpNum1;
            }

            public String getDiOrg() {
                return DiOrg;
            }

            public void setDiOrg(String DiOrg) {
                this.DiOrg = DiOrg;
            }

            public String getGrpNum2() {
                return GrpNum2;
            }

            public void setGrpNum2(String GrpNum2) {
                this.GrpNum2 = GrpNum2;
            }

            public String getPrIsOrg() {
                return PrIsOrg;
            }

            public void setPrIsOrg(String PrIsOrg) {
                this.PrIsOrg = PrIsOrg;
            }

            public String getMeTrDiHCd() {
                return MeTrDiHCd;
            }

            public void setMeTrDiHCd(String MeTrDiHCd) {
                this.MeTrDiHCd = MeTrDiHCd;
            }

            public String getMeTrDiHNm() {
                return MeTrDiHNm;
            }

            public void setMeTrDiHNm(String MeTrDiHNm) {
                this.MeTrDiHNm = MeTrDiHNm;
            }

            public String getPrlsHCd() {
                return PrlsHCd;
            }

            public void setPrlsHCd(String PrlsHCd) {
                this.PrlsHCd = PrlsHCd;
            }

            public String getPrlsHNm() {
                return PrlsHNm;
            }

            public void setPrlsHNm(String PrlsHNm) {
                this.PrlsHNm = PrlsHNm;
            }

            public DiDateInfs getDiDateInfs() {
                return DiDateInfs;
            }

            public void setDiDateInfs(DiDateInfs DiDateInfs) {
                this.DiDateInfs = DiDateInfs;
            }

        }

        /**
         * 調剤日・診療日別情報群.
         * 調剤日または診療日別の情報が設定される。
         */
        public static class DiDateInfs {

            public DiDateInfs() {
            }

            /**
             * DiDateInf.
             * 調剤日・診療日別情報
             * 調剤日または診療日別の情報が設定される。
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<DiDateInf> DiDateInf;

            public List<DiDateInf> getDiDateInf() {
                return DiDateInf;
            }

            public void setDiDateInf(List<DiDateInf> DiDateInf) {
                this.DiDateInf = DiDateInf;
            }

        }

        /**
         * 調剤日・診療日別情報.
         * 調剤日または診療日別の情報が設定される。
         */
        public static class DiDateInf {

            public DiDateInf() {
            }

            /**
             * DiDate (YYYYMMDD).
             * 調剤日・診療日
             * 調剤日または診療日が設定される。医科用レセプト、ＤＰＣ用レセプト(出来高、総括対象医科入院)、歯科用レセプトの場合、レセプト共通レコード(RE)の「診療年月」+医薬品レコード(IY)の「算定日情報・1日の情報～31日の情報」相当する日
             * 
             * 調剤用レセプトの場合、調剤情報レコード(CZ)の「調剤月日」
             * 
             * ＤＰＣ用レセプト（コーディング）の場合、コーディングデータレコード(CD)の「実施年月日」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String DiDate;

            /**
             * PrDate (YYYYMMDD).
             * 処方箋発行日
             * 処方箋の発行年月日「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String PrDate;

            /**
             * DrugInfs.
             * 薬剤情報群
             * 要求ファイル種別が2（薬剤情報XML）の場合は、必ず設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private DrugInfs DrugInfs;

            /**
             * MeTrInfs.
             * 診療情報群
             * 要求ファイル種別が2（薬剤情報XML）の場合は、必ず「0」となる。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は、必ず「0」となる。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private MeTrInfs MeTrInfs;

            public String getDiDate() {
                return DiDate;
            }

            public void setDiDate(String DiDate) {
                this.DiDate = DiDate;
            }

            public String getPrDate() {
                return PrDate;
            }

            public void setPrDate(String PrDate) {
                this.PrDate = PrDate;
            }

            public DrugInfs getDrugInfs() {
                return DrugInfs;
            }

            public void setDrugInfs(DrugInfs DrugInfs) {
                this.DrugInfs = DrugInfs;
            }

            public MeTrInfs getMeTrInfs() {
                return MeTrInfs;
            }

            public void setMeTrInfs(MeTrInfs MeTrInfs) {
                this.MeTrInfs = MeTrInfs;
            }

        }

        /**
         * 薬剤情報群.
         * 要求ファイル種別が2（薬剤情報XML）の場合は、必ず設定される。
         * 要求ファイル種別が4（薬剤・診療情報XML）の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。
         * 
         * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず設定される。
         * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
         */
        public static class DrugInfs {

            public DrugInfs() {
            }

            /**
             * DrugInf.
             * 薬剤情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<DrugInf> DrugInf;

            public List<DrugInf> getDrugInf() {
                return DrugInf;
            }

            public void setDrugInf(List<DrugInf> DrugInf) {
                this.DrugInf = DrugInf;
            }

        }

        /**
         * 薬剤情報.
         */
        public static class DrugInf {

            public DrugInf() {
            }

            /**
             * MeTrIdCl.
             * 診療識別等区分
             * 診療識別等を示す区分。
             * ※コード値及び提供対象のコード範囲は、別紙5-2 業務コード仕様[YZKCD005]を参照歯科（入院外）の場合、診療識別と医薬品区分に応じて設定する。
             * 調剤の場合、剤形コードに応じて設定する。
             */
            private String MeTrIdCl;

            /**
             * UsageC.
             * 用法コード
             * 「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             * ※記録条件仕様（調剤）　別表12　用法コード
             */
            private String UsageC;

            /**
             * UsageN.
             * 用法名称
             * 用法コードに対応する内容を設定する。「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             * ※記録条件仕様（調剤）　別表12　用法コード。
             */
            private String UsageN;

            /**
             * SpInst.
             * 特別指示
             * 「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             */
            private String SpInst;

            /**
             * DrugC.
             * 医薬品コード
             * 医薬品レコード（IY）の「医薬品コード」または、コーディングデータレコード（CD）の「レセプト電算処理システム用コード」。
             */
            private String DrugC;

            /**
             * DrugN.
             * 薬剤名
             * 医薬品マスターの医薬品名・規格名の漢字名称（省略名称）を設定する。
             */
            private String DrugN;

            /**
             * IngreN.
             * 成分名
             * 医薬品マスターの薬価基準収載医薬品コードに対する成分名を設定する。
             */
            private String IngreN;

            /**
             * Unit.
             * 単位
             * 医薬品マスターの単位の漢字名称を設定する。
             */
            private String Unit;

            /**
             * Qua1.
             * 使用量
             * 医薬品レコード（IY）の「使用量」。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Qua1;

            /**
             * OnDose.
             * １回用量
             * 「入外等の別が4:調剤」の時（データ抽出元が調剤レセプトの場合）のみ出力される。
             * 医薬品レコード（IY）の「１回用量」。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String OnDose;

            /**
             * Times.
             * 回数
             * コーディングデータレコード（CD）の「回数」、
             * 調剤情報レコード（CZ）の「調剤数量」、
             * 医薬品レコード（IY）の「算定日情報・1日の情報～31日の情報」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Times;

            public String getMeTrIdCl() {
                return MeTrIdCl;
            }

            public void setMeTrIdCl(String MeTrIdCl) {
                this.MeTrIdCl = MeTrIdCl;
            }

            public String getUsageC() {
                return UsageC;
            }

            public void setUsageC(String UsageC) {
                this.UsageC = UsageC;
            }

            public String getUsageN() {
                return UsageN;
            }

            public void setUsageN(String UsageN) {
                this.UsageN = UsageN;
            }

            public String getSpInst() {
                return SpInst;
            }

            public void setSpInst(String SpInst) {
                this.SpInst = SpInst;
            }

            public String getDrugC() {
                return DrugC;
            }

            public void setDrugC(String DrugC) {
                this.DrugC = DrugC;
            }

            public String getDrugN() {
                return DrugN;
            }

            public void setDrugN(String DrugN) {
                this.DrugN = DrugN;
            }

            public String getIngreN() {
                return IngreN;
            }

            public void setIngreN(String IngreN) {
                this.IngreN = IngreN;
            }

            public String getUnit() {
                return Unit;
            }

            public void setUnit(String Unit) {
                this.Unit = Unit;
            }

            public String getQua1() {
                return Qua1;
            }

            public void setQua1(String Qua1) {
                this.Qua1 = Qua1;
            }

            public String getOnDose() {
                return OnDose;
            }

            public void setOnDose(String OnDose) {
                this.OnDose = OnDose;
            }

            public String getTimes() {
                return Times;
            }

            public void setTimes(String Times) {
                this.Times = Times;
            }

        }

        /**
         * 診療情報群.
         * 要求ファイル種別が2（薬剤情報XML）の場合は、必ず「0」となる。
         * 要求ファイル種別が4（薬剤・診療情報XML）の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。
         * 
         * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は、必ず「0」となる。
         * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は、薬剤情報群と診療情報群のいずれかまたは両方が設定される。※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
         */
        public static class MeTrInfs {

            public MeTrInfs() {
            }

            /**
             * MeTrInf.
             * 診療情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<MeTrInf> MeTrInf;

            public List<MeTrInf> getMeTrInf() {
                return MeTrInf;
            }

            public void setMeTrInf(List<MeTrInf> MeTrInf) {
                this.MeTrInf = MeTrInf;
            }

        }

        /**
         * 診療情報.
         */
        public static class MeTrInf {

            public MeTrInf() {
            }

            /**
             * MeTrIdCl.
             * 診療識別等区分
             * 診療識別等を示す区分。
             * ※コード値及び提供対象のコード範囲は、別紙5-2 業務コード仕様[YZKCD005]を参照歯科（入院外）の場合、診療識別と医薬品区分に応じて設定する。
             * 調剤の場合、剤形コードに応じて設定する。
             */
            private String MeTrIdCl;

            /**
             * SinInfCd.
             * 診療行為コード
             * 医科診療行為情報の場合：診療行為レコード（SI）の「診療行為コード」。
             * 歯科診療行為情報の場合：歯科診療行為レコード（SS）の「診療行為コード」。
             */
            private String SinInfCd;

            /**
             * SinInfN.
             * 診療行為名
             * ・医科診療行為の場合：医科診療行為マスターの診療行為名称（省略名称）を設定する。
             * ・歯科診療行為の場合：歯科診療行為マスターの診療行為名称（省略名称）を設定する。
             */
            private String SinInfN;

            /**
             * Unit.
             * 単位
             * 診療行為マスターの単位の「漢字名称」を設定する。
             */
            private String Unit;

            /**
             * Qua1.
             * 使用量
             * 医科診療行為情報の場合：診療行為レコード（SI）の「数量データ」。
             * 歯科診療行為情報の場合：歯科診療行為レコード（SS）の「診療行為数量データ１」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Qua1;

            /**
             * Qua2.
             * 数量2
             * 歯科診療行為レコード（SS）の「診療行為数量データ２」
             * ※6歳未満の患者の自己血輸血等を行った際の体重データを記録するための専用項目であり、単位は「ｇ」となる。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Qua2;

            /**
             * Times.
             * 回数
             * 診療行為レコード(SI)の「算定日情報・1日の情報～31日の情報」、
             * 歯科診療行為レコード(SS)の「算定日情報・1日の情報～31日の情報」、
             * コーディングデータレコード（CD）の「回数」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String Times;

            /**
             * DenMeTrAddInf.
             * 歯科診療行為加算情報
             * 歯科診療行為の加算情報を設定する。
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<DenMeTrAddInf> DenMeTrAddInf;

            public String getMeTrIdCl() {
                return MeTrIdCl;
            }

            public void setMeTrIdCl(String MeTrIdCl) {
                this.MeTrIdCl = MeTrIdCl;
            }

            public String getSinInfCd() {
                return SinInfCd;
            }

            public void setSinInfCd(String SinInfCd) {
                this.SinInfCd = SinInfCd;
            }

            public String getSinInfN() {
                return SinInfN;
            }

            public void setSinInfN(String SinInfN) {
                this.SinInfN = SinInfN;
            }

            public String getUnit() {
                return Unit;
            }

            public void setUnit(String Unit) {
                this.Unit = Unit;
            }

            public String getQua1() {
                return Qua1;
            }

            public void setQua1(String Qua1) {
                this.Qua1 = Qua1;
            }

            public String getQua2() {
                return Qua2;
            }

            public void setQua2(String Qua2) {
                this.Qua2 = Qua2;
            }

            public String getTimes() {
                return Times;
            }

            public void setTimes(String Times) {
                this.Times = Times;
            }

            public List<DenMeTrAddInf> getDenMeTrAddInf() {
                return DenMeTrAddInf;
            }

            public void setDenMeTrAddInf(List<DenMeTrAddInf> DenMeTrAddInf) {
                this.DenMeTrAddInf = DenMeTrAddInf;
            }

        }

        /**
         * 歯科診療行為加算情報.
         * 歯科診療行為の加算情報を設定する。
         */
        public static class DenMeTrAddInf {

            public DenMeTrAddInf() {
            }

            /**
             * DenMeTrAddCd.
             * 診療行為加算コード
             * 歯科診療行為レコード（SS）の「加算コード１」～「加算コード３５」のいずれか。
             */
            private String DenMeTrAddCd;

            /**
             * DenMeTrAddNm.
             * 診療行為加算名称
             * 診療行為加算コードが一致する歯科診療行為マスター情報の診療行為名称の「省略名称」を設定する。
             */
            private String DenMeTrAddNm;

            /**
             * DenMeTrAddQua.
             * 診療行為加算数量
             * 歯科診療行為レコード（SS）の「加算数量データ１」～「加算数量データ３５」のいずれか。
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String DenMeTrAddQua;

            /**
             * DenMeTrAddUnit.
             * 診療行為加算単位
             * 診療行為マスターの単位の「漢字名称」を設定する。
             */
            private String DenMeTrAddUnit;

            public String getDenMeTrAddCd() {
                return DenMeTrAddCd;
            }

            public void setDenMeTrAddCd(String DenMeTrAddCd) {
                this.DenMeTrAddCd = DenMeTrAddCd;
            }

            public String getDenMeTrAddNm() {
                return DenMeTrAddNm;
            }

            public void setDenMeTrAddNm(String DenMeTrAddNm) {
                this.DenMeTrAddNm = DenMeTrAddNm;
            }

            public String getDenMeTrAddQua() {
                return DenMeTrAddQua;
            }

            public void setDenMeTrAddQua(String DenMeTrAddQua) {
                this.DenMeTrAddQua = DenMeTrAddQua;
            }

            public String getDenMeTrAddUnit() {
                return DenMeTrAddUnit;
            }

            public void setDenMeTrAddUnit(String DenMeTrAddUnit) {
                this.DenMeTrAddUnit = DenMeTrAddUnit;
            }

        }

        /**
         * 処方情報.
         * 処方・調剤情報閲覧区分が０（閲覧しない）の場合は、必ず「0」となる。
         */
        public static class ShPrInf {

            public ShPrInf() {
            }

            /**
             * ShPrMonthInf.
             * 処方箋発行年月別情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<ShPrMonthInf> ShPrMonthInf;

            public List<ShPrMonthInf> getShPrMonthInf() {
                return ShPrMonthInf;
            }

            public void setShPrMonthInf(List<ShPrMonthInf> ShPrMonthInf) {
                this.ShPrMonthInf = ShPrMonthInf;
            }

        }

        /**
         * 処方箋発行年月別情報.
         */
        public static class ShPrMonthInf {

            public ShPrMonthInf() {
            }

            /**
             * ShPrMonth (YYYYMM).
             * 処方箋発行年月
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）処方箋交付年月日レコードの「処方箋交付年月日」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）処方等年月日レコードの「処方等年月日」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShPrMonth;

            /**
             * ShPrCl.
             * 処方区分
             * 【処方情報の場合】
             * 「院外」を固定で設定する。
             * 
             * 【院内処方等情報の場合】
             * 院内処方区分に応じて設定する。
             * 院内処方区分：1～4 のとき、「院内」
             * 院内処方区分：5 のとき、「入院」電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）別表11　院内処方区分参照
             */
            private String ShPrCl;

            /**
             * ShGrpNum.
             * 処方機関毎連番
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 提供対象となった薬剤情報を、医療機関等を単位として001からの連番を設定する。※閲覧要求ごとに毎回連番設定するため、同じ医療機関等でも閲覧要求ごとに同じ連番となるとは限らない。
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String ShGrpNum;

            /**
             * ShPrIsOrg.
             * 処方箋発行機関区分
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 処方箋を発行した医療機関が閲覧要求した医療機関等であるか他の医療機関であるかを示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD007]を参照処方・調剤データベースの医療機関（薬局）コードと、閲覧要求においての医療機関（薬局コードを突合させ、不一致の場合に「他の医療機関」を設定する。（歯科併設医療機関や医療機関コードが変更になった場合など、同一医療機関でも「他の医療機関」と設定される場合がある）
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String ShPrIsOrg;

            /**
             * ShMeTrDiHCd.
             * 医療機関コード
             * 処方した医療機関の「都道府県」、「点数表」、「医療機関コード」の3項目を連結して10桁で設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）医療機関レコードの「医療機関都道府県コード」「医療機関コード種別」「医療機関コード」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）医療機関レコードの「医療機関都道府県コード」「医療機関コード種別」「医療機関コード」
             */
            private String ShMeTrDiHCd;

            /**
             * ShMeTrDiHNm.
             * 医療機関名
             * 処方・調剤データベースより医療機関コードが一致する医療機関名を設定する。※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             * 
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）医療機関レコードの「医療機関名称」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）医療機関レコードの「医療機関名称」
             */
            private String ShMeTrDiHNm;

            /**
             * ShPrDateInfs.
             * 処方箋発行日別情報群
             */
            private ShPrDateInfs ShPrDateInfs;

            public String getShPrMonth() {
                return ShPrMonth;
            }

            public void setShPrMonth(String ShPrMonth) {
                this.ShPrMonth = ShPrMonth;
            }

            public String getShPrCl() {
                return ShPrCl;
            }

            public void setShPrCl(String ShPrCl) {
                this.ShPrCl = ShPrCl;
            }

            public String getShGrpNum() {
                return ShGrpNum;
            }

            public void setShGrpNum(String ShGrpNum) {
                this.ShGrpNum = ShGrpNum;
            }

            public String getShPrIsOrg() {
                return ShPrIsOrg;
            }

            public void setShPrIsOrg(String ShPrIsOrg) {
                this.ShPrIsOrg = ShPrIsOrg;
            }

            public String getShMeTrDiHCd() {
                return ShMeTrDiHCd;
            }

            public void setShMeTrDiHCd(String ShMeTrDiHCd) {
                this.ShMeTrDiHCd = ShMeTrDiHCd;
            }

            public String getShMeTrDiHNm() {
                return ShMeTrDiHNm;
            }

            public void setShMeTrDiHNm(String ShMeTrDiHNm) {
                this.ShMeTrDiHNm = ShMeTrDiHNm;
            }

            public ShPrDateInfs getShPrDateInfs() {
                return ShPrDateInfs;
            }

            public void setShPrDateInfs(ShPrDateInfs ShPrDateInfs) {
                this.ShPrDateInfs = ShPrDateInfs;
            }

        }

        /**
         * 処方箋発行日別情報群.
         */
        public static class ShPrDateInfs {

            public ShPrDateInfs() {
            }

            /**
             * ShPrDateInf.
             * 処方箋発行日別情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<ShPrDateInf> ShPrDateInf;

            public List<ShPrDateInf> getShPrDateInf() {
                return ShPrDateInf;
            }

            public void setShPrDateInf(List<ShPrDateInf> ShPrDateInf) {
                this.ShPrDateInf = ShPrDateInf;
            }

        }

        /**
         * 処方箋発行日別情報.
         */
        public static class ShPrDateInf {

            public ShPrDateInf() {
            }

            /**
             * ShPrDate (YYYYMMDD).
             * 処方箋発行日
             * 【処方情報の場合】
             * 処方箋交付年月日を設定する。
             * 
             * 【院内処方等情報の場合】
             * 処方等年月日を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）処方箋交付年月日レコードの「処方箋交付年月日」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）処方等年月日レコードの「処方等年月日」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShPrDate;

            /**
             * ShDrugInfs.
             * 薬剤情報群
             */
            private ShDrugInfs ShDrugInfs;

            public String getShPrDate() {
                return ShPrDate;
            }

            public void setShPrDate(String ShPrDate) {
                this.ShPrDate = ShPrDate;
            }

            public ShDrugInfs getShDrugInfs() {
                return ShDrugInfs;
            }

            public void setShDrugInfs(ShDrugInfs ShDrugInfs) {
                this.ShDrugInfs = ShDrugInfs;
            }

        }

        /**
         * 薬剤情報群.
         */
        public static class ShDrugInfs {

            public ShDrugInfs() {
            }

            /**
             * ShDrugInf.
             * 薬剤情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<ShDrugInf> ShDrugInf;

            public List<ShDrugInf> getShDrugInf() {
                return ShDrugInf;
            }

            public void setShDrugInf(List<ShDrugInf> ShDrugInf) {
                this.ShDrugInf = ShDrugInf;
            }

        }

        /**
         * 薬剤情報.
         */
        public static class ShDrugInf {

            public ShDrugInf() {
            }

            /**
             * ShUsageCl.
             * 使用区分
             * 剤形区分（処方）を元に設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）別表13　剤形区分（処方）参照
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）別表7　剤形区分（処方）参照
             */
            private String ShUsageCl;

            /**
             * ShUsageCdCt.
             * 用法コード種別
             * 【処方情報の場合】
             * 用法コード種別を設定する。
             * 
             * 【院内処方等情報で登録時に用法レコードを記録した場合】
             * 用法コード種別を設定する。
             * 
             * 【院内処方等情報で登録時に注射レコードを記録した場合】
             * "3"(電子処方箋用法マスタ)を固定で設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）用法レコードの「用法コード種別」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）用法レコードの「用法コード種別」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShUsageCdCt;

            /**
             * ShUsageC.
             * 用法コード
             * 【処方情報の場合】
             * 用法コード種別に対応する内容を設定する。
             * 
             * 【院内処方等情報で登録時に用法レコードを記録した場合】
             * 用法コード種別に対応する内容を設定する。
             * 
             * 【院内処方等情報で登録時に注射レコードを記録した場合】
             * ダミーコード(0X0XXXXXXXXX0000)を固定で設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）用法レコードの「用法コード」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）用法レコードの「用法コード」
             */
            private String ShUsageC;

            /**
             * ShUsageN.
             * 用法名称
             * 【処方情報の場合】
             * 用法コードに対応する内容を設定する。
             * 
             * 【院内処方等情報で登録時に用法レコードを記録した場合】
             * 用法名称と登録時点に応じて設定される固定文言を設定する。
             * ※<用法名称>+<固定文言>の形式
             * ※ただし、<用法名称>+<固定文言>が150文字を超える場合は150文字となるよう用法名称の末尾を削除し設定する。
             * 
             * 【院内処方等情報で登録時に注射レコードを記録した場合】
             * 投与手技（方法）と登録時点に応じて設定される固定文言を設定する。
             * ※<投与手技（方法）>+<固定文言>の形式
             * ※ただし、<投与手技（方法）>+<固定文言>が150文字を超える場合は150文字となるよう<投与手技（方法）>の末尾を削除し設定する。
             * 固定文言は以下の通りに設定される
             * 登録時点が
             * 1の場合、"／処方時点"
             * 2の場合、"／調剤時点"
             * 3の場合、"／投薬時点"
             * 4～99の場合、何も設定しない電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）用法レコードの「用法名称」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）用法レコードの「用法名称」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）注射レコードの「投与手技（方法）」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）別表12　登録時点参照
             * 
             * ※投与手技（方法）の記録が省略された場合は、固定文言のみを出力する。
             */
            private String ShUsageN;

            /**
             * ShSpInst.
             * 特別指示
             * 【処方情報の場合】
             * 用法補足情報を設定する。
             * 
             * 【院内処方等情報で登録時に用法レコードを記録した場合】
             * 用法補足情報を設定する。
             * 
             * 【院内処方等情報で登録時に注射レコードを記録した場合】
             * 投与手技コメントを設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）用法補足レコードの「用法補足情報」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）用法補足レコードの「用法補足情報」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）注射コメントレコードの「投与手技コメント」
             */
            private String ShSpInst;

            /**
             * ShDrugC.
             * 医薬品コード
             */
            private String ShDrugC;

            /**
             * ShDrugN.
             * 薬剤名
             * 医薬品または医療材料の名称を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）薬品レコードの「薬品名称」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）薬品レコードの「薬品名称」
             */
            private String ShDrugN;

            /**
             * ShIngreN.
             * 成分名
             * 薬価基準収載医薬品コードに対する成分名を設定する。処方・調剤・院内処方等情報登録時点において薬価基準収載医薬品コードに紐づく「成分名」が
             * オンライン資格確認等システムで管理している後発医薬品マスタに存在しない場合、当該項目が表示されない可能性がある。
             */
            private String ShIngreN;

            /**
             * ShUnit.
             * 単位
             * 単位名を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）薬品レコードの「単位名」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）薬品レコードの「単位名」
             */
            private String ShUnit;

            /**
             * ShQua1.
             * 使用量
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）薬品レコードの「分量」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）薬品レコードの「分量」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShQua1;

            /**
             * ShOnDose.
             * １回用量
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）1回服用量レコードの「1回服用量」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）1回服用量レコードの「1回服用量」
             */
            private String ShOnDose;

            /**
             * ShTimes.
             * 回数
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（処方編）剤形レコードの「調剤数量」
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）剤形レコードの「調剤数量」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShTimes;

            /**
             * ShCollectCl.
             * 回収区分
             * 【処方情報の場合】
             * 「0:未回収」　「1:回収済」
             * 
             * 【院内処方等情報の場合】
             * 「0:未回収」※詳細は、別紙5-2_業務コード仕様（薬剤情報等・特定健診情報）[YZKCD011]を参照
             */
            private String ShCollectCl;

            /**
             * ShPrClIn.
             * 院内処方区分
             * 「1:外来院内処方（院内で投薬投与）」　「2	:退院時院内処方（院内で投薬投与）」　「3:外来院内処方（患者が持ち帰る場合）」　「4:退院時院内処方（患者が持ち帰る場合）」　「5:入院時処方」電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）院内処方区分レコードの「院内処方区分」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShPrClIn;

            /**
             * ShRegistrationPt.
             * 登録時点
             * 1 処方:医師が医薬品の用法 ・用量等を指示・登録（注射オーダを含む）した日（※） ※ 退院時院内処方に関しては退院日の記録を含む。 
             * 2 調剤:薬剤師が医師の処方指示に基づいて医薬品（注射薬 を含む）を調剤（医師自らを含む）した日
             * 3 投薬:患者が処方された薬剤を服用した日、患者に投薬した日 、注射を実施した日電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）登録時点レコードの「登録時点」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String ShRegistrationPt;

            /**
             * ShUsageName.
             * 用法名称
             * 用法コードに対応する内容を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）用法レコードの「用法名称」
             */
            private String ShUsageName;

            /**
             * ShInjectPw.
             * 投与経路
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与経路」
             */
            private String ShInjectPw;

            /**
             * ShInjectSite.
             * 投与部位
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与部位」
             */
            private String ShInjectSite;

            /**
             * ShInjectDevice.
             * 投与装置
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与装置」
             */
            private String ShInjectDevice;

            /**
             * ShInjectProcedure.
             * 投与手技（方法）
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与手技（方法）」
             */
            private String ShInjectProcedure;

            /**
             * ShInjectLine.
             * ライン
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「ライン」
             */
            private String ShInjectLine;

            /**
             * ShInjectRate.
             * 投与速度
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与速度」
             */
            private String ShInjectRate;

            /**
             * ShInjectRateUnit.
             * 投与速度単位
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「投与速度単位」
             */
            private String ShInjectRateUnit;

            /**
             * ShInjectTT.
             * 連続投与時間
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射レコードの「連続投与時間」
             */
            private String ShInjectTT;

            /**
             * ShInjectPwComment.
             * 投与経路コメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「投与経路コメント」
             */
            private String ShInjectPwComment;

            /**
             * ShInjectSiteComment.
             * 投与部位コメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「投与部位コメント」
             */
            private String ShInjectSiteComment;

            /**
             * ShInjectProcedureComment.
             * 投与手技コメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「投与手技コメント」
             */
            private String ShInjectProcedureComment;

            /**
             * ShInjectLineComment.
             * ラインコメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「ラインコメント」
             */
            private String ShInjectLineComment;

            /**
             * ShInjectRateComment.
             * 投与速度コメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「投与速度コメント」
             */
            private String ShInjectRateComment;

            /**
             * ShInjectionUsageComment.
             * 注射用法コメント
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様(院内処方編）注射コメントレコードの「注射用法コメント」
             */
            private String ShInjectionUsageComment;

            public String getShUsageCl() {
                return ShUsageCl;
            }

            public void setShUsageCl(String ShUsageCl) {
                this.ShUsageCl = ShUsageCl;
            }

            public String getShUsageCdCt() {
                return ShUsageCdCt;
            }

            public void setShUsageCdCt(String ShUsageCdCt) {
                this.ShUsageCdCt = ShUsageCdCt;
            }

            public String getShUsageC() {
                return ShUsageC;
            }

            public void setShUsageC(String ShUsageC) {
                this.ShUsageC = ShUsageC;
            }

            public String getShUsageN() {
                return ShUsageN;
            }

            public void setShUsageN(String ShUsageN) {
                this.ShUsageN = ShUsageN;
            }

            public String getShSpInst() {
                return ShSpInst;
            }

            public void setShSpInst(String ShSpInst) {
                this.ShSpInst = ShSpInst;
            }

            public String getShDrugC() {
                return ShDrugC;
            }

            public void setShDrugC(String ShDrugC) {
                this.ShDrugC = ShDrugC;
            }

            public String getShDrugN() {
                return ShDrugN;
            }

            public void setShDrugN(String ShDrugN) {
                this.ShDrugN = ShDrugN;
            }

            public String getShIngreN() {
                return ShIngreN;
            }

            public void setShIngreN(String ShIngreN) {
                this.ShIngreN = ShIngreN;
            }

            public String getShUnit() {
                return ShUnit;
            }

            public void setShUnit(String ShUnit) {
                this.ShUnit = ShUnit;
            }

            public String getShQua1() {
                return ShQua1;
            }

            public void setShQua1(String ShQua1) {
                this.ShQua1 = ShQua1;
            }

            public String getShOnDose() {
                return ShOnDose;
            }

            public void setShOnDose(String ShOnDose) {
                this.ShOnDose = ShOnDose;
            }

            public String getShTimes() {
                return ShTimes;
            }

            public void setShTimes(String ShTimes) {
                this.ShTimes = ShTimes;
            }

            public String getShCollectCl() {
                return ShCollectCl;
            }

            public void setShCollectCl(String ShCollectCl) {
                this.ShCollectCl = ShCollectCl;
            }

            public String getShPrClIn() {
                return ShPrClIn;
            }

            public void setShPrClIn(String ShPrClIn) {
                this.ShPrClIn = ShPrClIn;
            }

            public String getShRegistrationPt() {
                return ShRegistrationPt;
            }

            public void setShRegistrationPt(String ShRegistrationPt) {
                this.ShRegistrationPt = ShRegistrationPt;
            }

            public String getShUsageName() {
                return ShUsageName;
            }

            public void setShUsageName(String ShUsageName) {
                this.ShUsageName = ShUsageName;
            }

            public String getShInjectPw() {
                return ShInjectPw;
            }

            public void setShInjectPw(String ShInjectPw) {
                this.ShInjectPw = ShInjectPw;
            }

            public String getShInjectSite() {
                return ShInjectSite;
            }

            public void setShInjectSite(String ShInjectSite) {
                this.ShInjectSite = ShInjectSite;
            }

            public String getShInjectDevice() {
                return ShInjectDevice;
            }

            public void setShInjectDevice(String ShInjectDevice) {
                this.ShInjectDevice = ShInjectDevice;
            }

            public String getShInjectProcedure() {
                return ShInjectProcedure;
            }

            public void setShInjectProcedure(String ShInjectProcedure) {
                this.ShInjectProcedure = ShInjectProcedure;
            }

            public String getShInjectLine() {
                return ShInjectLine;
            }

            public void setShInjectLine(String ShInjectLine) {
                this.ShInjectLine = ShInjectLine;
            }

            public String getShInjectRate() {
                return ShInjectRate;
            }

            public void setShInjectRate(String ShInjectRate) {
                this.ShInjectRate = ShInjectRate;
            }

            public String getShInjectRateUnit() {
                return ShInjectRateUnit;
            }

            public void setShInjectRateUnit(String ShInjectRateUnit) {
                this.ShInjectRateUnit = ShInjectRateUnit;
            }

            public String getShInjectTT() {
                return ShInjectTT;
            }

            public void setShInjectTT(String ShInjectTT) {
                this.ShInjectTT = ShInjectTT;
            }

            public String getShInjectPwComment() {
                return ShInjectPwComment;
            }

            public void setShInjectPwComment(String ShInjectPwComment) {
                this.ShInjectPwComment = ShInjectPwComment;
            }

            public String getShInjectSiteComment() {
                return ShInjectSiteComment;
            }

            public void setShInjectSiteComment(String ShInjectSiteComment) {
                this.ShInjectSiteComment = ShInjectSiteComment;
            }

            public String getShInjectProcedureComment() {
                return ShInjectProcedureComment;
            }

            public void setShInjectProcedureComment(String ShInjectProcedureComment) {
                this.ShInjectProcedureComment = ShInjectProcedureComment;
            }

            public String getShInjectLineComment() {
                return ShInjectLineComment;
            }

            public void setShInjectLineComment(String ShInjectLineComment) {
                this.ShInjectLineComment = ShInjectLineComment;
            }

            public String getShInjectRateComment() {
                return ShInjectRateComment;
            }

            public void setShInjectRateComment(String ShInjectRateComment) {
                this.ShInjectRateComment = ShInjectRateComment;
            }

            public String getShInjectionUsageComment() {
                return ShInjectionUsageComment;
            }

            public void setShInjectionUsageComment(String ShInjectionUsageComment) {
                this.ShInjectionUsageComment = ShInjectionUsageComment;
            }

        }

        /**
         * 調剤情報.
         * 処方・調剤情報閲覧区分が０（閲覧しない）の場合は、必ず「0」となる。
         */
        public static class CzDiInf {

            public CzDiInf() {
            }

            /**
             * CzDiMonthInf.
             * 調剤年月別情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<CzDiMonthInf> CzDiMonthInf;

            public List<CzDiMonthInf> getCzDiMonthInf() {
                return CzDiMonthInf;
            }

            public void setCzDiMonthInf(List<CzDiMonthInf> CzDiMonthInf) {
                this.CzDiMonthInf = CzDiMonthInf;
            }

        }

        /**
         * 調剤年月別情報.
         */
        public static class CzDiMonthInf {

            public CzDiMonthInf() {
            }

            /**
             * CzDiMonth (YYYYMM).
             * 調剤年月
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String CzDiMonth;

            /**
             * CzPrCl.
             * 処方区分
             * 「院外」を固定で設定する。
             */
            private String CzPrCl;

            /**
             * CzGrpNum1.
             * 調剤機関毎連番
             * 要求ファイル種別が2（薬剤情報XML）の場合は必ず１件設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 提供対象となった薬剤情報を、医療機関等を単位として001からの連番を設定する。
             * 調剤した医療機関又は薬局に設定する。
             * 例：
             *                                  調剤機関毎連番    処方機関毎連番
             * 薬局A店舗で調剤した薬剤情報            001               002
             * （処方箋は病院C）
             * 薬局B店舗で調剤した薬剤情報            003               002
             * （処方箋は病院C）
             * 別の医療機関（病院Dにて院内処方）      004               なし※閲覧要求ごとに毎回連番設定するため、同じ医療機関等でも閲覧要求ごとに同じ連番となるとは限らない。
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String CzGrpNum1;

            /**
             * CzDiOrg.
             * 調剤機関区分
             * 要求ファイル種別が2（薬剤情報XML）の場合は必ず１件設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 調剤した医療機関等が閲覧要求した医療機関等であるか他の医療機関であるかを示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD006]を参照処方・調剤データベースの医療機関（薬局）コードと、閲覧要求においての医療機関（薬局コードを突合させ、不一致の場合に「他の医療機関」を設定する。（歯科併設医療機関や医療機関コードが変更になった場合など、同一医療機関でも「他の医療機関」と設定される場合がある）
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String CzDiOrg;

            /**
             * CzGrpNum2.
             * 処方機関毎連番
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 提供対象となった薬剤情報を、医療機関等を単位として001からの連番を設定する。
             * 処方箋を発行した医療機関が設定されている場合、設定する。
             * 例：
             *                                  調剤機関毎連番    処方機関毎連番
             * 薬局A店舗で調剤した薬剤情報            001               002
             * （処方箋は病院C）
             * 薬局B店舗で調剤した薬剤情報            003               002
             * （処方箋は病院C）
             * 別の医療機関（病院Dにて院内処方）      004               なし※閲覧要求ごとに毎回連番設定するため、同じ医療機関等でも閲覧要求ごとに同じ連番となるとは限らない。
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String CzGrpNum2;

            /**
             * CzPrIsOrg (^).
             * 処方箋発行機関区分
             * 要求ファイル種別が2（薬剤情報XML）の場合のみ設定される。
             * 要求ファイル種別が4（薬剤・診療情報XML）の場合は必ず0件となる。
             * 
             * 診療区分が「4:救急時」の場合、要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）の場合は必ず1件設定される。
             * 要求ファイル種別が2（XML）かつ情報要求パターンが4（薬剤情報）以外の場合は必ず0件となる。
             * 
             * 処方箋を発行した医療機関が閲覧要求した医療機関等であるか他の医療機関であるかを示す区分
             * ※コード値は、別紙5-2 業務コード仕様[YZKCD007]を参照処方・調剤データベースの医療機関（薬局）コードと、閲覧要求においての医療機関（薬局コードを突合させ、不一致の場合に「他の医療機関」を設定する。（歯科併設医療機関や医療機関コードが変更になった場合など、同一医療機関でも「他の医療機関」と設定される場合がある）
             * 
             * ※情報要求パターンは「別紙3-1_XMLレイアウト（オンライン資格確認、電子処方箋管理サービス）」のOQS-IF-047で設定される。
             */
            private String CzPrIsOrg;

            /**
             * CzMeTrDiHCd.
             * 薬局コード
             * 調剤した薬局の「都道府県」、「点数表」、「薬局コード」の3項目を連結して10桁で設定する。
             */
            private String CzMeTrDiHCd;

            /**
             * CzMeTrDiHNm.
             * 薬局名
             * 処方・調剤データベースより薬局コードが一致する医療機関・薬局名を設定する。
             */
            private String CzMeTrDiHNm;

            /**
             * CzPrlsHCd.
             * 処方箋発行医療機関コード
             * 処方箋を発行した医療機関の「都道府県」、「点数表」、「医療機関コード」の3項目を連結して10桁で設定する。
             */
            private String CzPrlsHCd;

            /**
             * CzPrlsHNm.
             * 処方箋発行医療機関名
             * 処方・調剤データベースより処方箋発行医療機関コードが一致する医療機関名を設定する。
             */
            private String CzPrlsHNm;

            /**
             * CzDiDateInfs.
             * 調剤日別情報群
             */
            private CzDiDateInfs CzDiDateInfs;

            public String getCzDiMonth() {
                return CzDiMonth;
            }

            public void setCzDiMonth(String CzDiMonth) {
                this.CzDiMonth = CzDiMonth;
            }

            public String getCzPrCl() {
                return CzPrCl;
            }

            public void setCzPrCl(String CzPrCl) {
                this.CzPrCl = CzPrCl;
            }

            public String getCzGrpNum1() {
                return CzGrpNum1;
            }

            public void setCzGrpNum1(String CzGrpNum1) {
                this.CzGrpNum1 = CzGrpNum1;
            }

            public String getCzDiOrg() {
                return CzDiOrg;
            }

            public void setCzDiOrg(String CzDiOrg) {
                this.CzDiOrg = CzDiOrg;
            }

            public String getCzGrpNum2() {
                return CzGrpNum2;
            }

            public void setCzGrpNum2(String CzGrpNum2) {
                this.CzGrpNum2 = CzGrpNum2;
            }

            public String getCzPrIsOrg() {
                return CzPrIsOrg;
            }

            public void setCzPrIsOrg(String CzPrIsOrg) {
                this.CzPrIsOrg = CzPrIsOrg;
            }

            public String getCzMeTrDiHCd() {
                return CzMeTrDiHCd;
            }

            public void setCzMeTrDiHCd(String CzMeTrDiHCd) {
                this.CzMeTrDiHCd = CzMeTrDiHCd;
            }

            public String getCzMeTrDiHNm() {
                return CzMeTrDiHNm;
            }

            public void setCzMeTrDiHNm(String CzMeTrDiHNm) {
                this.CzMeTrDiHNm = CzMeTrDiHNm;
            }

            public String getCzPrlsHCd() {
                return CzPrlsHCd;
            }

            public void setCzPrlsHCd(String CzPrlsHCd) {
                this.CzPrlsHCd = CzPrlsHCd;
            }

            public String getCzPrlsHNm() {
                return CzPrlsHNm;
            }

            public void setCzPrlsHNm(String CzPrlsHNm) {
                this.CzPrlsHNm = CzPrlsHNm;
            }

            public CzDiDateInfs getCzDiDateInfs() {
                return CzDiDateInfs;
            }

            public void setCzDiDateInfs(CzDiDateInfs CzDiDateInfs) {
                this.CzDiDateInfs = CzDiDateInfs;
            }

        }

        /**
         * 調剤日別情報群.
         */
        public static class CzDiDateInfs {

            public CzDiDateInfs() {
            }

            /**
             * CzDiDateInf.
             * 調剤日別情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<CzDiDateInf> CzDiDateInf;

            public List<CzDiDateInf> getCzDiDateInf() {
                return CzDiDateInf;
            }

            public void setCzDiDateInf(List<CzDiDateInf> CzDiDateInf) {
                this.CzDiDateInf = CzDiDateInf;
            }

        }

        /**
         * 調剤日別情報.
         */
        public static class CzDiDateInf {

            public CzDiDateInf() {
            }

            /**
             * CzDiDate (YYYYMMDD).
             * 調剤日
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String CzDiDate;

            /**
             * CzDrugInfs.
             * 薬剤情報群
             */
            private CzDrugInfs CzDrugInfs;

            public String getCzDiDate() {
                return CzDiDate;
            }

            public void setCzDiDate(String CzDiDate) {
                this.CzDiDate = CzDiDate;
            }

            public CzDrugInfs getCzDrugInfs() {
                return CzDrugInfs;
            }

            public void setCzDrugInfs(CzDrugInfs CzDrugInfs) {
                this.CzDrugInfs = CzDrugInfs;
            }

        }

        /**
         * 薬剤情報群.
         */
        public static class CzDrugInfs {

            public CzDrugInfs() {
            }

            /**
             * CzDrugInf.
             * 薬剤情報
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<CzDrugInf> CzDrugInf;

            public List<CzDrugInf> getCzDrugInf() {
                return CzDrugInf;
            }

            public void setCzDrugInf(List<CzDrugInf> CzDrugInf) {
                this.CzDrugInf = CzDrugInf;
            }

        }

        /**
         * 薬剤情報.
         */
        public static class CzDrugInf {

            public CzDrugInf() {
            }

            /**
             * CzUsageCl.
             * 使用区分
             * 剤形区分（調剤結果）を元に設定する。電子処方箋管理サービスで取り扱うファイルの記録
             * 条件仕様（調剤編）別表13　剤形コード（調剤結果）参照
             */
            private String CzUsageCl;

            /**
             * CzUsageCdCt.
             * 用法コード種別
             * 用法コード種別を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）用法レコードの「用法コード種別」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String CzUsageCdCt;

            /**
             * CzUsageC.
             * 用法コード
             * 用法コード種別に対応する内容を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）用法レコードの「用法コード」
             */
            private String CzUsageC;

            /**
             * CzUsageN.
             * 用法名称
             * 用法コードに対応する内容を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）用法レコードの「用法名称」
             */
            private String CzUsageN;

            /**
             * CzSpInst.
             * 特別指示
             */
            private String CzSpInst;

            /**
             * CzDrugC.
             * 医薬品コード
             */
            private String CzDrugC;

            /**
             * CzDrugN.
             * 薬剤名
             * 医薬品または医療材料の名称を記設定する。
             */
            private String CzDrugN;

            /**
             * CzIngreN.
             * 成分名
             * 薬価基準収載医薬品コードに対する成分名を設定する。処方・調剤情報・院内処方等情報登録時点において薬価基準収載医薬品コードに紐づく「成分名」が
             * オンライン資格確認等システムで管理している後発医薬品マスタに存在しない場合、当該項目が表示されない可能性がある。
             */
            private String CzIngreN;

            /**
             * CzUnit.
             * 単位
             * 単位名を設定する。電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）薬品レコードの「単位名」
             */
            private String CzUnit;

            /**
             * CzQua1.
             * 使用量
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）薬品レコードの「分量」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String CzQua1;

            /**
             * CzOnDose.
             * １回用量
             */
            private String CzOnDose;

            /**
             * CzTimes.
             * 回数
             * 電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）用法レコードの「調剤数量」
             */
            @JsonSerialize(using = ToNumberSerializer.class)
            private String CzTimes;

            public String getCzUsageCl() {
                return CzUsageCl;
            }

            public void setCzUsageCl(String CzUsageCl) {
                this.CzUsageCl = CzUsageCl;
            }

            public String getCzUsageCdCt() {
                return CzUsageCdCt;
            }

            public void setCzUsageCdCt(String CzUsageCdCt) {
                this.CzUsageCdCt = CzUsageCdCt;
            }

            public String getCzUsageC() {
                return CzUsageC;
            }

            public void setCzUsageC(String CzUsageC) {
                this.CzUsageC = CzUsageC;
            }

            public String getCzUsageN() {
                return CzUsageN;
            }

            public void setCzUsageN(String CzUsageN) {
                this.CzUsageN = CzUsageN;
            }

            public String getCzSpInst() {
                return CzSpInst;
            }

            public void setCzSpInst(String CzSpInst) {
                this.CzSpInst = CzSpInst;
            }

            public String getCzDrugC() {
                return CzDrugC;
            }

            public void setCzDrugC(String CzDrugC) {
                this.CzDrugC = CzDrugC;
            }

            public String getCzDrugN() {
                return CzDrugN;
            }

            public void setCzDrugN(String CzDrugN) {
                this.CzDrugN = CzDrugN;
            }

            public String getCzIngreN() {
                return CzIngreN;
            }

            public void setCzIngreN(String CzIngreN) {
                this.CzIngreN = CzIngreN;
            }

            public String getCzUnit() {
                return CzUnit;
            }

            public void setCzUnit(String CzUnit) {
                this.CzUnit = CzUnit;
            }

            public String getCzQua1() {
                return CzQua1;
            }

            public void setCzQua1(String CzQua1) {
                this.CzQua1 = CzQua1;
            }

            public String getCzOnDose() {
                return CzOnDose;
            }

            public void setCzOnDose(String CzOnDose) {
                this.CzOnDose = CzOnDose;
            }

            public String getCzTimes() {
                return CzTimes;
            }

            public void setCzTimes(String CzTimes) {
                this.CzTimes = CzTimes;
            }

        }

    }

}
