package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_appointlst2v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_appointlst2v2res {

    private Appointlst2res appointlst2res;

    public Appointlst2res getAppointlst2res() {
        return appointlst2res;
    }

    public void setAppointlst2res(Appointlst2res appointlst2res) {
        this.appointlst2res = appointlst2res;
    }

    public static class Appointlst2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Patient_Information Patient_Information;

        private Appointlst_Information[] Appointlst_Information;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Appointlst_Information[] getAppointlst_Information() {
            return Appointlst_Information;
        }

        public void setAppointlst_Information(Appointlst_Information[] Appointlst_Information) {
            this.Appointlst_Information = Appointlst_Information;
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

    public static class Appointlst_Information {

        private String Appointment_Date;

        private String Appointment_Time;

        private String Medical_Information;

        private String Medical_Information_WholeName;

        private String Department_Code;

        private String Department_WholeName;

        private String Physician_Code;

        private String Physician_WholeName;

        private String Visit_Information;

        private String Appointment_Id;

        private String Appointment_Note;

        public String getAppointment_Date() {
            return Appointment_Date;
        }

        public void setAppointment_Date(String Appointment_Date) {
            this.Appointment_Date = Appointment_Date;
        }

        public String getAppointment_Time() {
            return Appointment_Time;
        }

        public void setAppointment_Time(String Appointment_Time) {
            this.Appointment_Time = Appointment_Time;
        }

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getMedical_Information_WholeName() {
            return Medical_Information_WholeName;
        }

        public void setMedical_Information_WholeName(String Medical_Information_WholeName) {
            this.Medical_Information_WholeName = Medical_Information_WholeName;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_WholeName() {
            return Department_WholeName;
        }

        public void setDepartment_WholeName(String Department_WholeName) {
            this.Department_WholeName = Department_WholeName;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getPhysician_WholeName() {
            return Physician_WholeName;
        }

        public void setPhysician_WholeName(String Physician_WholeName) {
            this.Physician_WholeName = Physician_WholeName;
        }

        public String getVisit_Information() {
            return Visit_Information;
        }

        public void setVisit_Information(String Visit_Information) {
            this.Visit_Information = Visit_Information;
        }

        public String getAppointment_Id() {
            return Appointment_Id;
        }

        public void setAppointment_Id(String Appointment_Id) {
            this.Appointment_Id = Appointment_Id;
        }

        public String getAppointment_Note() {
            return Appointment_Note;
        }

        public void setAppointment_Note(String Appointment_Note) {
            this.Appointment_Note = Appointment_Note;
        }

    }

}
