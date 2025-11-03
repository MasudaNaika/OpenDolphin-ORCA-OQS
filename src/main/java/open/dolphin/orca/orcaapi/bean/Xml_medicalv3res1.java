package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res1.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res1 {

    private Medicalv3res1 medicalv3res1;

    public Medicalv3res1 getMedicalv3res1() {
        return medicalv3res1;
    }

    public void setMedicalv3res1(Medicalv3res1 medicalv3res1) {
        this.medicalv3res1 = medicalv3res1;
    }

    public static class Medicalv3res1 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Perform_Date;

        private String Perform_Time;

        /**
         * 中途データ存在有無を格納
         */
        private String Temp_Medical_Flag;

        /**
         * 受診有無
         */
        private String Visit_History;

        /**
         * 複数返却あり
         */
        private String Medical_Select_Flag;

        /**
         * 最終来院日
         */
        private String Last_Date;

        private String Department_Code;

        private String Department_Name;

        private String Physician_Code;

        private String Physician_WholeName;

        /**
         * 受診内容
         */
        private Medical_In_Information Medical_In_Information;

        private Patient_Information Patient_Information;

        private String Medical_OffTime;

        private Medical_Information[] Medical_Information;

        private Medical_Message_Information Medical_Message_Information;

        /**
         * 中途診療内容
         */
        private Temp_Medical_Information Temp_Medical_Information;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Time() {
            return Perform_Time;
        }

        public void setPerform_Time(String Perform_Time) {
            this.Perform_Time = Perform_Time;
        }

        public String getTemp_Medical_Flag() {
            return Temp_Medical_Flag;
        }

        public void setTemp_Medical_Flag(String Temp_Medical_Flag) {
            this.Temp_Medical_Flag = Temp_Medical_Flag;
        }

        public String getVisit_History() {
            return Visit_History;
        }

        public void setVisit_History(String Visit_History) {
            this.Visit_History = Visit_History;
        }

        public String getMedical_Select_Flag() {
            return Medical_Select_Flag;
        }

        public void setMedical_Select_Flag(String Medical_Select_Flag) {
            this.Medical_Select_Flag = Medical_Select_Flag;
        }

        public String getLast_Date() {
            return Last_Date;
        }

        public void setLast_Date(String Last_Date) {
            this.Last_Date = Last_Date;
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

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getPhysician_WholeName() {
            return Physician_WholeName;
        }

        public void setPhysician_WholeName(String Physician_WholeName) {
            this.Physician_WholeName = Physician_WholeName;
        }

        public Medical_In_Information getMedical_In_Information() {
            return Medical_In_Information;
        }

        public void setMedical_In_Information(Medical_In_Information Medical_In_Information) {
            this.Medical_In_Information = Medical_In_Information;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public String getMedical_OffTime() {
            return Medical_OffTime;
        }

        public void setMedical_OffTime(String Medical_OffTime) {
            this.Medical_OffTime = Medical_OffTime;
        }

        public Medical_Information[] getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information[] Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Medical_Message_Information getMedical_Message_Information() {
            return Medical_Message_Information;
        }

        public void setMedical_Message_Information(Medical_Message_Information Medical_Message_Information) {
            this.Medical_Message_Information = Medical_Message_Information;
        }

        public Temp_Medical_Information getTemp_Medical_Information() {
            return Temp_Medical_Information;
        }

        public void setTemp_Medical_Information(Temp_Medical_Information Temp_Medical_Information) {
            this.Temp_Medical_Information = Temp_Medical_Information;
        }

    }

    public static class Medical_In_Information {

        private String Medical_In_Class;

        private String Medical_In_Class_Name;

        private String Medication_In_Code;

        private String Medication_In_Name;

        public String getMedical_In_Class() {
            return Medical_In_Class;
        }

        public void setMedical_In_Class(String Medical_In_Class) {
            this.Medical_In_Class = Medical_In_Class;
        }

        public String getMedical_In_Class_Name() {
            return Medical_In_Class_Name;
        }

        public void setMedical_In_Class_Name(String Medical_In_Class_Name) {
            this.Medical_In_Class_Name = Medical_In_Class_Name;
        }

        public String getMedication_In_Code() {
            return Medication_In_Code;
        }

        public void setMedication_In_Code(String Medication_In_Code) {
            this.Medication_In_Code = Medication_In_Code;
        }

        public String getMedication_In_Name() {
            return Medication_In_Name;
        }

        public void setMedication_In_Name(String Medication_In_Name) {
            this.Medication_In_Name = Medication_In_Name;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private HealthInsurance_Information HealthInsurance_Information;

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

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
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

    public static class Medical_Message_Information {

        private String Medical_Result;

        private String Medical_Result_Message;

        private Medical_Warning_Info[] Medical_Warning_Info;

        public String getMedical_Result() {
            return Medical_Result;
        }

        public void setMedical_Result(String Medical_Result) {
            this.Medical_Result = Medical_Result;
        }

        public String getMedical_Result_Message() {
            return Medical_Result_Message;
        }

        public void setMedical_Result_Message(String Medical_Result_Message) {
            this.Medical_Result_Message = Medical_Result_Message;
        }

        public Medical_Warning_Info[] getMedical_Warning_Info() {
            return Medical_Warning_Info;
        }

        public void setMedical_Warning_Info(Medical_Warning_Info[] Medical_Warning_Info) {
            this.Medical_Warning_Info = Medical_Warning_Info;
        }

    }

    public static class Temp_Medical_Information {

        private Temp_Medical_Info[] Temp_Medical_Info;

        public Temp_Medical_Info[] getTemp_Medical_Info() {
            return Temp_Medical_Info;
        }

        public void setTemp_Medical_Info(Temp_Medical_Info[] Temp_Medical_Info) {
            this.Temp_Medical_Info = Temp_Medical_Info;
        }

    }

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        /**
         * 枝番
         */
        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private PublicInsurance_Information[] PublicInsurance_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Rate_Admission;

        private String Money_Admission;

        private String Rate_Outpatient;

        private String Money_Outpatient;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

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

    }

    public static class Medical_Info {

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private Medication_Info[] Medication_Info;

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

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medication_Info {

        private String Medication_Code;

        private String Medication_Name;

        private String Medication_Number;

        private String Medication_Money;

        private Medication_Input_Info[] Medication_Input_Info;

        private String Medication_Continue;

        private String Medication_Internal_Kinds;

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

        public String getMedication_Money() {
            return Medication_Money;
        }

        public void setMedication_Money(String Medication_Money) {
            this.Medication_Money = Medication_Money;
        }

        public Medication_Input_Info[] getMedication_Input_Info() {
            return Medication_Input_Info;
        }

        public void setMedication_Input_Info(Medication_Input_Info[] Medication_Input_Info) {
            this.Medication_Input_Info = Medication_Input_Info;
        }

        public String getMedication_Continue() {
            return Medication_Continue;
        }

        public void setMedication_Continue(String Medication_Continue) {
            this.Medication_Continue = Medication_Continue;
        }

        public String getMedication_Internal_Kinds() {
            return Medication_Internal_Kinds;
        }

        public void setMedication_Internal_Kinds(String Medication_Internal_Kinds) {
            this.Medication_Internal_Kinds = Medication_Internal_Kinds;
        }

        public String getMedication_Auto_Addition() {
            return Medication_Auto_Addition;
        }

        public void setMedication_Auto_Addition(String Medication_Auto_Addition) {
            this.Medication_Auto_Addition = Medication_Auto_Addition;
        }

    }

    public static class Medical_Warning_Info {

        private String Medical_Warning;

        private String Medical_Warning2;

        private String Medical_Warning_Message;

        private String Medical_Warning_Message2;

        private String Medical_Warning_Code;

        public String getMedical_Warning() {
            return Medical_Warning;
        }

        public void setMedical_Warning(String Medical_Warning) {
            this.Medical_Warning = Medical_Warning;
        }

        public String getMedical_Warning2() {
            return Medical_Warning2;
        }

        public void setMedical_Warning2(String Medical_Warning2) {
            this.Medical_Warning2 = Medical_Warning2;
        }

        public String getMedical_Warning_Message() {
            return Medical_Warning_Message;
        }

        public void setMedical_Warning_Message(String Medical_Warning_Message) {
            this.Medical_Warning_Message = Medical_Warning_Message;
        }

        public String getMedical_Warning_Message2() {
            return Medical_Warning_Message2;
        }

        public void setMedical_Warning_Message2(String Medical_Warning_Message2) {
            this.Medical_Warning_Message2 = Medical_Warning_Message2;
        }

        public String getMedical_Warning_Code() {
            return Medical_Warning_Code;
        }

        public void setMedical_Warning_Code(String Medical_Warning_Code) {
            this.Medical_Warning_Code = Medical_Warning_Code;
        }

    }

    public static class Temp_Medical_Info {

        private String Medical_Class_Code;

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private Medication_Info[] Medication_Info;

        public String getMedical_Class_Code() {
            return Medical_Class_Code;
        }

        public void setMedical_Class_Code(String Medical_Class_Code) {
            this.Medical_Class_Code = Medical_Class_Code;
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

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medication_Input_Info {

        private String Medication_Input_Code;

        public String getMedication_Input_Code() {
            return Medication_Input_Code;
        }

        public void setMedication_Input_Code(String Medication_Input_Code) {
            this.Medication_Input_Code = Medication_Input_Code;
        }

    }

}
