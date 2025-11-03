package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptinfmodv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsptinfmodv2req {

    private Hsptinfmodv2req private_objects;

    public Hsptinfmodv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptinfmodv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptinfmodv2req {

        private String Save_Request;

        private String Request_Number;

        private String Force_Update;

        private String Patient_ID;

        private String Admission_Date;

        private String Update_Date;

        private String Discharge_Date;

        private String Discharge_Reason;

        private String Ward_Number;

        private String Room_Number;

        private String Room_Charge;

        private String Over180days_Hospital_Stay;

        private String Department_Code;

        private String Last_Admission_Date;

        private String From_Nursing_Care;

        private String[] Doctor_Code;

        private HealthInsurance_Information HealthInsurance_Information;

        private String Hospital_Charge_Auto_Set;

        private String Hospital_Charge;

        private String Hospital_Charge_NotApplicable;

        private String Editing_Hospital_Charge;

        private String Delivery;

        private String Direct_Payment;

        private String[] Additional_Hospital_Charge;

        private String Recurring_Billing;

        private String Search_Function;

        public String getSave_Request() {
            return Save_Request;
        }

        public void setSave_Request(String Save_Request) {
            this.Save_Request = Save_Request;
        }

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getForce_Update() {
            return Force_Update;
        }

        public void setForce_Update(String Force_Update) {
            this.Force_Update = Force_Update;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getUpdate_Date() {
            return Update_Date;
        }

        public void setUpdate_Date(String Update_Date) {
            this.Update_Date = Update_Date;
        }

        public String getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(String Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

        public String getDischarge_Reason() {
            return Discharge_Reason;
        }

        public void setDischarge_Reason(String Discharge_Reason) {
            this.Discharge_Reason = Discharge_Reason;
        }

        public String getWard_Number() {
            return Ward_Number;
        }

        public void setWard_Number(String Ward_Number) {
            this.Ward_Number = Ward_Number;
        }

        public String getRoom_Number() {
            return Room_Number;
        }

        public void setRoom_Number(String Room_Number) {
            this.Room_Number = Room_Number;
        }

        public String getRoom_Charge() {
            return Room_Charge;
        }

        public void setRoom_Charge(String Room_Charge) {
            this.Room_Charge = Room_Charge;
        }

        public String getOver180days_Hospital_Stay() {
            return Over180days_Hospital_Stay;
        }

        public void setOver180days_Hospital_Stay(String Over180days_Hospital_Stay) {
            this.Over180days_Hospital_Stay = Over180days_Hospital_Stay;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getLast_Admission_Date() {
            return Last_Admission_Date;
        }

        public void setLast_Admission_Date(String Last_Admission_Date) {
            this.Last_Admission_Date = Last_Admission_Date;
        }

        public String getFrom_Nursing_Care() {
            return From_Nursing_Care;
        }

        public void setFrom_Nursing_Care(String From_Nursing_Care) {
            this.From_Nursing_Care = From_Nursing_Care;
        }

        public String[] getDoctor_Code() {
            return Doctor_Code;
        }

        public void setDoctor_Code(String[] Doctor_Code) {
            this.Doctor_Code = Doctor_Code;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public String getHospital_Charge_Auto_Set() {
            return Hospital_Charge_Auto_Set;
        }

        public void setHospital_Charge_Auto_Set(String Hospital_Charge_Auto_Set) {
            this.Hospital_Charge_Auto_Set = Hospital_Charge_Auto_Set;
        }

        public String getHospital_Charge() {
            return Hospital_Charge;
        }

        public void setHospital_Charge(String Hospital_Charge) {
            this.Hospital_Charge = Hospital_Charge;
        }

        public String getHospital_Charge_NotApplicable() {
            return Hospital_Charge_NotApplicable;
        }

        public void setHospital_Charge_NotApplicable(String Hospital_Charge_NotApplicable) {
            this.Hospital_Charge_NotApplicable = Hospital_Charge_NotApplicable;
        }

        public String getEditing_Hospital_Charge() {
            return Editing_Hospital_Charge;
        }

        public void setEditing_Hospital_Charge(String Editing_Hospital_Charge) {
            this.Editing_Hospital_Charge = Editing_Hospital_Charge;
        }

        public String getDelivery() {
            return Delivery;
        }

        public void setDelivery(String Delivery) {
            this.Delivery = Delivery;
        }

        public String getDirect_Payment() {
            return Direct_Payment;
        }

        public void setDirect_Payment(String Direct_Payment) {
            this.Direct_Payment = Direct_Payment;
        }

        public String[] getAdditional_Hospital_Charge() {
            return Additional_Hospital_Charge;
        }

        public void setAdditional_Hospital_Charge(String[] Additional_Hospital_Charge) {
            this.Additional_Hospital_Charge = Additional_Hospital_Charge;
        }

        public String getRecurring_Billing() {
            return Recurring_Billing;
        }

        public void setRecurring_Billing(String Recurring_Billing) {
            this.Recurring_Billing = Recurring_Billing;
        }

        public String getSearch_Function() {
            return Search_Function;
        }

        public void setSearch_Function(String Search_Function) {
            this.Search_Function = Search_Function;
        }

    }

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number_Temporary_Set;

        private String Insurance_Combination_Number;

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

        public String getInsurance_Combination_Number_Temporary_Set() {
            return Insurance_Combination_Number_Temporary_Set;
        }

        public void setInsurance_Combination_Number_Temporary_Set(String Insurance_Combination_Number_Temporary_Set) {
            this.Insurance_Combination_Number_Temporary_Set = Insurance_Combination_Number_Temporary_Set;
        }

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

}
