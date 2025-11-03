package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsmealv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsmealv2req {

    private Hsmealv2req private_objects;

    public Hsmealv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsmealv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsmealv2req {

        private String Patient_ID;

        private String Perform_Month;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

    }

}
