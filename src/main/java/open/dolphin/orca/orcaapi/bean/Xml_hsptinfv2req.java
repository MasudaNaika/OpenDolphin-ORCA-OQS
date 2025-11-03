package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptinfv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsptinfv2req {

    private Hsptinfv2req private_objects;

    public Hsptinfv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptinfv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptinfv2req {

        private String Patient_ID;

        private String Admission_Date;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

    }

}
