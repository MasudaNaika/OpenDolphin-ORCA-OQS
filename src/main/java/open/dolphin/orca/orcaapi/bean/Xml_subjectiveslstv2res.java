package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_subjectiveslstv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_subjectiveslstv2res {

    private Subjectiveslstres subjectiveslstres;

    public Subjectiveslstres getSubjectiveslstres() {
        return subjectiveslstres;
    }

    public void setSubjectiveslstres(Subjectiveslstres subjectiveslstres) {
        this.subjectiveslstres = subjectiveslstres;
    }

    public static class Subjectiveslstres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Patient_Information Patient_Information;

        /**
         * 診療年月
         */
        private String Perform_Date;

        /**
         * 症状詳記リスト
         */
        private Subjectives_Information[] Subjectives_Information;

        /**
         * 症状詳記内容
         */
        private Subjectives_Code_Information Subjectives_Code_Information;

        /**
         * 症状詳記区分リスト
         */
        private Subjectives_Detail_Information[] Subjectives_Detail_Information;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public Subjectives_Information[] getSubjectives_Information() {
            return Subjectives_Information;
        }

        public void setSubjectives_Information(Subjectives_Information[] Subjectives_Information) {
            this.Subjectives_Information = Subjectives_Information;
        }

        public Subjectives_Code_Information getSubjectives_Code_Information() {
            return Subjectives_Code_Information;
        }

        public void setSubjectives_Code_Information(Subjectives_Code_Information Subjectives_Code_Information) {
            this.Subjectives_Code_Information = Subjectives_Code_Information;
        }

        public Subjectives_Detail_Information[] getSubjectives_Detail_Information() {
            return Subjectives_Detail_Information;
        }

        public void setSubjectives_Detail_Information(Subjectives_Detail_Information[] Subjectives_Detail_Information) {
            this.Subjectives_Detail_Information = Subjectives_Detail_Information;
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

    public static class Subjectives_Information {

        private String InOut;

        /**
         * 診療科
         */
        private String Department_Code;

        private String Department_Name;

        /**
         * 保険組合せ情報
         */
        private HealthInsurance_Information HealthInsurance_Information;

        /**
         * 診療日
         */
        private String Perform_Day;

        /**
         * 症状詳記区分
         */
        private String Subjectives_Detail_Record;

        private String Subjectives_Detail_Record_WholeName;

        /**
         * 連番
         */
        private String Subjectives_Number;

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Name() {
            return Department_Name;
        }

        public void setDepartment_Name(String Department_Name) {
            this.Department_Name = Department_Name;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public String getPerform_Day() {
            return Perform_Day;
        }

        public void setPerform_Day(String Perform_Day) {
            this.Perform_Day = Perform_Day;
        }

        public String getSubjectives_Detail_Record() {
            return Subjectives_Detail_Record;
        }

        public void setSubjectives_Detail_Record(String Subjectives_Detail_Record) {
            this.Subjectives_Detail_Record = Subjectives_Detail_Record;
        }

        public String getSubjectives_Detail_Record_WholeName() {
            return Subjectives_Detail_Record_WholeName;
        }

        public void setSubjectives_Detail_Record_WholeName(String Subjectives_Detail_Record_WholeName) {
            this.Subjectives_Detail_Record_WholeName = Subjectives_Detail_Record_WholeName;
        }

        public String getSubjectives_Number() {
            return Subjectives_Number;
        }

        public void setSubjectives_Number(String Subjectives_Number) {
            this.Subjectives_Number = Subjectives_Number;
        }

    }

    public static class Subjectives_Code_Information {

        private String Subjectives_Code;

        public String getSubjectives_Code() {
            return Subjectives_Code;
        }

        public void setSubjectives_Code(String Subjectives_Code) {
            this.Subjectives_Code = Subjectives_Code;
        }

    }

    public static class Subjectives_Detail_Information {

        /**
         * 症状詳記区分
         */
        private String Subjectives_Detail_Record;

        private String Subjectives_Detail_Record_WholeName;

        public String getSubjectives_Detail_Record() {
            return Subjectives_Detail_Record;
        }

        public void setSubjectives_Detail_Record(String Subjectives_Detail_Record) {
            this.Subjectives_Detail_Record = Subjectives_Detail_Record;
        }

        public String getSubjectives_Detail_Record_WholeName() {
            return Subjectives_Detail_Record_WholeName;
        }

        public void setSubjectives_Detail_Record_WholeName(String Subjectives_Detail_Record_WholeName) {
            this.Subjectives_Detail_Record_WholeName = Subjectives_Detail_Record_WholeName;
        }

    }

    public static class HealthInsurance_Information {

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 保険組合せ有効期間
         */
        private String Insurance_Combination_StartDate;

        private String Insurance_Combination_ExpiredDate;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_WholeName;

        private String InsuranceProvider_Number;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        /**
         * 枝番
         */
        private String HealthInsuredPerson_Branch_Number;

        /**
         * 補助区分
         */
        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_WholeName;

        /**
         * 本人家族区分
         */
        private String RelationToInsuredPerson;

        /**
         * 公費情報
         */
        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 保険組合せ状態
         */
        private String Insurance_Combination_Mode;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_StartDate() {
            return Insurance_Combination_StartDate;
        }

        public void setInsurance_Combination_StartDate(String Insurance_Combination_StartDate) {
            this.Insurance_Combination_StartDate = Insurance_Combination_StartDate;
        }

        public String getInsurance_Combination_ExpiredDate() {
            return Insurance_Combination_ExpiredDate;
        }

        public void setInsurance_Combination_ExpiredDate(String Insurance_Combination_ExpiredDate) {
            this.Insurance_Combination_ExpiredDate = Insurance_Combination_ExpiredDate;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getHealthInsuredPerson_Symbol() {
            return HealthInsuredPerson_Symbol;
        }

        public void setHealthInsuredPerson_Symbol(String HealthInsuredPerson_Symbol) {
            this.HealthInsuredPerson_Symbol = HealthInsuredPerson_Symbol;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

        public String getHealthInsuredPerson_Branch_Number() {
            return HealthInsuredPerson_Branch_Number;
        }

        public void setHealthInsuredPerson_Branch_Number(String HealthInsuredPerson_Branch_Number) {
            this.HealthInsuredPerson_Branch_Number = HealthInsuredPerson_Branch_Number;
        }

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getHealthInsuredPerson_Assistance_WholeName() {
            return HealthInsuredPerson_Assistance_WholeName;
        }

        public void setHealthInsuredPerson_Assistance_WholeName(String HealthInsuredPerson_Assistance_WholeName) {
            this.HealthInsuredPerson_Assistance_WholeName = HealthInsuredPerson_Assistance_WholeName;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public String getInsurance_Combination_Mode() {
            return Insurance_Combination_Mode;
        }

        public void setInsurance_Combination_Mode(String Insurance_Combination_Mode) {
            this.Insurance_Combination_Mode = Insurance_Combination_Mode;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        public String getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String getPublicInsurance_Name() {
            return PublicInsurance_Name;
        }

        public void setPublicInsurance_Name(String PublicInsurance_Name) {
            this.PublicInsurance_Name = PublicInsurance_Name;
        }

        public String getPublicInsurer_Number() {
            return PublicInsurer_Number;
        }

        public void setPublicInsurer_Number(String PublicInsurer_Number) {
            this.PublicInsurer_Number = PublicInsurer_Number;
        }

        public String getPublicInsuredPerson_Number() {
            return PublicInsuredPerson_Number;
        }

        public void setPublicInsuredPerson_Number(String PublicInsuredPerson_Number) {
            this.PublicInsuredPerson_Number = PublicInsuredPerson_Number;
        }

    }

}
