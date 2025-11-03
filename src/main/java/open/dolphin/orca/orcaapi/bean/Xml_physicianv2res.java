package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_physicianv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_physicianv2res {

    private Physicianres physicianres;

    public Physicianres getPhysicianres() {
        return physicianres;
    }

    public void setPhysicianres(Physicianres physicianres) {
        this.physicianres = physicianres;
    }

    public static class Physicianres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Physician_Information[] Physician_Information;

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

        public Physician_Information[] getPhysician_Information() {
            return Physician_Information;
        }

        public void setPhysician_Information(Physician_Information[] Physician_Information) {
            this.Physician_Information = Physician_Information;
        }

    }

    public static class Physician_Information {

        private String Code;

        private String WholeName;

        private String WholeName_inKana;

        private String Physician_Permission_Id;

        private String Drug_Permission_Id;

        private String Department_Code1;

        private String Department_Code2;

        private String Department_Code3;

        private String Department_Code4;

        private String Department_Code5;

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

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getPhysician_Permission_Id() {
            return Physician_Permission_Id;
        }

        public void setPhysician_Permission_Id(String Physician_Permission_Id) {
            this.Physician_Permission_Id = Physician_Permission_Id;
        }

        public String getDrug_Permission_Id() {
            return Drug_Permission_Id;
        }

        public void setDrug_Permission_Id(String Drug_Permission_Id) {
            this.Drug_Permission_Id = Drug_Permission_Id;
        }

        public String getDepartment_Code1() {
            return Department_Code1;
        }

        public void setDepartment_Code1(String Department_Code1) {
            this.Department_Code1 = Department_Code1;
        }

        public String getDepartment_Code2() {
            return Department_Code2;
        }

        public void setDepartment_Code2(String Department_Code2) {
            this.Department_Code2 = Department_Code2;
        }

        public String getDepartment_Code3() {
            return Department_Code3;
        }

        public void setDepartment_Code3(String Department_Code3) {
            this.Department_Code3 = Department_Code3;
        }

        public String getDepartment_Code4() {
            return Department_Code4;
        }

        public void setDepartment_Code4(String Department_Code4) {
            this.Department_Code4 = Department_Code4;
        }

        public String getDepartment_Code5() {
            return Department_Code5;
        }

        public void setDepartment_Code5(String Department_Code5) {
            this.Department_Code5 = Department_Code5;
        }

    }

}
