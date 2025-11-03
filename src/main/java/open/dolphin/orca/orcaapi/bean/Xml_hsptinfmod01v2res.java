package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptinfmod01v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsptinfmod01v2res {

    private Hsptinfmod01v2res private_objects;

    public Hsptinfmod01v2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptinfmod01v2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptinfmod01v2res {

        private String Information_Date;

        private String Information_Time;

        private Api_Results[] Api_Results;

        private Request_Number Request_Number;

        private Patient_Information Patient_Information;

        private Hospital_Stay_Infomation Hospital_Stay_Infomation;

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

        public Hospital_Stay_Infomation getHospital_Stay_Infomation() {
            return Hospital_Stay_Infomation;
        }

        public void setHospital_Stay_Infomation(Hospital_Stay_Infomation Hospital_Stay_Infomation) {
            this.Hospital_Stay_Infomation = Hospital_Stay_Infomation;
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

    public static class Hospital_Stay_Infomation {

        private String History_Number;

        private Creation_Type Creation_Type;

        private String Admission_Date;

        private String Last_Update_Date;

        private Ward_Number Ward_Number;

        private Ward_Name Ward_Name;

        private Room_Number Room_Number;

        private Department_Code Department_Code;

        private Doctor[] Doctor;

        private HealthInsurance_Information HealthInsurance_Information;

        private String First_Admission_Date;

        private Moving_From_Nursing Moving_From_Nursing;

        private Room_Charge Room_Charge;

        private Over_180days_Hospital_Stay Over_180days_Hospital_Stay;

        private Hospital_Charge Hospital_Charge;

        private Last_Hospital_Charge Last_Hospital_Charge;

        private Editing_Hospital_Charge Editing_Hospital_Charge;

        private Delivery Delivery;

        private Direct_Payment Direct_Payment;

        private Recurring_Billing Recurring_Billing;

        private Search_Function Search_Function;

        public String getHistory_Number() {
            return History_Number;
        }

        public void setHistory_Number(String History_Number) {
            this.History_Number = History_Number;
        }

        public Creation_Type getCreation_Type() {
            return Creation_Type;
        }

        public void setCreation_Type(Creation_Type Creation_Type) {
            this.Creation_Type = Creation_Type;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getLast_Update_Date() {
            return Last_Update_Date;
        }

        public void setLast_Update_Date(String Last_Update_Date) {
            this.Last_Update_Date = Last_Update_Date;
        }

        public Ward_Number getWard_Number() {
            return Ward_Number;
        }

        public void setWard_Number(Ward_Number Ward_Number) {
            this.Ward_Number = Ward_Number;
        }

        public Ward_Name getWard_Name() {
            return Ward_Name;
        }

        public void setWard_Name(Ward_Name Ward_Name) {
            this.Ward_Name = Ward_Name;
        }

        public Room_Number getRoom_Number() {
            return Room_Number;
        }

        public void setRoom_Number(Room_Number Room_Number) {
            this.Room_Number = Room_Number;
        }

        public Department_Code getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(Department_Code Department_Code) {
            this.Department_Code = Department_Code;
        }

        public Doctor[] getDoctor() {
            return Doctor;
        }

        public void setDoctor(Doctor[] Doctor) {
            this.Doctor = Doctor;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public String getFirst_Admission_Date() {
            return First_Admission_Date;
        }

        public void setFirst_Admission_Date(String First_Admission_Date) {
            this.First_Admission_Date = First_Admission_Date;
        }

        public Moving_From_Nursing getMoving_From_Nursing() {
            return Moving_From_Nursing;
        }

        public void setMoving_From_Nursing(Moving_From_Nursing Moving_From_Nursing) {
            this.Moving_From_Nursing = Moving_From_Nursing;
        }

        public Room_Charge getRoom_Charge() {
            return Room_Charge;
        }

        public void setRoom_Charge(Room_Charge Room_Charge) {
            this.Room_Charge = Room_Charge;
        }

        public Over_180days_Hospital_Stay getOver_180days_Hospital_Stay() {
            return Over_180days_Hospital_Stay;
        }

        public void setOver_180days_Hospital_Stay(Over_180days_Hospital_Stay Over_180days_Hospital_Stay) {
            this.Over_180days_Hospital_Stay = Over_180days_Hospital_Stay;
        }

        public Hospital_Charge getHospital_Charge() {
            return Hospital_Charge;
        }

        public void setHospital_Charge(Hospital_Charge Hospital_Charge) {
            this.Hospital_Charge = Hospital_Charge;
        }

        public Last_Hospital_Charge getLast_Hospital_Charge() {
            return Last_Hospital_Charge;
        }

        public void setLast_Hospital_Charge(Last_Hospital_Charge Last_Hospital_Charge) {
            this.Last_Hospital_Charge = Last_Hospital_Charge;
        }

        public Editing_Hospital_Charge getEditing_Hospital_Charge() {
            return Editing_Hospital_Charge;
        }

        public void setEditing_Hospital_Charge(Editing_Hospital_Charge Editing_Hospital_Charge) {
            this.Editing_Hospital_Charge = Editing_Hospital_Charge;
        }

        public Delivery getDelivery() {
            return Delivery;
        }

        public void setDelivery(Delivery Delivery) {
            this.Delivery = Delivery;
        }

        public Direct_Payment getDirect_Payment() {
            return Direct_Payment;
        }

        public void setDirect_Payment(Direct_Payment Direct_Payment) {
            this.Direct_Payment = Direct_Payment;
        }

        public Recurring_Billing getRecurring_Billing() {
            return Recurring_Billing;
        }

        public void setRecurring_Billing(Recurring_Billing Recurring_Billing) {
            this.Recurring_Billing = Recurring_Billing;
        }

        public Search_Function getSearch_Function() {
            return Search_Function;
        }

        public void setSearch_Function(Search_Function Search_Function) {
            this.Search_Function = Search_Function;
        }

    }

    public static class Creation_Type {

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

    public static class Ward_Number {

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

    public static class Ward_Name {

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

    public static class Room_Number {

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

    public static class Department_Code {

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

    public static class Doctor {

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

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Moving_From_Nursing {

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

    public static class Room_Charge {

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

    public static class Over_180days_Hospital_Stay {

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

    public static class Hospital_Charge {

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

    public static class Last_Hospital_Charge {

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

    public static class Editing_Hospital_Charge {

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

    public static class Recurring_Billing {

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

    public static class Search_Function {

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
