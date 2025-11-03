package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsconfbasev2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsconfbasev2res {

    private Hsconfbasev2res private_objects;

    public Hsconfbasev2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsconfbasev2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsconfbasev2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Meal_Cost_Class Meal_Cost_Class;

        private Evaluation_Nutrition_Administration Evaluation_Nutrition_Administration;

        private Consumption_Tax_Room_Charge Consumption_Tax_Room_Charge;

        private Insufficient_Doctors Insufficient_Doctors;

        private Constant_Overhead Constant_Overhead;

        private Additional_Hospital_Charge[] Additional_Hospital_Charge;

        private Over180days_Default Over180days_Default;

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

        public Meal_Cost_Class getMeal_Cost_Class() {
            return Meal_Cost_Class;
        }

        public void setMeal_Cost_Class(Meal_Cost_Class Meal_Cost_Class) {
            this.Meal_Cost_Class = Meal_Cost_Class;
        }

        public Evaluation_Nutrition_Administration getEvaluation_Nutrition_Administration() {
            return Evaluation_Nutrition_Administration;
        }

        public void setEvaluation_Nutrition_Administration(Evaluation_Nutrition_Administration Evaluation_Nutrition_Administration) {
            this.Evaluation_Nutrition_Administration = Evaluation_Nutrition_Administration;
        }

        public Consumption_Tax_Room_Charge getConsumption_Tax_Room_Charge() {
            return Consumption_Tax_Room_Charge;
        }

        public void setConsumption_Tax_Room_Charge(Consumption_Tax_Room_Charge Consumption_Tax_Room_Charge) {
            this.Consumption_Tax_Room_Charge = Consumption_Tax_Room_Charge;
        }

        public Insufficient_Doctors getInsufficient_Doctors() {
            return Insufficient_Doctors;
        }

        public void setInsufficient_Doctors(Insufficient_Doctors Insufficient_Doctors) {
            this.Insufficient_Doctors = Insufficient_Doctors;
        }

        public Constant_Overhead getConstant_Overhead() {
            return Constant_Overhead;
        }

        public void setConstant_Overhead(Constant_Overhead Constant_Overhead) {
            this.Constant_Overhead = Constant_Overhead;
        }

        public Additional_Hospital_Charge[] getAdditional_Hospital_Charge() {
            return Additional_Hospital_Charge;
        }

        public void setAdditional_Hospital_Charge(Additional_Hospital_Charge[] Additional_Hospital_Charge) {
            this.Additional_Hospital_Charge = Additional_Hospital_Charge;
        }

        public Over180days_Default getOver180days_Default() {
            return Over180days_Default;
        }

        public void setOver180days_Default(Over180days_Default Over180days_Default) {
            this.Over180days_Default = Over180days_Default;
        }

    }

    public static class Meal_Cost_Class {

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

    public static class Evaluation_Nutrition_Administration {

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

    public static class Consumption_Tax_Room_Charge {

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

    public static class Insufficient_Doctors {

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

    public static class Constant_Overhead {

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

    public static class Over180days_Default {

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
