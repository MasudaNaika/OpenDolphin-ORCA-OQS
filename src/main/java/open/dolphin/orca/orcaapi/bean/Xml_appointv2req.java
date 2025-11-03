package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_appointv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_appointv2req {

    private Appointreq appointreq;

    public Appointreq getAppointreq() {
        return appointreq;
    }

    public void setAppointreq(Appointreq appointreq) {
        this.appointreq = appointreq;
    }

    public static class Appointreq {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String Appointment_Date;

        private String Appointment_Time;

        private String Appointment_Id;

        private String Department_Code;

        private String Physician_Code;

        private String Medical_Information;

        private String Appointment_Information;

        private String Appointment_Note;

        private String Duplicate_Mode;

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

        public String getAppointment_Id() {
            return Appointment_Id;
        }

        public void setAppointment_Id(String Appointment_Id) {
            this.Appointment_Id = Appointment_Id;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getAppointment_Information() {
            return Appointment_Information;
        }

        public void setAppointment_Information(String Appointment_Information) {
            this.Appointment_Information = Appointment_Information;
        }

        public String getAppointment_Note() {
            return Appointment_Note;
        }

        public void setAppointment_Note(String Appointment_Note) {
            this.Appointment_Note = Appointment_Note;
        }

        public String getDuplicate_Mode() {
            return Duplicate_Mode;
        }

        public void setDuplicate_Mode(String Duplicate_Mode) {
            this.Duplicate_Mode = Duplicate_Mode;
        }

    }

}
