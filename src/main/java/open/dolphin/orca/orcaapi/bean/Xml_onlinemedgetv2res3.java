package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinemedgetv2res3.
 *
 * @author masuda, Masudana Ika
 */
public class Xml_onlinemedgetv2res3 {

    private Data data;

    public Xml_onlinemedgetv2res3() {
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public static class Data {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 資格確認情報
         */
        private QuaInf QuaInf;

        private MeTrMonthInf MeTrMonthInf;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public QuaInf getQuaInf() {
            return QuaInf;
        }

        public void setQuaInf(QuaInf QuaInf) {
            this.QuaInf = QuaInf;
        }

        public MeTrMonthInf getMeTrMonthInf() {
            return MeTrMonthInf;
        }

        public void setMeTrMonthInf(MeTrMonthInf MeTrMonthInf) {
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
         * 診療日別情報群
         */
        private DiDateInfs DiDateInfs;

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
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

    public static class DiDateInfs {

        /**
         * 診療日別情報
         */
        private DiDateInf DiDateInf;

        public DiDateInf getDiDateInf() {
            return DiDateInf;
        }

        public void setDiDateInf(DiDateInf DiDateInf) {
            this.DiDateInf = DiDateInf;
        }

    }

    public static class DiDateInf {

        /**
         * 診療日
         */
        private String DiDate;

        /**
         * 処方箋発行日
         */
        private String PrDate;

        /**
         * 診療情報群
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

        public MeTrInfs getMeTrInfs() {
            return MeTrInfs;
        }

        public void setMeTrInfs(MeTrInfs MeTrInfs) {
            this.MeTrInfs = MeTrInfs;
        }

    }

    public static class MeTrInfs {

        /**
         * 診療情報
         */
        private MeTrInf[] MeTrInf;

        public MeTrInf[] getMeTrInf() {
            return MeTrInf;
        }

        public void setMeTrInf(MeTrInf[] MeTrInf) {
            this.MeTrInf = MeTrInf;
        }

    }

    public static class MeTrInf {

        /**
         * 診療識別等区分
         */
        private String MeTrIdCl;

        /**
         * 診療行為コード
         */
        private String SinInfCd;

        /**
         * 診療行為名
         */
        private String SinInfN;

        /**
         * 単位
         */
        private String Unit;

        /**
         * 使用量
         */
        private String Qua1;

        /**
         * 数量2
         */
        private String Qua2;

        /**
         * 回数
         */
        private String Times;

        /**
         * 歯科診療行為加算情報
         */
        private DenMeTrAddInf[] DenMeTrAddInf;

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

        public DenMeTrAddInf[] getDenMeTrAddInf() {
            return DenMeTrAddInf;
        }

        public void setDenMeTrAddInf(DenMeTrAddInf[] DenMeTrAddInf) {
            this.DenMeTrAddInf = DenMeTrAddInf;
        }

    }

    public static class DenMeTrAddInf {

        /**
         * 診療行為加算コード
         */
        private String DenMeTrAddCd;

        /**
         * 診療行為加算名称
         */
        private String DenMeTrAddNm;

        /**
         * 診療行為加算数量
         */
        private String DenMeTrAddQua;

        /**
         * 診療行為加算数量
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

}
