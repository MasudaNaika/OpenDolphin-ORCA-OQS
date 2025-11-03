package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_findinfv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_findinfv3res {

    private Findinfv3res findinfv3res;

    public Findinfv3res getFindinfv3res() {
        return findinfv3res;
    }

    public void setFindinfv3res(Findinfv3res findinfv3res) {
        this.findinfv3res = findinfv3res;
    }

    public static class Findinfv3res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Request_Number;

        private Patient_Information Patient_Information;

        private HealthInsurance_Information HealthInsurance_Information;

        private PublicInsurance_Information PublicInsurance_Information;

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

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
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

        private Condition1_Code_Information[] Condition1_Code_Information;

        private Condition2_Code_Information[] Condition2_Code_Information;

        private Condition3_Code_Information[] Condition3_Code_Information;

        private Discount_Reason_Code_Information[] Discount_Reason_Code_Information;

        private Special_Report_Code_Information[] Special_Report_Code_Information;

        public Condition1_Code_Information[] getCondition1_Code_Information() {
            return Condition1_Code_Information;
        }

        public void setCondition1_Code_Information(Condition1_Code_Information[] Condition1_Code_Information) {
            this.Condition1_Code_Information = Condition1_Code_Information;
        }

        public Condition2_Code_Information[] getCondition2_Code_Information() {
            return Condition2_Code_Information;
        }

        public void setCondition2_Code_Information(Condition2_Code_Information[] Condition2_Code_Information) {
            this.Condition2_Code_Information = Condition2_Code_Information;
        }

        public Condition3_Code_Information[] getCondition3_Code_Information() {
            return Condition3_Code_Information;
        }

        public void setCondition3_Code_Information(Condition3_Code_Information[] Condition3_Code_Information) {
            this.Condition3_Code_Information = Condition3_Code_Information;
        }

        public Discount_Reason_Code_Information[] getDiscount_Reason_Code_Information() {
            return Discount_Reason_Code_Information;
        }

        public void setDiscount_Reason_Code_Information(Discount_Reason_Code_Information[] Discount_Reason_Code_Information) {
            this.Discount_Reason_Code_Information = Discount_Reason_Code_Information;
        }

        public Special_Report_Code_Information[] getSpecial_Report_Code_Information() {
            return Special_Report_Code_Information;
        }

        public void setSpecial_Report_Code_Information(Special_Report_Code_Information[] Special_Report_Code_Information) {
            this.Special_Report_Code_Information = Special_Report_Code_Information;
        }

    }

    public static class HealthInsurance_Information {

        private InsuranceProvider_Class_Information[] InsuranceProvider_Class_Information;

        public InsuranceProvider_Class_Information[] getInsuranceProvider_Class_Information() {
            return InsuranceProvider_Class_Information;
        }

        public void setInsuranceProvider_Class_Information(InsuranceProvider_Class_Information[] InsuranceProvider_Class_Information) {
            this.InsuranceProvider_Class_Information = InsuranceProvider_Class_Information;
        }

    }

    public static class PublicInsurance_Information {

        private PublicInsurance_Class_Information[] PublicInsurance_Class_Information;

        public PublicInsurance_Class_Information[] getPublicInsurance_Class_Information() {
            return PublicInsurance_Class_Information;
        }

        public void setPublicInsurance_Class_Information(PublicInsurance_Class_Information[] PublicInsurance_Class_Information) {
            this.PublicInsurance_Class_Information = PublicInsurance_Class_Information;
        }

    }

    public static class Condition1_Code_Information {

        private String Condition1_Code;

        private String Condition1_Code_Name;

        public String getCondition1_Code() {
            return Condition1_Code;
        }

        public void setCondition1_Code(String Condition1_Code) {
            this.Condition1_Code = Condition1_Code;
        }

        public String getCondition1_Code_Name() {
            return Condition1_Code_Name;
        }

        public void setCondition1_Code_Name(String Condition1_Code_Name) {
            this.Condition1_Code_Name = Condition1_Code_Name;
        }

    }

    public static class Condition2_Code_Information {

        private String Condition2_Code;

        private String Condition2_Code_Name;

        public String getCondition2_Code() {
            return Condition2_Code;
        }

        public void setCondition2_Code(String Condition2_Code) {
            this.Condition2_Code = Condition2_Code;
        }

        public String getCondition2_Code_Name() {
            return Condition2_Code_Name;
        }

        public void setCondition2_Code_Name(String Condition2_Code_Name) {
            this.Condition2_Code_Name = Condition2_Code_Name;
        }

    }

    public static class Condition3_Code_Information {

        private String Condition3_Code;

        private String Condition3_Code_Name;

        public String getCondition3_Code() {
            return Condition3_Code;
        }

        public void setCondition3_Code(String Condition3_Code) {
            this.Condition3_Code = Condition3_Code;
        }

        public String getCondition3_Code_Name() {
            return Condition3_Code_Name;
        }

        public void setCondition3_Code_Name(String Condition3_Code_Name) {
            this.Condition3_Code_Name = Condition3_Code_Name;
        }

    }

    public static class Discount_Reason_Code_Information {

        private String Discount_Reason_Code;

        private String Discount_Reason_Code_Name;

        public String getDiscount_Reason_Code() {
            return Discount_Reason_Code;
        }

        public void setDiscount_Reason_Code(String Discount_Reason_Code) {
            this.Discount_Reason_Code = Discount_Reason_Code;
        }

        public String getDiscount_Reason_Code_Name() {
            return Discount_Reason_Code_Name;
        }

        public void setDiscount_Reason_Code_Name(String Discount_Reason_Code_Name) {
            this.Discount_Reason_Code_Name = Discount_Reason_Code_Name;
        }

    }

    public static class Special_Report_Code_Information {

        private String Special_Report_Code;

        private String Special_Report_Code_Name;

        public String getSpecial_Report_Code() {
            return Special_Report_Code;
        }

        public void setSpecial_Report_Code(String Special_Report_Code) {
            this.Special_Report_Code = Special_Report_Code;
        }

        public String getSpecial_Report_Code_Name() {
            return Special_Report_Code_Name;
        }

        public void setSpecial_Report_Code_Name(String Special_Report_Code_Name) {
            this.Special_Report_Code_Name = Special_Report_Code_Name;
        }

    }

    public static class InsuranceProvider_Class_Information {

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Class_Name;

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_Class_Name() {
            return InsuranceProvider_Class_Name;
        }

        public void setInsuranceProvider_Class_Name(String InsuranceProvider_Class_Name) {
            this.InsuranceProvider_Class_Name = InsuranceProvider_Class_Name;
        }

    }

    public static class PublicInsurance_Class_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Class_Name;

        private String PublicInsurance_Class_Restraction;

        public String getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String getPublicInsurance_Class_Name() {
            return PublicInsurance_Class_Name;
        }

        public void setPublicInsurance_Class_Name(String PublicInsurance_Class_Name) {
            this.PublicInsurance_Class_Name = PublicInsurance_Class_Name;
        }

        public String getPublicInsurance_Class_Restraction() {
            return PublicInsurance_Class_Restraction;
        }

        public void setPublicInsurance_Class_Restraction(String PublicInsurance_Class_Restraction) {
            this.PublicInsurance_Class_Restraction = PublicInsurance_Class_Restraction;
        }

    }

}
