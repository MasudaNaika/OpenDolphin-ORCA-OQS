package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req1.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req1 {

    private Medicalv3req1 medicalv3req1;

    public Medicalv3req1 getMedicalv3req1() {
        return medicalv3req1;
    }

    public void setMedicalv3req1(Medicalv3req1 medicalv3req1) {
        this.medicalv3req1 = medicalv3req1;
    }

    public static class Medicalv3req1 {

        private String Request_Number;

        private String Karte_Uid;

        private String Base_Date;

        private String Patient_ID;

        private String Perform_Date;

        private String Perform_Time;

        private String Orca_Uid;

        /**
         * 処理区分
         */
        private String Patient_Mode;

        private Diagnosis_Information Diagnosis_Information;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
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

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getPatient_Mode() {
            return Patient_Mode;
        }

        public void setPatient_Mode(String Patient_Mode) {
            this.Patient_Mode = Patient_Mode;
        }

        public Diagnosis_Information getDiagnosis_Information() {
            return Diagnosis_Information;
        }

        public void setDiagnosis_Information(Diagnosis_Information Diagnosis_Information) {
            this.Diagnosis_Information = Diagnosis_Information;
        }

    }

    public static class Diagnosis_Information {

        private String Department_Code;

        private String Physician_Code;

        private HealthInsurance_Information HealthInsurance_Information;

        private Medical_Information Medical_Information;

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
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

    public static class Medical_Information {

        private String OffTime;

        private String Doctors_Fee;

        /**
         * 院内院外区分
         */
        private String Outside_Class;

        private String Medical_Class;

        private String Medical_Class_Name;

        private Medication_Info Medication_Info;

        public String getOffTime() {
            return OffTime;
        }

        public void setOffTime(String OffTime) {
            this.OffTime = OffTime;
        }

        public String getDoctors_Fee() {
            return Doctors_Fee;
        }

        public void setDoctors_Fee(String Doctors_Fee) {
            this.Doctors_Fee = Doctors_Fee;
        }

        public String getOutside_Class() {
            return Outside_Class;
        }

        public void setOutside_Class(String Outside_Class) {
            this.Outside_Class = Outside_Class;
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

        public Medication_Info getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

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

    public static class Medication_Info {

        private String Medication_Code;

        private String Medication_Name;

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

    }

}
