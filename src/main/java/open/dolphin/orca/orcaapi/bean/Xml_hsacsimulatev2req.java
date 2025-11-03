package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsacsimulatev2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsacsimulatev2req {

    private Hsacsimulatev2req private_objects;

    public Hsacsimulatev2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsacsimulatev2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsacsimulatev2req {

        private String Patient_ID;

        private String Discharge_Date;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(String Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

    }

}
