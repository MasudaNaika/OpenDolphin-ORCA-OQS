package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsconfwardv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsconfwardv2res {

    private Hsconfwardv2res private_objects;

    public Hsconfwardv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsconfwardv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsconfwardv2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Ward_Configuration[] Ward_Configuration;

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

        public Ward_Configuration[] getWard_Configuration() {
            return Ward_Configuration;
        }

        public void setWard_Configuration(Ward_Configuration[] Ward_Configuration) {
            this.Ward_Configuration = Ward_Configuration;
        }

    }

    public static class Ward_Configuration {

        private String Start_Date;

        private String End_Date;

        private Ward_Number Ward_Number;

        private Ward_Name Ward_Name;

        private Ward_Short_Name Ward_Short_Name;

        private Ward_Type Ward_Type;

        private Department_Code Department_Code;

        private Specific_Hospital_Charge Specific_Hospital_Charge;

        private Hospital_Charge Hospital_Charge;

        private Night_Shift_Overtime Night_Shift_Overtime;

        private Additional_Hospital_Charge[] Additional_Hospital_Charge;

        private User_Additional_Hospital_Charge[] User_Additional_Hospital_Charge;

        private Over180days_Hospital_Stay_Charges Over180days_Hospital_Stay_Charges;

        private Room_Number[] Room_Number;

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getEnd_Date() {
            return End_Date;
        }

        public void setEnd_Date(String End_Date) {
            this.End_Date = End_Date;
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

        public Ward_Short_Name getWard_Short_Name() {
            return Ward_Short_Name;
        }

        public void setWard_Short_Name(Ward_Short_Name Ward_Short_Name) {
            this.Ward_Short_Name = Ward_Short_Name;
        }

        public Ward_Type getWard_Type() {
            return Ward_Type;
        }

        public void setWard_Type(Ward_Type Ward_Type) {
            this.Ward_Type = Ward_Type;
        }

        public Department_Code getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(Department_Code Department_Code) {
            this.Department_Code = Department_Code;
        }

        public Specific_Hospital_Charge getSpecific_Hospital_Charge() {
            return Specific_Hospital_Charge;
        }

        public void setSpecific_Hospital_Charge(Specific_Hospital_Charge Specific_Hospital_Charge) {
            this.Specific_Hospital_Charge = Specific_Hospital_Charge;
        }

        public Hospital_Charge getHospital_Charge() {
            return Hospital_Charge;
        }

        public void setHospital_Charge(Hospital_Charge Hospital_Charge) {
            this.Hospital_Charge = Hospital_Charge;
        }

        public Night_Shift_Overtime getNight_Shift_Overtime() {
            return Night_Shift_Overtime;
        }

        public void setNight_Shift_Overtime(Night_Shift_Overtime Night_Shift_Overtime) {
            this.Night_Shift_Overtime = Night_Shift_Overtime;
        }

        public Additional_Hospital_Charge[] getAdditional_Hospital_Charge() {
            return Additional_Hospital_Charge;
        }

        public void setAdditional_Hospital_Charge(Additional_Hospital_Charge[] Additional_Hospital_Charge) {
            this.Additional_Hospital_Charge = Additional_Hospital_Charge;
        }

        public User_Additional_Hospital_Charge[] getUser_Additional_Hospital_Charge() {
            return User_Additional_Hospital_Charge;
        }

        public void setUser_Additional_Hospital_Charge(User_Additional_Hospital_Charge[] User_Additional_Hospital_Charge) {
            this.User_Additional_Hospital_Charge = User_Additional_Hospital_Charge;
        }

        public Over180days_Hospital_Stay_Charges getOver180days_Hospital_Stay_Charges() {
            return Over180days_Hospital_Stay_Charges;
        }

        public void setOver180days_Hospital_Stay_Charges(Over180days_Hospital_Stay_Charges Over180days_Hospital_Stay_Charges) {
            this.Over180days_Hospital_Stay_Charges = Over180days_Hospital_Stay_Charges;
        }

        public Room_Number[] getRoom_Number() {
            return Room_Number;
        }

        public void setRoom_Number(Room_Number[] Room_Number) {
            this.Room_Number = Room_Number;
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

    public static class Ward_Short_Name {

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

    public static class Ward_Type {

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

    public static class Specific_Hospital_Charge {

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

    public static class Night_Shift_Overtime {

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

    public static class User_Additional_Hospital_Charge {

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

    public static class Over180days_Hospital_Stay_Charges {

        private String Label;

        private Calculation_Type Calculation_Type;

        private Consumption_Tax Consumption_Tax;

        private Value_Per_Day Value_Per_Day;

        private Value_Per_Day_Late_Elderly Value_Per_Day_Late_Elderly;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public Calculation_Type getCalculation_Type() {
            return Calculation_Type;
        }

        public void setCalculation_Type(Calculation_Type Calculation_Type) {
            this.Calculation_Type = Calculation_Type;
        }

        public Consumption_Tax getConsumption_Tax() {
            return Consumption_Tax;
        }

        public void setConsumption_Tax(Consumption_Tax Consumption_Tax) {
            this.Consumption_Tax = Consumption_Tax;
        }

        public Value_Per_Day getValue_Per_Day() {
            return Value_Per_Day;
        }

        public void setValue_Per_Day(Value_Per_Day Value_Per_Day) {
            this.Value_Per_Day = Value_Per_Day;
        }

        public Value_Per_Day_Late_Elderly getValue_Per_Day_Late_Elderly() {
            return Value_Per_Day_Late_Elderly;
        }

        public void setValue_Per_Day_Late_Elderly(Value_Per_Day_Late_Elderly Value_Per_Day_Late_Elderly) {
            this.Value_Per_Day_Late_Elderly = Value_Per_Day_Late_Elderly;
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

    public static class Calculation_Type {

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

    public static class Consumption_Tax {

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

    public static class Value_Per_Day {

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

    public static class Value_Per_Day_Late_Elderly {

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

}
