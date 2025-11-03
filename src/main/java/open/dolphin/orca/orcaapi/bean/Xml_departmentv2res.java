package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_departmentv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_departmentv2res {

    private Departmentres departmentres;

    public Departmentres getDepartmentres() {
        return departmentres;
    }

    public void setDepartmentres(Departmentres departmentres) {
        this.departmentres = departmentres;
    }

    public static class Departmentres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Department_Information[] Department_Information;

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

        public Department_Information[] getDepartment_Information() {
            return Department_Information;
        }

        public void setDepartment_Information(Department_Information[] Department_Information) {
            this.Department_Information = Department_Information;
        }

    }

    public static class Department_Information {

        private String Code;

        private String WholeName;

        private String Name1;

        private String Name2;

        private String Name3;

        private String Receipt_Code;

        public String getCode() {
            return Code;
        }

        public void setCode(String Code) {
            this.Code = Code;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getName1() {
            return Name1;
        }

        public void setName1(String Name1) {
            this.Name1 = Name1;
        }

        public String getName2() {
            return Name2;
        }

        public void setName2(String Name2) {
            this.Name2 = Name2;
        }

        public String getName3() {
            return Name3;
        }

        public void setName3(String Name3) {
            this.Name3 = Name3;
        }

        public String getReceipt_Code() {
            return Receipt_Code;
        }

        public void setReceipt_Code(String Receipt_Code) {
            this.Receipt_Code = Receipt_Code;
        }

    }

}
