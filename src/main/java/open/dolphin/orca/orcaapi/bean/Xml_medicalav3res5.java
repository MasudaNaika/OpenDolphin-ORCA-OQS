package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalav3res5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalav3res5 {

    private Medicalav3res5 medicalav3res5;

    public Medicalav3res5 getMedicalav3res5() {
        return medicalav3res5;
    }

    public void setMedicalav3res5(Medicalav3res5 medicalav3res5) {
        this.medicalav3res5 = medicalav3res5;
    }

    public static class Medicalav3res5 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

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
         * 診療日付
         */
        private String Perform_Date;

        /**
         * 診療内容（投薬）
         */
        private Medical_Information Medical_Information;

        /**
         * 診療内容（入院調剤料自動算定）
         */
        private Ad_Dispensing_Information Ad_Dispensing_Information;

        /**
         * メッセージ
         */
        private Medical_Message_Information Medical_Message_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getResponse_Number() {
            return Response_Number;
        }

        public void setResponse_Number(String Response_Number) {
            this.Response_Number = Response_Number;
        }

        public String getKarte_Uid() {
            return Karte_Uid;
        }

        public void setKarte_Uid(String Karte_Uid) {
            this.Karte_Uid = Karte_Uid;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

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

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Ad_Dispensing_Information getAd_Dispensing_Information() {
            return Ad_Dispensing_Information;
        }

        public void setAd_Dispensing_Information(Ad_Dispensing_Information Ad_Dispensing_Information) {
            this.Ad_Dispensing_Information = Ad_Dispensing_Information;
        }

        public Medical_Message_Information getMedical_Message_Information() {
            return Medical_Message_Information;
        }

        public void setMedical_Message_Information(Medical_Message_Information Medical_Message_Information) {
            this.Medical_Message_Information = Medical_Message_Information;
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

    public static class Medical_Information {

        private Medical_Info[] Medical_Info;

        public Medical_Info[] getMedical_Info() {
            return Medical_Info;
        }

        public void setMedical_Info(Medical_Info[] Medical_Info) {
            this.Medical_Info = Medical_Info;
        }

    }

    public static class Ad_Dispensing_Information {

        private Ad_Dispensing_Info[] Ad_Dispensing_Info;

        public Ad_Dispensing_Info[] getAd_Dispensing_Info() {
            return Ad_Dispensing_Info;
        }

        public void setAd_Dispensing_Info(Ad_Dispensing_Info[] Ad_Dispensing_Info) {
            this.Ad_Dispensing_Info = Ad_Dispensing_Info;
        }

    }

    public static class Medical_Message_Information {

        private Medical_Message_Info Medical_Message_Info;

        private Medical_Warning_Info[] Medical_Warning_Info;

        public Medical_Message_Info getMedical_Message_Info() {
            return Medical_Message_Info;
        }

        public void setMedical_Message_Info(Medical_Message_Info Medical_Message_Info) {
            this.Medical_Message_Info = Medical_Message_Info;
        }

        public Medical_Warning_Info[] getMedical_Warning_Info() {
            return Medical_Warning_Info;
        }

        public void setMedical_Warning_Info(Medical_Warning_Info[] Medical_Warning_Info) {
            this.Medical_Warning_Info = Medical_Warning_Info;
        }

    }

    public static class Medical_Info {

        /**
         * 診療科
         */
        private String Department_Code;

        private String Department_Name;

        /**
         * 保険組合せ
         */
        private String Insurance_Combination_Number;

        private String InsuranceProvider_WholeName;

        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 保険組合せ状態
         */
        private String Insurance_Combination_Mode;

        private String Medical_Class_Group;

        private String Medical_Class;

        private String Medical_Class_Name;

        /**
         * 算定日（合計）
         */
        private Medical_Day_Information[] Medical_Day_Information;

        /**
         * 同日再入院日
         */
        private Readmission_Day_Information Readmission_Day_Information;

        /**
         * 剤点数
         */
        private String Medical_Point;

        /**
         * 包括区分
         */
        private String Medical_Inclusion_Class;

        private Medication_Info[] Medication_Info;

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

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public String getMedical_Class_Group() {
            return Medical_Class_Group;
        }

        public void setMedical_Class_Group(String Medical_Class_Group) {
            this.Medical_Class_Group = Medical_Class_Group;
        }

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class_Name() {
            return Medical_Class_Name;
        }

        public void setMedical_Class_Name(String Medical_Class_Name) {
            this.Medical_Class_Name = Medical_Class_Name;
        }

        public Medical_Day_Information[] getMedical_Day_Information() {
            return Medical_Day_Information;
        }

        public void setMedical_Day_Information(Medical_Day_Information[] Medical_Day_Information) {
            this.Medical_Day_Information = Medical_Day_Information;
        }

        public Readmission_Day_Information getReadmission_Day_Information() {
            return Readmission_Day_Information;
        }

        public void setReadmission_Day_Information(Readmission_Day_Information Readmission_Day_Information) {
            this.Readmission_Day_Information = Readmission_Day_Information;
        }

        public String getMedical_Point() {
            return Medical_Point;
        }

        public void setMedical_Point(String Medical_Point) {
            this.Medical_Point = Medical_Point;
        }

        public String getMedical_Inclusion_Class() {
            return Medical_Inclusion_Class;
        }

        public void setMedical_Inclusion_Class(String Medical_Inclusion_Class) {
            this.Medical_Inclusion_Class = Medical_Inclusion_Class;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Name;

        public String getPublicInsurance_Name() {
            return PublicInsurance_Name;
        }

        public void setPublicInsurance_Name(String PublicInsurance_Name) {
            this.PublicInsurance_Name = PublicInsurance_Name;
        }

    }

    public static class Medical_Day_Information {

        private Medical_Day_Info[] Medical_Day_Info;

        public Medical_Day_Info[] getMedical_Day_Info() {
            return Medical_Day_Info;
        }

        public void setMedical_Day_Info(Medical_Day_Info[] Medical_Day_Info) {
            this.Medical_Day_Info = Medical_Day_Info;
        }

    }

    public static class Readmission_Day_Information {

        private Readmission_Day_Info[] Readmission_Day_Info;

        public Readmission_Day_Info[] getReadmission_Day_Info() {
            return Readmission_Day_Info;
        }

        public void setReadmission_Day_Info(Readmission_Day_Info[] Readmission_Day_Info) {
            this.Readmission_Day_Info = Readmission_Day_Info;
        }

    }

    public static class Medication_Info {

        private String Medication_Code;

        private String Medication_Name;

        private String Medication_Number;

        /**
         * 単位コード
         */
        private String Medication_Unit_Code;

        private String Medication_Unit_Code_Name;

        private String Medication_Auto_Addition;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
        }

        public String getMedication_Unit_Code() {
            return Medication_Unit_Code;
        }

        public void setMedication_Unit_Code(String Medication_Unit_Code) {
            this.Medication_Unit_Code = Medication_Unit_Code;
        }

        public String getMedication_Unit_Code_Name() {
            return Medication_Unit_Code_Name;
        }

        public void setMedication_Unit_Code_Name(String Medication_Unit_Code_Name) {
            this.Medication_Unit_Code_Name = Medication_Unit_Code_Name;
        }

        public String getMedication_Auto_Addition() {
            return Medication_Auto_Addition;
        }

        public void setMedication_Auto_Addition(String Medication_Auto_Addition) {
            this.Medication_Auto_Addition = Medication_Auto_Addition;
        }

    }

    public static class Medical_Day_Info {

        private String Medical_Class_Number;

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

    }

    public static class Readmission_Day_Info {

        private String Readmission_Day;

        private String Readmission_Class_Number;

        public String getReadmission_Day() {
            return Readmission_Day;
        }

        public void setReadmission_Day(String Readmission_Day) {
            this.Readmission_Day = Readmission_Day;
        }

        public String getReadmission_Class_Number() {
            return Readmission_Class_Number;
        }

        public void setReadmission_Class_Number(String Readmission_Class_Number) {
            this.Readmission_Class_Number = Readmission_Class_Number;
        }

    }

    public static class Ad_Dispensing_Info {

        /**
         * 診療科
         */
        private String Department_Code;

        private String Department_Name;

        /**
         * 保険組合せ
         */
        private String Insurance_Combination_Number;

        private String InsuranceProvider_WholeName;

        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 保険組合せ状態
         */
        private String Insurance_Combination_Mode;

        /**
         * 剤番号
         */
        private String Medical_Number;

        private String Medical_Class_Group;

        private String Medical_Class;

        private String Medical_Class_Name;

        /**
         * 算定日（合計）
         */
        private Medical_Day_Information[] Medical_Day_Information;

        /**
         * 同日再入院日
         */
        private Readmission_Day_Information Readmission_Day_Information;

        /**
         * 剤点数
         */
        private String Medical_Point;

        /**
         * 包括区分
         */
        private String Medical_Inclusion_Class;

        private Medication_Info[] Medication_Info;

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

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public String getMedical_Number() {
            return Medical_Number;
        }

        public void setMedical_Number(String Medical_Number) {
            this.Medical_Number = Medical_Number;
        }

        public String getMedical_Class_Group() {
            return Medical_Class_Group;
        }

        public void setMedical_Class_Group(String Medical_Class_Group) {
            this.Medical_Class_Group = Medical_Class_Group;
        }

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class_Name() {
            return Medical_Class_Name;
        }

        public void setMedical_Class_Name(String Medical_Class_Name) {
            this.Medical_Class_Name = Medical_Class_Name;
        }

        public Medical_Day_Information[] getMedical_Day_Information() {
            return Medical_Day_Information;
        }

        public void setMedical_Day_Information(Medical_Day_Information[] Medical_Day_Information) {
            this.Medical_Day_Information = Medical_Day_Information;
        }

        public Readmission_Day_Information getReadmission_Day_Information() {
            return Readmission_Day_Information;
        }

        public void setReadmission_Day_Information(Readmission_Day_Information Readmission_Day_Information) {
            this.Readmission_Day_Information = Readmission_Day_Information;
        }

        public String getMedical_Point() {
            return Medical_Point;
        }

        public void setMedical_Point(String Medical_Point) {
            this.Medical_Point = Medical_Point;
        }

        public String getMedical_Inclusion_Class() {
            return Medical_Inclusion_Class;
        }

        public void setMedical_Inclusion_Class(String Medical_Inclusion_Class) {
            this.Medical_Inclusion_Class = Medical_Inclusion_Class;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medical_Message_Info {

        private String Medical_Result;

        private String Medical_Result_Message1;

        private String Medical_Result_Message2;

        public String getMedical_Result() {
            return Medical_Result;
        }

        public void setMedical_Result(String Medical_Result) {
            this.Medical_Result = Medical_Result;
        }

        public String getMedical_Result_Message1() {
            return Medical_Result_Message1;
        }

        public void setMedical_Result_Message1(String Medical_Result_Message1) {
            this.Medical_Result_Message1 = Medical_Result_Message1;
        }

        public String getMedical_Result_Message2() {
            return Medical_Result_Message2;
        }

        public void setMedical_Result_Message2(String Medical_Result_Message2) {
            this.Medical_Result_Message2 = Medical_Result_Message2;
        }

    }

    public static class Medical_Warning_Info {

        private String Medical_Warning;

        private String Medical_Warning_Message;

        public String getMedical_Warning() {
            return Medical_Warning;
        }

        public void setMedical_Warning(String Medical_Warning) {
            this.Medical_Warning = Medical_Warning;
        }

        public String getMedical_Warning_Message() {
            return Medical_Warning_Message;
        }

        public void setMedical_Warning_Message(String Medical_Warning_Message) {
            this.Medical_Warning_Message = Medical_Warning_Message;
        }

    }

}
