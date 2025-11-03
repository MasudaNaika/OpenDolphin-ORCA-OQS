package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst2v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst2v2req {

    private Patientlst2req patientlst2req;

    public Patientlst2req getPatientlst2req() {
        return patientlst2req;
    }

    public void setPatientlst2req(Patientlst2req patientlst2req) {
        this.patientlst2req = patientlst2req;
    }

    public static class Patientlst2req {

        private Patient_ID_Information[] Patient_ID_Information;

        public Patient_ID_Information[] getPatient_ID_Information() {
            return Patient_ID_Information;
        }

        public void setPatient_ID_Information(Patient_ID_Information[] Patient_ID_Information) {
            this.Patient_ID_Information = Patient_ID_Information;
        }

    }

    public static class Patient_ID_Information {

        private String Patient_ID;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

    }

}
