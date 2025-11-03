package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_birthdeliveryv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_birthdeliveryv2res {

    private Birthdeliveryv2res private_objects;

    public Birthdeliveryv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Birthdeliveryv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Birthdeliveryv2res {

        private String Information_Date;

        private String Information_Time;

        private Api_Results[] Api_Results;

        private Request_Number Request_Number;

        private Patient_Information Patient_Information;

        private Birth_Delivery_Infomation Birth_Delivery_Infomation;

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

        public Api_Results[] getApi_Results() {
            return Api_Results;
        }

        public void setApi_Results(Api_Results[] Api_Results) {
            this.Api_Results = Api_Results;
        }

        public Request_Number getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(Request_Number Request_Number) {
            this.Request_Number = Request_Number;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Birth_Delivery_Infomation getBirth_Delivery_Infomation() {
            return Birth_Delivery_Infomation;
        }

        public void setBirth_Delivery_Infomation(Birth_Delivery_Infomation Birth_Delivery_Infomation) {
            this.Birth_Delivery_Infomation = Birth_Delivery_Infomation;
        }

    }

    public static class Api_Results {

        private String Api_Result;

        private String Api_Result_Message;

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

    }

    public static class Request_Number {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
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

    public static class Birth_Delivery_Infomation {

        private String History_Number;

        private String Admission_Date;

        private String Discharge_Date;

        private Direct_Payment Direct_Payment;

        private Ac_Month Ac_Month;

        private Ac_Date_Class Ac_Date_Class;

        private Ac_Class Ac_Class;

        private Delivery Delivery;

        private Submission_Provider Submission_Provider;

        private Gestation_Period_Passed Gestation_Period_Passed;

        private Delivery_Date Delivery_Date;

        private Stillborn_Children Stillborn_Children;

        private Children_Born_Number Children_Born_Number;

        private Hospital_Stay_Days Hospital_Stay_Days;

        private Obstetric_Compensation_System Obstetric_Compensation_System;

        private Hospital_Money Hospital_Money;

        private Room_Money Room_Money;

        private Delivery_Care_Money Delivery_Care_Money;

        private Delivery_Money Delivery_Money;

        private Child_Care_Money Child_Care_Money;

        private Examination_Money Examination_Money;

        private Medical_Treatment_Money Medical_Treatment_Money;

        private OCS_Money OCS_Money;

        private Other_Money Other_Money;

        private Copayment_Money Copayment_Money;

        private Ac_Money Ac_Money;

        private Agency_Receipt Agency_Receipt;

        private Remarks Remarks;

        private HealthInsurance_Information HealthInsurance_Information;

        public String getHistory_Number() {
            return History_Number;
        }

        public void setHistory_Number(String History_Number) {
            this.History_Number = History_Number;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(String Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

        public Direct_Payment getDirect_Payment() {
            return Direct_Payment;
        }

        public void setDirect_Payment(Direct_Payment Direct_Payment) {
            this.Direct_Payment = Direct_Payment;
        }

        public Ac_Month getAc_Month() {
            return Ac_Month;
        }

        public void setAc_Month(Ac_Month Ac_Month) {
            this.Ac_Month = Ac_Month;
        }

        public Ac_Date_Class getAc_Date_Class() {
            return Ac_Date_Class;
        }

        public void setAc_Date_Class(Ac_Date_Class Ac_Date_Class) {
            this.Ac_Date_Class = Ac_Date_Class;
        }

        public Ac_Class getAc_Class() {
            return Ac_Class;
        }

        public void setAc_Class(Ac_Class Ac_Class) {
            this.Ac_Class = Ac_Class;
        }

        public Delivery getDelivery() {
            return Delivery;
        }

        public void setDelivery(Delivery Delivery) {
            this.Delivery = Delivery;
        }

        public Submission_Provider getSubmission_Provider() {
            return Submission_Provider;
        }

        public void setSubmission_Provider(Submission_Provider Submission_Provider) {
            this.Submission_Provider = Submission_Provider;
        }

        public Gestation_Period_Passed getGestation_Period_Passed() {
            return Gestation_Period_Passed;
        }

        public void setGestation_Period_Passed(Gestation_Period_Passed Gestation_Period_Passed) {
            this.Gestation_Period_Passed = Gestation_Period_Passed;
        }

        public Delivery_Date getDelivery_Date() {
            return Delivery_Date;
        }

        public void setDelivery_Date(Delivery_Date Delivery_Date) {
            this.Delivery_Date = Delivery_Date;
        }

        public Stillborn_Children getStillborn_Children() {
            return Stillborn_Children;
        }

        public void setStillborn_Children(Stillborn_Children Stillborn_Children) {
            this.Stillborn_Children = Stillborn_Children;
        }

        public Children_Born_Number getChildren_Born_Number() {
            return Children_Born_Number;
        }

        public void setChildren_Born_Number(Children_Born_Number Children_Born_Number) {
            this.Children_Born_Number = Children_Born_Number;
        }

        public Hospital_Stay_Days getHospital_Stay_Days() {
            return Hospital_Stay_Days;
        }

        public void setHospital_Stay_Days(Hospital_Stay_Days Hospital_Stay_Days) {
            this.Hospital_Stay_Days = Hospital_Stay_Days;
        }

        public Obstetric_Compensation_System getObstetric_Compensation_System() {
            return Obstetric_Compensation_System;
        }

        public void setObstetric_Compensation_System(Obstetric_Compensation_System Obstetric_Compensation_System) {
            this.Obstetric_Compensation_System = Obstetric_Compensation_System;
        }

        public Hospital_Money getHospital_Money() {
            return Hospital_Money;
        }

        public void setHospital_Money(Hospital_Money Hospital_Money) {
            this.Hospital_Money = Hospital_Money;
        }

        public Room_Money getRoom_Money() {
            return Room_Money;
        }

        public void setRoom_Money(Room_Money Room_Money) {
            this.Room_Money = Room_Money;
        }

        public Delivery_Care_Money getDelivery_Care_Money() {
            return Delivery_Care_Money;
        }

        public void setDelivery_Care_Money(Delivery_Care_Money Delivery_Care_Money) {
            this.Delivery_Care_Money = Delivery_Care_Money;
        }

        public Delivery_Money getDelivery_Money() {
            return Delivery_Money;
        }

        public void setDelivery_Money(Delivery_Money Delivery_Money) {
            this.Delivery_Money = Delivery_Money;
        }

        public Child_Care_Money getChild_Care_Money() {
            return Child_Care_Money;
        }

        public void setChild_Care_Money(Child_Care_Money Child_Care_Money) {
            this.Child_Care_Money = Child_Care_Money;
        }

        public Examination_Money getExamination_Money() {
            return Examination_Money;
        }

        public void setExamination_Money(Examination_Money Examination_Money) {
            this.Examination_Money = Examination_Money;
        }

        public Medical_Treatment_Money getMedical_Treatment_Money() {
            return Medical_Treatment_Money;
        }

        public void setMedical_Treatment_Money(Medical_Treatment_Money Medical_Treatment_Money) {
            this.Medical_Treatment_Money = Medical_Treatment_Money;
        }

        public OCS_Money getOCS_Money() {
            return OCS_Money;
        }

        public void setOCS_Money(OCS_Money OCS_Money) {
            this.OCS_Money = OCS_Money;
        }

        public Other_Money getOther_Money() {
            return Other_Money;
        }

        public void setOther_Money(Other_Money Other_Money) {
            this.Other_Money = Other_Money;
        }

        public Copayment_Money getCopayment_Money() {
            return Copayment_Money;
        }

        public void setCopayment_Money(Copayment_Money Copayment_Money) {
            this.Copayment_Money = Copayment_Money;
        }

        public Ac_Money getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(Ac_Money Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public Agency_Receipt getAgency_Receipt() {
            return Agency_Receipt;
        }

        public void setAgency_Receipt(Agency_Receipt Agency_Receipt) {
            this.Agency_Receipt = Agency_Receipt;
        }

        public Remarks getRemarks() {
            return Remarks;
        }

        public void setRemarks(Remarks Remarks) {
            this.Remarks = Remarks;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

    }

    public static class Direct_Payment {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Ac_Month {

        private String Label;

        private String Data;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

    }

    public static class Ac_Date_Class {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Ac_Class {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Delivery {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Submission_Provider {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Gestation_Period_Passed {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Delivery_Date {

        private String Label;

        private String Data;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

    }

    public static class Stillborn_Children {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Children_Born_Number {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Hospital_Stay_Days {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Obstetric_Compensation_System {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Hospital_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Room_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Delivery_Care_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Delivery_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Child_Care_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Examination_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Medical_Treatment_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class OCS_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Other_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Copayment_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Ac_Money {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Agency_Receipt {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Remarks {

        private String Label;

        private String Data;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

    }

    public static class HealthInsurance_Information {

        private String InsuranceProvider_Number;

        private String InsuranceProvider_Name;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String RelationToInsuredPerson;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_Name() {
            return InsuranceProvider_Name;
        }

        public void setInsuranceProvider_Name(String InsuranceProvider_Name) {
            this.InsuranceProvider_Name = InsuranceProvider_Name;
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
