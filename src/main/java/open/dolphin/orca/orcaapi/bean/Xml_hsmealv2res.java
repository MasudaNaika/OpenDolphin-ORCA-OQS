package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsmealv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsmealv2res {

    private Hsmealv2res private_objects;

    public Hsmealv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsmealv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsmealv2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Patient_Information Patient_Information;

        private Admission_Discharge_Date[] Admission_Discharge_Date;

        private String Perform_Month;

        private Monthly_Information[] Monthly_Information;

        private Insurance_Information[] Insurance_Information;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Admission_Discharge_Date[] getAdmission_Discharge_Date() {
            return Admission_Discharge_Date;
        }

        public void setAdmission_Discharge_Date(Admission_Discharge_Date[] Admission_Discharge_Date) {
            this.Admission_Discharge_Date = Admission_Discharge_Date;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public Monthly_Information[] getMonthly_Information() {
            return Monthly_Information;
        }

        public void setMonthly_Information(Monthly_Information[] Monthly_Information) {
            this.Monthly_Information = Monthly_Information;
        }

        public Insurance_Information[] getInsurance_Information() {
            return Insurance_Information;
        }

        public void setInsurance_Information(Insurance_Information[] Insurance_Information) {
            this.Insurance_Information = Insurance_Information;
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

    public static class Admission_Discharge_Date {

        private String Admission_Date;

        private String Discharge_Date;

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

    }

    public static class Monthly_Information {

        private String Perform_Date;

        private Department_Code Department_Code;

        private Ward_Number Ward_Number;

        private Ward_Name Ward_Name;

        private Room_Number Room_Number;

        private String Insurance_Combination_Number;

        private Patient_Status Patient_Status;

        private Morning_Meal Morning_Meal;

        private Lunch_Meal Lunch_Meal;

        private Evening_Meal Evening_Meal;

        private Room_Charge Room_Charge;

        private Hospital_Charge_Information Hospital_Charge_Information;

        private Additional_Hospital_Charge[] Additional_Hospital_Charge;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public Department_Code getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(Department_Code Department_Code) {
            this.Department_Code = Department_Code;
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

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public Patient_Status getPatient_Status() {
            return Patient_Status;
        }

        public void setPatient_Status(Patient_Status Patient_Status) {
            this.Patient_Status = Patient_Status;
        }

        public Morning_Meal getMorning_Meal() {
            return Morning_Meal;
        }

        public void setMorning_Meal(Morning_Meal Morning_Meal) {
            this.Morning_Meal = Morning_Meal;
        }

        public Lunch_Meal getLunch_Meal() {
            return Lunch_Meal;
        }

        public void setLunch_Meal(Lunch_Meal Lunch_Meal) {
            this.Lunch_Meal = Lunch_Meal;
        }

        public Evening_Meal getEvening_Meal() {
            return Evening_Meal;
        }

        public void setEvening_Meal(Evening_Meal Evening_Meal) {
            this.Evening_Meal = Evening_Meal;
        }

        public Room_Charge getRoom_Charge() {
            return Room_Charge;
        }

        public void setRoom_Charge(Room_Charge Room_Charge) {
            this.Room_Charge = Room_Charge;
        }

        public Hospital_Charge_Information getHospital_Charge_Information() {
            return Hospital_Charge_Information;
        }

        public void setHospital_Charge_Information(Hospital_Charge_Information Hospital_Charge_Information) {
            this.Hospital_Charge_Information = Hospital_Charge_Information;
        }

        public Additional_Hospital_Charge[] getAdditional_Hospital_Charge() {
            return Additional_Hospital_Charge;
        }

        public void setAdditional_Hospital_Charge(Additional_Hospital_Charge[] Additional_Hospital_Charge) {
            this.Additional_Hospital_Charge = Additional_Hospital_Charge;
        }

    }

    public static class Insurance_Information {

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

    public static class Patient_Status {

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

    public static class Morning_Meal {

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

    public static class Lunch_Meal {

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

    public static class Evening_Meal {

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

    public static class Hospital_Charge_Information {

        private String Label;

        private Hospital_Charge[] Hospital_Charge;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public Hospital_Charge[] getHospital_Charge() {
            return Hospital_Charge;
        }

        public void setHospital_Charge(Hospital_Charge[] Hospital_Charge) {
            this.Hospital_Charge = Hospital_Charge;
        }

    }

    public static class Additional_Hospital_Charge {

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

        private String Data;

        private String Name;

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
