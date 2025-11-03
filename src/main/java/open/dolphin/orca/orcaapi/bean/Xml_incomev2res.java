package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomev2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomev2res {

    private Incomeres incomeres;

    public Incomeres getIncomeres() {
        return incomeres;
    }

    public void setIncomeres(Incomeres incomeres) {
        this.incomeres = incomeres;
    }

    public static class Incomeres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Income_Information[] income_Information;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Income_Information[] getIncome_Information() {
            return income_Information;
        }

        public void setIncome_Information(Income_Information[] income_Information) {
            this.income_Information = income_Information;
        }

    }

    public static class Income_Information {

        private String Ic_Code;

        private String Ic_Code_Name;

        private String Ic_Code_Abbreviation_Name;

        private String Ic_Code_Class;

        private String Ic_Condition;

        private String Ic_Discharge_Condition;

        private String Ic_Recurring_Billing_Condition;

        public String getIc_Code() {
            return Ic_Code;
        }

        public void setIc_Code(String Ic_Code) {
            this.Ic_Code = Ic_Code;
        }

        public String getIc_Code_Name() {
            return Ic_Code_Name;
        }

        public void setIc_Code_Name(String Ic_Code_Name) {
            this.Ic_Code_Name = Ic_Code_Name;
        }

        public String getIc_Code_Abbreviation_Name() {
            return Ic_Code_Abbreviation_Name;
        }

        public void setIc_Code_Abbreviation_Name(String Ic_Code_Abbreviation_Name) {
            this.Ic_Code_Abbreviation_Name = Ic_Code_Abbreviation_Name;
        }

        public String getIc_Code_Class() {
            return Ic_Code_Class;
        }

        public void setIc_Code_Class(String Ic_Code_Class) {
            this.Ic_Code_Class = Ic_Code_Class;
        }

        public String getIc_Condition() {
            return Ic_Condition;
        }

        public void setIc_Condition(String Ic_Condition) {
            this.Ic_Condition = Ic_Condition;
        }

        public String getIc_Discharge_Condition() {
            return Ic_Discharge_Condition;
        }

        public void setIc_Discharge_Condition(String Ic_Discharge_Condition) {
            this.Ic_Discharge_Condition = Ic_Discharge_Condition;
        }

        public String getIc_Recurring_Billing_Condition() {
            return Ic_Recurring_Billing_Condition;
        }

        public void setIc_Recurring_Billing_Condition(String Ic_Recurring_Billing_Condition) {
            this.Ic_Recurring_Billing_Condition = Ic_Recurring_Billing_Condition;
        }

    }

}
