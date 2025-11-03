package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_visitptlst02v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_visitptlst02v2res {

    private Visitptlst02res visitptlst02res;

    public Visitptlst02res getVisitptlst02res() {
        return visitptlst02res;
    }

    public void setVisitptlst02res(Visitptlst02res visitptlst02res) {
        this.visitptlst02res = visitptlst02res;
    }

    public static class Visitptlst02res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Visit_Date;

        private String Department_Code;

        private String Department_Name;

        private Visit_List_Information[] Visit_List_Information;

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

        public String getVisit_Date() {
            return Visit_Date;
        }

        public void setVisit_Date(String Visit_Date) {
            this.Visit_Date = Visit_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Name() {
            return Department_Name;
        }

        public void setDepartment_Name(String Department_Name) {
            this.Department_Name = Department_Name;
        }

        public Visit_List_Information[] getVisit_List_Information() {
            return Visit_List_Information;
        }

        public void setVisit_List_Information(Visit_List_Information[] Visit_List_Information) {
            this.Visit_List_Information = Visit_List_Information;
        }

    }

    public static class Visit_List_Information {

        private Patient_Information Patient_Information;

        private String Visit_Calendar;

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public String getVisit_Calendar() {
            return Visit_Calendar;
        }

        public void setVisit_Calendar(String Visit_Calendar) {
            this.Visit_Calendar = Visit_Calendar;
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

}
