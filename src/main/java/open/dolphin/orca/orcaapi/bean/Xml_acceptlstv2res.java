package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_acceptlstv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_acceptlstv2res {

    private Acceptlstres acceptlstres;

    public Acceptlstres getAcceptlstres() {
        return acceptlstres;
    }

    public void setAcceptlstres(Acceptlstres acceptlstres) {
        this.acceptlstres = acceptlstres;
    }

    public static class Acceptlstres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Acceptance_Date;

        private Acceptlst_Information[] Acceptlst_Information;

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

        public String getAcceptance_Date() {
            return Acceptance_Date;
        }

        public void setAcceptance_Date(String Acceptance_Date) {
            this.Acceptance_Date = Acceptance_Date;
        }

        public Acceptlst_Information[] getAcceptlst_Information() {
            return Acceptlst_Information;
        }

        public void setAcceptlst_Information(Acceptlst_Information[] Acceptlst_Information) {
            this.Acceptlst_Information = Acceptlst_Information;
        }

    }

    public static class Acceptlst_Information {

        private String Acceptance_Time;

        private String Acceptance_Id;

        private String Department_Code;

        private String Department_WholeName;

        private String Physician_Code;

        private String Physician_WholeName;

        private String Medical_Information;

        private String Claim_Infometion;

        private String Account_Time;

        private String Appointment_Time;

        private String Appointment_Id;

        private Patient_Information Patient_Information;

        private HealthInsurance_Information HealthInsurance_Information;

        /**
         * メモ登録区分
         */
        private Patient_Memo_Information Patient_Memo_Information;

        /**
         * 画面受付順情報
         */
        private Display_Order Display_Order;

        public String getAcceptance_Time() {
            return Acceptance_Time;
        }

        public void setAcceptance_Time(String Acceptance_Time) {
            this.Acceptance_Time = Acceptance_Time;
        }

        public String getAcceptance_Id() {
            return Acceptance_Id;
        }

        public void setAcceptance_Id(String Acceptance_Id) {
            this.Acceptance_Id = Acceptance_Id;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_WholeName() {
            return Department_WholeName;
        }

        public void setDepartment_WholeName(String Department_WholeName) {
            this.Department_WholeName = Department_WholeName;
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

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getClaim_Infometion() {
            return Claim_Infometion;
        }

        public void setClaim_Infometion(String Claim_Infometion) {
            this.Claim_Infometion = Claim_Infometion;
        }

        public String getAccount_Time() {
            return Account_Time;
        }

        public void setAccount_Time(String Account_Time) {
            this.Account_Time = Account_Time;
        }

        public String getAppointment_Time() {
            return Appointment_Time;
        }

        public void setAppointment_Time(String Appointment_Time) {
            this.Appointment_Time = Appointment_Time;
        }

        public String getAppointment_Id() {
            return Appointment_Id;
        }

        public void setAppointment_Id(String Appointment_Id) {
            this.Appointment_Id = Appointment_Id;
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

        public Patient_Memo_Information getPatient_Memo_Information() {
            return Patient_Memo_Information;
        }

        public void setPatient_Memo_Information(Patient_Memo_Information Patient_Memo_Information) {
            this.Patient_Memo_Information = Patient_Memo_Information;
        }

        public Display_Order getDisplay_Order() {
            return Display_Order;
        }

        public void setDisplay_Order(Display_Order Display_Order) {
            this.Display_Order = Display_Order;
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

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        /**
         * 保険組合せ非表示区分
         */
        private String Insurance_Nondisplay;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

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

        public String getInsurance_Nondisplay() {
            return Insurance_Nondisplay;
        }

        public void setInsurance_Nondisplay(String Insurance_Nondisplay) {
            this.Insurance_Nondisplay = Insurance_Nondisplay;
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

    public static class Patient_Memo_Information {

        private String Patient_Memo_Department_00;

        private String Patient_Memo_Department;

        public String getPatient_Memo_Department_00() {
            return Patient_Memo_Department_00;
        }

        public void setPatient_Memo_Department_00(String Patient_Memo_Department_00) {
            this.Patient_Memo_Department_00 = Patient_Memo_Department_00;
        }

        public String getPatient_Memo_Department() {
            return Patient_Memo_Department;
        }

        public void setPatient_Memo_Department(String Patient_Memo_Department) {
            this.Patient_Memo_Department = Patient_Memo_Department;
        }

    }

    public static class Display_Order {

        private String Display_Order_Number;

        private String Display_Order_Mark;

        public String getDisplay_Order_Number() {
            return Display_Order_Number;
        }

        public void setDisplay_Order_Number(String Display_Order_Number) {
            this.Display_Order_Number = Display_Order_Number;
        }

        public String getDisplay_Order_Mark() {
            return Display_Order_Mark;
        }

        public void setDisplay_Order_Mark(String Display_Order_Mark) {
            this.Display_Order_Mark = Display_Order_Mark;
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

}
