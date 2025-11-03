package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req2.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req2 {

    private Patientmodv3req2 patientmodv3req2;

    public Patientmodv3req2 getPatientmodv3req2() {
        return patientmodv3req2;
    }

    public void setPatientmodv3req2(Patientmodv3req2 patientmodv3req2) {
        this.patientmodv3req2 = patientmodv3req2;
    }

    public static class Patientmodv3req2 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String Select_Answer;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 保険情報
         */
        private HealthInsurance_Information HealthInsurance_Information;

        /**
         * 公費情報
         */
        private PublicInsurance_Information PublicInsurance_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public String getSelect_Answer() {
            return Select_Answer;
        }

        public void setSelect_Answer(String Select_Answer) {
            this.Select_Answer = Select_Answer;
        }

        public String getContinue_Mode() {
            return Continue_Mode;
        }

        public void setContinue_Mode(String Continue_Mode) {
            this.Continue_Mode = Continue_Mode;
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

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private String Certificate_GetDate;

        private String Certificate_CheckDate;

        private String Rate_Class;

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

        public String getRate_Class() {
            return Rate_Class;
        }

        public void setRate_Class(String Rate_Class) {
            this.Rate_Class = Rate_Class;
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

    }

}
