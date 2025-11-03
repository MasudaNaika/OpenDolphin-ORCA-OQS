package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_appointlstv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_appointlstv2req {

    private Appointlstreq appointlstreq;

    public Appointlstreq getAppointlstreq() {
        return appointlstreq;
    }

    public void setAppointlstreq(Appointlstreq appointlstreq) {
        this.appointlstreq = appointlstreq;
    }

    public static class Appointlstreq {

        private String Appointment_Date;

        private String Medical_Information;

        private String Physician_Code;

        public String getAppointment_Date() {
            return Appointment_Date;
        }

        public void setAppointment_Date(String Appointment_Date) {
            this.Appointment_Date = Appointment_Date;
        }

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

    }

}
