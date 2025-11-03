package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst8v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst8v2req {

    private Patientlst8req patientlst8req;

    public Patientlst8req getPatientlst8req() {
        return patientlst8req;
    }

    public void setPatientlst8req(Patientlst8req patientlst8req) {
        this.patientlst8req = patientlst8req;
    }

    public static class Patientlst8req {

        private String Request_Number;

        private String Patient_ID;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

    }

}
