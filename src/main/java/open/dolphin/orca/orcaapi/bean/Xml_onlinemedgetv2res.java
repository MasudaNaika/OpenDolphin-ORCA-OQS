package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinemedgetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_onlinemedgetv2res {

    private Onlinemedgetres onlinemedgetres;

    public Onlinemedgetres getOnlinemedgetres() {
        return onlinemedgetres;
    }

    public void setOnlinemedgetres(Onlinemedgetres onlinemedgetres) {
        this.onlinemedgetres = onlinemedgetres;
    }

    public static class Onlinemedgetres {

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
         * 診療年月
         */
        private String MeTrMonth;

        /**
         * 資格薬剤登録年月情報
         */
        private MeTrMonth_Information[] MeTrMonth_Information;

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

        public String getMeTrMonth() {
            return MeTrMonth;
        }

        public void setMeTrMonth(String MeTrMonth) {
            this.MeTrMonth = MeTrMonth;
        }

        public MeTrMonth_Information[] getMeTrMonth_Information() {
            return MeTrMonth_Information;
        }

        public void setMeTrMonth_Information(MeTrMonth_Information[] MeTrMonth_Information) {
            this.MeTrMonth_Information = MeTrMonth_Information;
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

    public static class MeTrMonth_Information {

        private String MeTrMonth;

        private MeTrD_Inf[] MeTrD_Inf;

        public String getMeTrMonth() {
            return MeTrMonth;
        }

        public void setMeTrMonth(String MeTrMonth) {
            this.MeTrMonth = MeTrMonth;
        }

        public MeTrD_Inf[] getMeTrD_Inf() {
            return MeTrD_Inf;
        }

        public void setMeTrD_Inf(MeTrD_Inf[] MeTrD_Inf) {
            this.MeTrD_Inf = MeTrD_Inf;
        }

    }

    public static class MeTrD_Inf {

        /**
         * 医療機関・薬局コード
         */
        private String MeTrDiHCd;

        /**
         * 医療機関・薬局名
         */
        private String MeTrDiHNm;

        /**
         * 処方箋発行医療機関コード
         */
        private String PrlsHCd;

        /**
         * 処方箋発行医療機関名
         */
        private String PrlsHNm;

        /**
         * 入外等の別
         */
        private String InOut;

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

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

    }

}
