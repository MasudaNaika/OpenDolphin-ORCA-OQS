package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_birthdeliveryv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_birthdeliveryv2req {

    private Birthdeliveryv2req private_objects;

    public Birthdeliveryv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Birthdeliveryv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Birthdeliveryv2req {

        private String Save_Request;

        private String Request_Number;

        private String Patient_ID;

        private String Admission_Date;

        private String Direct_Payment;

        private String Ac_Month;

        private String Ac_Date_Class;

        private String Ac_Class;

        private String Delivery;

        private String Submission_Provider;

        private String Gestation_Period_Passed;

        private String Delivery_Date;

        private String Stillborn_Children;

        private String Children_Born_Number;

        private String Hospital_Stay_Days;

        private String Obstetric_Compensation_System;

        private String Hospital_Money;

        private String Room_Money;

        private String Delivery_Care_Money;

        private String Delivery_Money;

        private String Child_Care_Money;

        private String Examination_Money;

        private String Medical_Treatment_Money;

        private String OCS_Money;

        private String Other_Money;

        private String Copayment_Money;

        private String Remarks;

        private String Insurance_Combination_Number;

        private HealthInsurance_Information HealthInsurance_Information;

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

        public String getDirect_Payment() {
            return Direct_Payment;
        }

        public void setDirect_Payment(String Direct_Payment) {
            this.Direct_Payment = Direct_Payment;
        }

        public String getAc_Month() {
            return Ac_Month;
        }

        public void setAc_Month(String Ac_Month) {
            this.Ac_Month = Ac_Month;
        }

        public String getAc_Date_Class() {
            return Ac_Date_Class;
        }

        public void setAc_Date_Class(String Ac_Date_Class) {
            this.Ac_Date_Class = Ac_Date_Class;
        }

        public String getAc_Class() {
            return Ac_Class;
        }

        public void setAc_Class(String Ac_Class) {
            this.Ac_Class = Ac_Class;
        }

        public String getDelivery() {
            return Delivery;
        }

        public void setDelivery(String Delivery) {
            this.Delivery = Delivery;
        }

        public String getSubmission_Provider() {
            return Submission_Provider;
        }

        public void setSubmission_Provider(String Submission_Provider) {
            this.Submission_Provider = Submission_Provider;
        }

        public String getGestation_Period_Passed() {
            return Gestation_Period_Passed;
        }

        public void setGestation_Period_Passed(String Gestation_Period_Passed) {
            this.Gestation_Period_Passed = Gestation_Period_Passed;
        }

        public String getDelivery_Date() {
            return Delivery_Date;
        }

        public void setDelivery_Date(String Delivery_Date) {
            this.Delivery_Date = Delivery_Date;
        }

        public String getStillborn_Children() {
            return Stillborn_Children;
        }

        public void setStillborn_Children(String Stillborn_Children) {
            this.Stillborn_Children = Stillborn_Children;
        }

        public String getChildren_Born_Number() {
            return Children_Born_Number;
        }

        public void setChildren_Born_Number(String Children_Born_Number) {
            this.Children_Born_Number = Children_Born_Number;
        }

        public String getHospital_Stay_Days() {
            return Hospital_Stay_Days;
        }

        public void setHospital_Stay_Days(String Hospital_Stay_Days) {
            this.Hospital_Stay_Days = Hospital_Stay_Days;
        }

        public String getObstetric_Compensation_System() {
            return Obstetric_Compensation_System;
        }

        public void setObstetric_Compensation_System(String Obstetric_Compensation_System) {
            this.Obstetric_Compensation_System = Obstetric_Compensation_System;
        }

        public String getHospital_Money() {
            return Hospital_Money;
        }

        public void setHospital_Money(String Hospital_Money) {
            this.Hospital_Money = Hospital_Money;
        }

        public String getRoom_Money() {
            return Room_Money;
        }

        public void setRoom_Money(String Room_Money) {
            this.Room_Money = Room_Money;
        }

        public String getDelivery_Care_Money() {
            return Delivery_Care_Money;
        }

        public void setDelivery_Care_Money(String Delivery_Care_Money) {
            this.Delivery_Care_Money = Delivery_Care_Money;
        }

        public String getDelivery_Money() {
            return Delivery_Money;
        }

        public void setDelivery_Money(String Delivery_Money) {
            this.Delivery_Money = Delivery_Money;
        }

        public String getChild_Care_Money() {
            return Child_Care_Money;
        }

        public void setChild_Care_Money(String Child_Care_Money) {
            this.Child_Care_Money = Child_Care_Money;
        }

        public String getExamination_Money() {
            return Examination_Money;
        }

        public void setExamination_Money(String Examination_Money) {
            this.Examination_Money = Examination_Money;
        }

        public String getMedical_Treatment_Money() {
            return Medical_Treatment_Money;
        }

        public void setMedical_Treatment_Money(String Medical_Treatment_Money) {
            this.Medical_Treatment_Money = Medical_Treatment_Money;
        }

        public String getOCS_Money() {
            return OCS_Money;
        }

        public void setOCS_Money(String OCS_Money) {
            this.OCS_Money = OCS_Money;
        }

        public String getOther_Money() {
            return Other_Money;
        }

        public void setOther_Money(String Other_Money) {
            this.Other_Money = Other_Money;
        }

        public String getCopayment_Money() {
            return Copayment_Money;
        }

        public void setCopayment_Money(String Copayment_Money) {
            this.Copayment_Money = Copayment_Money;
        }

        public String getRemarks() {
            return Remarks;
        }

        public void setRemarks(String Remarks) {
            this.Remarks = Remarks;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

    }

    public static class HealthInsurance_Information {

        private String InsuranceProvider_Number;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String RelationToInsuredPerson;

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

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

    }

}
