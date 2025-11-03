package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res2.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res2 {

    private Patientmodv3res2 patientmodv3res2;

    public Patientmodv3res2 getPatientmodv3res2() {
        return patientmodv3res2;
    }

    public void setPatientmodv3res2(Patientmodv3res2 patientmodv3res2) {
        this.patientmodv3res2 = patientmodv3res2;
    }

    public static class Patientmodv3res2 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Continue_Mode;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Patient_Information Patient_Information;

        /**
         * 保険情報
         */
        private HealthInsurance_Information HealthInsurance_Information;

        /**
         * 公費情報
         */
        private PublicInsurance_Information PublicInsurance_Information;

        /**
         * 保険組合せ情報
         */
        private HealthInsurance_Combination_Information HealthInsurance_Combination_Information;

        /**
         * エラーメッセージ
         */
        private Patient_Message_Information Patient_Message_Information;

        /**
         * ワーニングメッセージ
         */
        private Patient_Warning_Information Patient_Warning_Information;

        /**
         * 確認メッセージ
         */
        private Patient_Select_Information Patient_Select_Information;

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

        public String getContinue_Mode() {
            return Continue_Mode;
        }

        public void setContinue_Mode(String Continue_Mode) {
            this.Continue_Mode = Continue_Mode;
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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public PublicInsurance_Information getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public HealthInsurance_Combination_Information getHealthInsurance_Combination_Information() {
            return HealthInsurance_Combination_Information;
        }

        public void setHealthInsurance_Combination_Information(HealthInsurance_Combination_Information HealthInsurance_Combination_Information) {
            this.HealthInsurance_Combination_Information = HealthInsurance_Combination_Information;
        }

        public Patient_Message_Information getPatient_Message_Information() {
            return Patient_Message_Information;
        }

        public void setPatient_Message_Information(Patient_Message_Information Patient_Message_Information) {
            this.Patient_Message_Information = Patient_Message_Information;
        }

        public Patient_Warning_Information getPatient_Warning_Information() {
            return Patient_Warning_Information;
        }

        public void setPatient_Warning_Information(Patient_Warning_Information Patient_Warning_Information) {
            this.Patient_Warning_Information = Patient_Warning_Information;
        }

        public Patient_Select_Information getPatient_Select_Information() {
            return Patient_Select_Information;
        }

        public void setPatient_Select_Information(Patient_Select_Information Patient_Select_Information) {
            this.Patient_Select_Information = Patient_Select_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private Home_Address_Information Home_Address_Information;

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

        public Home_Address_Information getHome_Address_Information() {
            return Home_Address_Information;
        }

        public void setHome_Address_Information(Home_Address_Information Home_Address_Information) {
            this.Home_Address_Information = Home_Address_Information;
        }

    }

    public static class HealthInsurance_Information {

        private HealthInsurance_Info[] HealthInsurance_Info;

        public HealthInsurance_Info[] getHealthInsurance_Info() {
            return HealthInsurance_Info;
        }

        public void setHealthInsurance_Info(HealthInsurance_Info[] HealthInsurance_Info) {
            this.HealthInsurance_Info = HealthInsurance_Info;
        }

    }

    public static class PublicInsurance_Information {

        private PublicInsurance_Info[] PublicInsurance_Info;

        public PublicInsurance_Info[] getPublicInsurance_Info() {
            return PublicInsurance_Info;
        }

        public void setPublicInsurance_Info(PublicInsurance_Info[] PublicInsurance_Info) {
            this.PublicInsurance_Info = PublicInsurance_Info;
        }

    }

    public static class HealthInsurance_Combination_Information {

        private HealthInsurance_Combination_Info[] HealthInsurance_Combination_Info;

        public HealthInsurance_Combination_Info[] getHealthInsurance_Combination_Info() {
            return HealthInsurance_Combination_Info;
        }

        public void setHealthInsurance_Combination_Info(HealthInsurance_Combination_Info[] HealthInsurance_Combination_Info) {
            this.HealthInsurance_Combination_Info = HealthInsurance_Combination_Info;
        }

    }

    public static class Patient_Message_Information {

        private Patient_Message_Info[] Patient_Message_Info;

        public Patient_Message_Info[] getPatient_Message_Info() {
            return Patient_Message_Info;
        }

        public void setPatient_Message_Info(Patient_Message_Info[] Patient_Message_Info) {
            this.Patient_Message_Info = Patient_Message_Info;
        }

    }

    public static class Patient_Warning_Information {

        private Patient_Warning_Info[] Patient_Warning_Info;

        public Patient_Warning_Info[] getPatient_Warning_Info() {
            return Patient_Warning_Info;
        }

        public void setPatient_Warning_Info(Patient_Warning_Info[] Patient_Warning_Info) {
            this.Patient_Warning_Info = Patient_Warning_Info;
        }

    }

    public static class Patient_Select_Information {

        private String Patient_Select;

        private String Patient_Select_Message;

        public String getPatient_Select() {
            return Patient_Select;
        }

        public void setPatient_Select(String Patient_Select) {
            this.Patient_Select = Patient_Select;
        }

        public String getPatient_Select_Message() {
            return Patient_Select_Message;
        }

        public void setPatient_Select_Message(String Patient_Select_Message) {
            this.Patient_Select_Message = Patient_Select_Message;
        }

    }

    public static class Home_Address_Information {

        private String WholeAddress1;

        private String WholeAddress2;

        public String getWholeAddress1() {
            return WholeAddress1;
        }

        public void setWholeAddress1(String WholeAddress1) {
            this.WholeAddress1 = WholeAddress1;
        }

        public String getWholeAddress2() {
            return WholeAddress2;
        }

        public void setWholeAddress2(String WholeAddress2) {
            this.WholeAddress2 = WholeAddress2;
        }

    }

    public static class HealthInsurance_Info {

        private String InsuranceProvider_Mode;

        private String InsuranceProvider_Id;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private String Certificate_GetDate;

        private String Certificate_CheckDate;

        public String getInsuranceProvider_Mode() {
            return InsuranceProvider_Mode;
        }

        public void setInsuranceProvider_Mode(String InsuranceProvider_Mode) {
            this.InsuranceProvider_Mode = InsuranceProvider_Mode;
        }

        public String getInsuranceProvider_Id() {
            return InsuranceProvider_Id;
        }

        public void setInsuranceProvider_Id(String InsuranceProvider_Id) {
            this.InsuranceProvider_Id = InsuranceProvider_Id;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public String getHealthInsuredPerson_Continuation() {
            return HealthInsuredPerson_Continuation;
        }

        public void setHealthInsuredPerson_Continuation(String HealthInsuredPerson_Continuation) {
            this.HealthInsuredPerson_Continuation = HealthInsuredPerson_Continuation;
        }

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getHealthInsuredPerson_Assistance_Name() {
            return HealthInsuredPerson_Assistance_Name;
        }

        public void setHealthInsuredPerson_Assistance_Name(String HealthInsuredPerson_Assistance_Name) {
            this.HealthInsuredPerson_Assistance_Name = HealthInsuredPerson_Assistance_Name;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

        public String getHealthInsuredPerson_WholeName() {
            return HealthInsuredPerson_WholeName;
        }

        public void setHealthInsuredPerson_WholeName(String HealthInsuredPerson_WholeName) {
            this.HealthInsuredPerson_WholeName = HealthInsuredPerson_WholeName;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

        public String getCertificate_GetDate() {
            return Certificate_GetDate;
        }

        public void setCertificate_GetDate(String Certificate_GetDate) {
            this.Certificate_GetDate = Certificate_GetDate;
        }

        public String getCertificate_CheckDate() {
            return Certificate_CheckDate;
        }

        public void setCertificate_CheckDate(String Certificate_CheckDate) {
            this.Certificate_CheckDate = Certificate_CheckDate;
        }

    }

    public static class PublicInsurance_Info {

        private String PublicInsurance_Mode;

        private String PublicInsurance_Id;

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

        private String Certificate_CheckDate;

        private String Rate_Admission;

        private String Money_Admission;

        private String Rate_Outpatient;

        private String Money_Outpatient;

        public String getPublicInsurance_Mode() {
            return PublicInsurance_Mode;
        }

        public void setPublicInsurance_Mode(String PublicInsurance_Mode) {
            this.PublicInsurance_Mode = PublicInsurance_Mode;
        }

        public String getPublicInsurance_Id() {
            return PublicInsurance_Id;
        }

        public void setPublicInsurance_Id(String PublicInsurance_Id) {
            this.PublicInsurance_Id = PublicInsurance_Id;
        }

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

        public String getCertificate_IssuedDate() {
            return Certificate_IssuedDate;
        }

        public void setCertificate_IssuedDate(String Certificate_IssuedDate) {
            this.Certificate_IssuedDate = Certificate_IssuedDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

        public String getCertificate_CheckDate() {
            return Certificate_CheckDate;
        }

        public void setCertificate_CheckDate(String Certificate_CheckDate) {
            this.Certificate_CheckDate = Certificate_CheckDate;
        }

        public String getRate_Admission() {
            return Rate_Admission;
        }

        public void setRate_Admission(String Rate_Admission) {
            this.Rate_Admission = Rate_Admission;
        }

        public String getMoney_Admission() {
            return Money_Admission;
        }

        public void setMoney_Admission(String Money_Admission) {
            this.Money_Admission = Money_Admission;
        }

        public String getRate_Outpatient() {
            return Rate_Outpatient;
        }

        public void setRate_Outpatient(String Rate_Outpatient) {
            this.Rate_Outpatient = Rate_Outpatient;
        }

        public String getMoney_Outpatient() {
            return Money_Outpatient;
        }

        public void setMoney_Outpatient(String Money_Outpatient) {
            this.Money_Outpatient = Money_Outpatient;
        }

    }

    public static class HealthInsurance_Combination_Info {

        private String Insurance_Combination_Mode;

        private String Insurance_Combination_Number;

        private String Insurance_Combination_Rate_Admission;

        private String Insurance_Combination_Rate_Outpatient;

        private String Insurance_Combination_StartDate;

        private String Insurance_Combination_ExpiredDate;

        /**
         * 保険組合せ保険公費情報
         */
        private String InsuranceProvider_Id;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private PublicInsurance_Info[] PublicInsurance_Info;

        public String getInsurance_Combination_Mode() {
            return Insurance_Combination_Mode;
        }

        public void setInsurance_Combination_Mode(String Insurance_Combination_Mode) {
            this.Insurance_Combination_Mode = Insurance_Combination_Mode;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_Rate_Admission() {
            return Insurance_Combination_Rate_Admission;
        }

        public void setInsurance_Combination_Rate_Admission(String Insurance_Combination_Rate_Admission) {
            this.Insurance_Combination_Rate_Admission = Insurance_Combination_Rate_Admission;
        }

        public String getInsurance_Combination_Rate_Outpatient() {
            return Insurance_Combination_Rate_Outpatient;
        }

        public void setInsurance_Combination_Rate_Outpatient(String Insurance_Combination_Rate_Outpatient) {
            this.Insurance_Combination_Rate_Outpatient = Insurance_Combination_Rate_Outpatient;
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

        public String getInsuranceProvider_Id() {
            return InsuranceProvider_Id;
        }

        public void setInsuranceProvider_Id(String InsuranceProvider_Id) {
            this.InsuranceProvider_Id = InsuranceProvider_Id;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public String getHealthInsuredPerson_Continuation() {
            return HealthInsuredPerson_Continuation;
        }

        public void setHealthInsuredPerson_Continuation(String HealthInsuredPerson_Continuation) {
            this.HealthInsuredPerson_Continuation = HealthInsuredPerson_Continuation;
        }

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getHealthInsuredPerson_Assistance_Name() {
            return HealthInsuredPerson_Assistance_Name;
        }

        public void setHealthInsuredPerson_Assistance_Name(String HealthInsuredPerson_Assistance_Name) {
            this.HealthInsuredPerson_Assistance_Name = HealthInsuredPerson_Assistance_Name;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

        public PublicInsurance_Info[] getPublicInsurance_Info() {
            return PublicInsurance_Info;
        }

        public void setPublicInsurance_Info(PublicInsurance_Info[] PublicInsurance_Info) {
            this.PublicInsurance_Info = PublicInsurance_Info;
        }

    }

    public static class Patient_Message_Info {

        private String Patient_Result;

        private String Patient_Result_Message;

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
        }

    }

    public static class Patient_Warning_Info {

        private String Patient_Warning;

        private String Patient_Warning_Message;

        public String getPatient_Warning() {
            return Patient_Warning;
        }

        public void setPatient_Warning(String Patient_Warning) {
            this.Patient_Warning = Patient_Warning;
        }

        public String getPatient_Warning_Message() {
            return Patient_Warning_Message;
        }

        public void setPatient_Warning_Message(String Patient_Warning_Message) {
            this.Patient_Warning_Message = Patient_Warning_Message;
        }

    }

}
