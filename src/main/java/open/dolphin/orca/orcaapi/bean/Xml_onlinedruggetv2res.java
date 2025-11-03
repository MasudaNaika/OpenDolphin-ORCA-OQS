package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinedruggetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_onlinedruggetv2res {

    private Onlinedruggetres onlinedruggetres;

    public Onlinedruggetres getOnlinedruggetres() {
        return onlinedruggetres;
    }

    public void setOnlinedruggetres(Onlinedruggetres onlinedruggetres) {
        this.onlinedruggetres = onlinedruggetres;
    }

    public static class Onlinedruggetres {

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

        /**
         * 資格確認情報
         */
        private QuaInf QuaInf;

        private MeTrMonthInf[] MeTrMonthInf;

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

        public QuaInf getQuaInf() {
            return QuaInf;
        }

        public void setQuaInf(QuaInf QuaInf) {
            this.QuaInf = QuaInf;
        }

        public MeTrMonthInf[] getMeTrMonthInf() {
            return MeTrMonthInf;
        }

        public void setMeTrMonthInf(MeTrMonthInf[] MeTrMonthInf) {
            this.MeTrMonthInf = MeTrMonthInf;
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

    public static class MeTrMonthInf {

        /**
         * 入外等の別
         */
        private String InOut;

        /**
         * 調剤日別情報群
         */
        private DiDateInfs DiDateInfs;

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public DiDateInfs getDiDateInfs() {
            return DiDateInfs;
        }

        public void setDiDateInfs(DiDateInfs DiDateInfs) {
            this.DiDateInfs = DiDateInfs;
        }

    }

    public static class MeTrD_Inf {

        /**
         * 医療機関・薬局コード(2022/7 追加)
         */
        private String MeTrDiHCd;

        /**
         * 医療機関・薬局名(2022/7 追加)
         */
        private String MeTrDiHNm;

        /**
         * 処方箋発行医療機関コード(2022/7 追加)
         */
        private String PrlsHCd;

        /**
         * 処方箋発行医療機関名(2022/7 追加)
         */
        private String PrlsHNm;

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

    }

    public static class DiDateInfs {

        /**
         * 調剤日別情報群
         */
        private DiDateInf[] DiDateInf;

        public DiDateInf[] getDiDateInf() {
            return DiDateInf;
        }

        public void setDiDateInf(DiDateInf[] DiDateInf) {
            this.DiDateInf = DiDateInf;
        }

    }

    public static class DiDateInf {

        /**
         * 調剤日
         */
        private String DiDay;

        /**
         * 処方箋発行日
         */
        private String PrDate;

        /**
         * 医療機関・薬局コード(2022/7 追加)
         */
        private String MeTrDiHCd;

        /**
         * 医療機関・薬局名(2022/7 追加)
         */
        private String MeTrDiHNm;

        /**
         * 処方箋発行医療機関コード(2022/7 追加)
         */
        private String PrlsHCd;

        /**
         * 処方箋発行医療機関名(2022/7 追加)
         */
        private String PrlsHNm;

        /**
         * 薬剤情報群
         */
        private DrugInfs DrugInfs;

        public String getDiDay() {
            return DiDay;
        }

        public void setDiDay(String DiDay) {
            this.DiDay = DiDay;
        }

        public String getPrDate() {
            return PrDate;
        }

        public void setPrDate(String PrDate) {
            this.PrDate = PrDate;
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

        public DrugInfs getDrugInfs() {
            return DrugInfs;
        }

        public void setDrugInfs(DrugInfs DrugInfs) {
            this.DrugInfs = DrugInfs;
        }

    }

    public static class DrugInfs {

        /**
         * 薬剤情報
         */
        private DrugInf[] DrugInf;

        public DrugInf[] getDrugInf() {
            return DrugInf;
        }

        public void setDrugInf(DrugInf[] DrugInf) {
            this.DrugInf = DrugInf;
        }

    }

    public static class DrugInf {

        /**
         * 診療識別等区分
         */
        private String MeTrIdCl;

        /**
         * 用法コード
         */
        private String UsageC;

        /**
         * 用法名称
         */
        private String UsageN;

        /**
         * 特別指示
         */
        private String SpInst;

        /**
         * 医薬品コード
         */
        private String DrugC;

        /**
         * 薬剤名
         */
        private String DrugN;

        /**
         * 成分名
         */
        private String IngreN;

        /**
         * 単位
         */
        private String Unit;

        /**
         * 使用量
         */
        private String Qua1;

        /**
         * 1回用量
         */
        private String OnDose;

        /**
         * 回数
         */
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

}
