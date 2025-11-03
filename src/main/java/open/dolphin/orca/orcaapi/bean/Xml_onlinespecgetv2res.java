package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinespecgetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_onlinespecgetv2res {

    private Onlinespecgetres onlinespecgetres;

    public Onlinespecgetres getOnlinespecgetres() {
        return onlinespecgetres;
    }

    public void setOnlinespecgetres(Onlinespecgetres onlinespecgetres) {
        this.onlinespecgetres = onlinespecgetres;
    }

    public static class Onlinespecgetres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 実施年月日
         */
        private String Req_EffectiveTime;

        /**
         * 資格薬剤登録年月情報
         */
        private EffectiveTime_Information[] EffectiveTime_Information;

        /**
         * 資格確認情報
         */
        private QuaInf QuaInf;

        /**
         * 特定健診情報
         */
        private SpecificHealthCheckupInfo[] SpecificHealthCheckupInfo;

        public String getInformation_Date() {
            return Information_Date;
        }

        public void setInformation_Date(String Information_Date) {
            this.Information_Date = Information_Date;
        }

        public String getInformation_Time() {
            return Information_Time;
        }

        public void setInformation_Time(String Information_Time) {
            this.Information_Time = Information_Time;
        }

        public String getApi_Result() {
            return Api_Result;
        }

        public void setApi_Result(String Api_Result) {
            this.Api_Result = Api_Result;
        }

        public String getApi_Result_Message() {
            return Api_Result_Message;
        }

        public void setApi_Result_Message(String Api_Result_Message) {
            this.Api_Result_Message = Api_Result_Message;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public String getReq_EffectiveTime() {
            return Req_EffectiveTime;
        }

        public void setReq_EffectiveTime(String Req_EffectiveTime) {
            this.Req_EffectiveTime = Req_EffectiveTime;
        }

        public EffectiveTime_Information[] getEffectiveTime_Information() {
            return EffectiveTime_Information;
        }

        public void setEffectiveTime_Information(EffectiveTime_Information[] EffectiveTime_Information) {
            this.EffectiveTime_Information = EffectiveTime_Information;
        }

        public QuaInf getQuaInf() {
            return QuaInf;
        }

        public void setQuaInf(QuaInf QuaInf) {
            this.QuaInf = QuaInf;
        }

        public SpecificHealthCheckupInfo[] getSpecificHealthCheckupInfo() {
            return SpecificHealthCheckupInfo;
        }

        public void setSpecificHealthCheckupInfo(SpecificHealthCheckupInfo[] SpecificHealthCheckupInfo) {
            this.SpecificHealthCheckupInfo = SpecificHealthCheckupInfo;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(String BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

    }

    public static class EffectiveTime_Information {

        private String EffectiveTime;

        public String getEffectiveTime() {
            return EffectiveTime;
        }

        public void setEffectiveTime(String EffectiveTime) {
            this.EffectiveTime = EffectiveTime;
        }

    }

    public static class QuaInf {

        /**
         * 保険者番号
         */
        private String InsNum;

        /**
         * 被保険者証記号
         */
        private String InsCdSym;

        /**
         * 被保険者証番号
         */
        private String InsCdNum;

        /**
         * 被保険者証枝番
         */
        private String BrancNum;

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

    }

    public static class SpecificHealthCheckupInfo {

        /**
         * 実施年月日
         */
        private String EffectiveTime;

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

    public static class HealthCheckupResultAndQuestionInfos {

        /**
         * 健診結果・質問票情報
         */
        private HealthCheckupResultAndQuestionInfo[] HealthCheckupResultAndQuestionInfo;

        public HealthCheckupResultAndQuestionInfo[] getHealthCheckupResultAndQuestionInfo() {
            return HealthCheckupResultAndQuestionInfo;
        }

        public void setHealthCheckupResultAndQuestionInfo(HealthCheckupResultAndQuestionInfo[] HealthCheckupResultAndQuestionInfo) {
            this.HealthCheckupResultAndQuestionInfo = HealthCheckupResultAndQuestionInfo;
        }

    }

    public static class HealthCheckupResultAndQuestionInfo {

        /**
         * 項目コード
         */
        private String ItemCode;

        /**
         * 項目名
         */
        private String ItemName;

        /**
         * データ型
         */
        private String DataType;

        /**
         * データ値
         */
        private String DataValue;

        /**
         * 単位
         */
        private String Unit;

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

    }

}
