package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import open.dolphin.common.util.AsItIsStrategy;
import open.dolphin.common.util.ToNumberSerializer;

/**
 * 薬剤情報等閲覧要求 YZK-IF-001 YZKsiquc01req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class YZK_IF_001 {

    public YZK_IF_001() {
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
         * 医療機関（薬局）コード
         * 保険医療機関について定められた10桁のコード
         * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））閲覧同意情報は、オンライン資格確認用電子証明書の申請に係る医療機関（薬局）コードごとに管理する。よって、オンライン資格確認用電子証明書の申請に係る医療機関（薬局）コードを設定する必要がある。
         */
        private String MedicalInstitutionCode;

        /**
         * InsurerNumber.
         * 保険者番号
         * 券面記載の保険者番号
         * 医療扶助の場合、券面記載の公費負担者番号保険者番号が8桁に満たない場合は、先頭から"スペース"を記録し、8桁で設定する。（市町村国保の保険者番号は、退職（「67」）を除き有効桁数6桁であるため、先頭2桁は先頭スペース詰とする。）
         */
        private String InsurerNumber;

        /**
         * InsuranceCardSymbol.
         * 被保険者証等記号
         * 券面記載の被保険者証等記号※被保険者証等記号の設定が無い保険者の場合、設定しない（出現しない）。
         * ※医療扶助の場合、設定しない（出現しない）。
         * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
         */
        private String InsuranceCardSymbol;

        /**
         * InsuredPersonIdentificationNumber.
         * 被保険者証等番号
         * 券面記載の被保険者証等番号
         * 医療扶助の場合、券面記載の受給者番号（7桁固定）
         */
        private String InsuredPersonIdentificationNumber;

        /**
         * BranchNumber.
         * 枝番
         * 券面記載の枝番（2桁の番号）加入者の被保険者証等記号・番号単位に設定した枝番（2桁の番号）
         * ※後期高齢者と医療扶助の場合、設定しない（出現しない）こと。後期高齢者と医療扶助以外の場合、必ず設定する（出現する）こと。
         * ※タグ設定のみで値の設定が無い場合、タグ設定なしとみなす。
         */
        private String BranchNumber;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関等ごとに使用できる項目（使用は任意）要求ファイルに設定した値が結果ファイルで返却される。
         * 既存システムで固有に管理する項目で対となる要求ファイルと結果ファイルを紐付することが可能。
         */
        private String ArbitraryFileIdentifier;

        public String getMedicalInstitutionCode() {
            return MedicalInstitutionCode;
        }

        public void setMedicalInstitutionCode(String MedicalInstitutionCode) {
            this.MedicalInstitutionCode = MedicalInstitutionCode;
        }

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
         * StartDate (YYYYMM).
         * 開始年月※１
         * 取得したい薬剤情報等の開始年月
         * 脚注（※１）参照要求期間分を返却
         * 「202109」以降を指定すること。
         * ※薬剤・診療情報管理で取り扱う情報は、診療年月が2021年9月以降分であるため。
         * ※診療情報については、2022年6月以降受付分を表示対象とする。
         * ※「開始年月」に2021年8月以前を指定されてもエラーとはしません。
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String StartDate;

        /**
         * EndDate (YYYYMM).
         * 終了年月※１
         * 取得したい薬剤情報等の終了年月
         * 脚注（※１）参照要求期間分を返却
         * 「999999」が指定された場合、処理年月として扱う。
         * 開始年月から終了年月の期間は5年（60カ月）以内とすること。
         * ※「終了年月」に2021年8月以前を指定されてもエラーとはしません。
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String EndDate;

        /**
         * LastDate (YYYYMMDD).
         * 前回取得日※１
         * 前回薬剤情報等を取得した年月日
         * 要求ファイル種別が「2：薬剤情報XML」または「4：薬剤・診療情報XML」の場合のみ、設定可能
         * 脚注（※１）参照
         * ※正常に薬剤情報等が取得できた日付を設定する。指定した前回取得日以降に登録・更新した薬剤情報等を取得対象とする。
         * 
         * ※閲覧結果は、前回取得日以降に登録・更新した薬剤情報等が含まれる診療年月の単位で返却する。
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String LastDate;

        /**
         * FileCategory.
         * 要求ファイル種別
         * 取得要求対象のファイル種別を設定する区分
         * ※コード値は、別紙5-2 業務コード仕様[YZKCD001]を参照取得要求対象のファイル種別を設定する。
         */
        private String FileCategory;

        /**
         * PrDiInfClassification.
         * 処方・調剤情報閲覧区分
         * 処方・調剤情報を閲覧するか設定する区分
         * ※コード値は、別紙5-2 業務コード仕様[YZKCD009]を参照
         */
        private String PrDiInfClassification;

        /**
         * MedicalTreatmentFlag.
         * 診療区分
         * 診療の種類
         * 「1:外来」　「2:訪問診療等」 「3:オンライン診療等」
         * ※詳細は、別紙5-2_業務コード仕様（薬剤情報等・特定健診情報）[YZKCD010]を参照未設定の場合は「1:外来」として扱う。
         */
        private String MedicalTreatmentFlag;

        public String getStartDate() {
            return StartDate;
        }

        public void setStartDate(String StartDate) {
            this.StartDate = StartDate;
        }

        public String getEndDate() {
            return EndDate;
        }

        public void setEndDate(String EndDate) {
            this.EndDate = EndDate;
        }

        public String getLastDate() {
            return LastDate;
        }

        public void setLastDate(String LastDate) {
            this.LastDate = LastDate;
        }

        public String getFileCategory() {
            return FileCategory;
        }

        public void setFileCategory(String FileCategory) {
            this.FileCategory = FileCategory;
        }

        public String getPrDiInfClassification() {
            return PrDiInfClassification;
        }

        public void setPrDiInfClassification(String PrDiInfClassification) {
            this.PrDiInfClassification = PrDiInfClassification;
        }

        public String getMedicalTreatmentFlag() {
            return MedicalTreatmentFlag;
        }

        public void setMedicalTreatmentFlag(String MedicalTreatmentFlag) {
            this.MedicalTreatmentFlag = MedicalTreatmentFlag;
        }

    }

}
