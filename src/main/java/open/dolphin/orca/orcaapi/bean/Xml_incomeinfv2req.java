package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomeinfv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_incomeinfv2req {

    private Incomeinfv2req private_objects;

    public Incomeinfv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Incomeinfv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Incomeinfv2req {

        private String Patient_ID;

        private String Perform_Date;

        private String Perform_Month;

        private String Perform_Year;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getPerform_Year() {
            return Perform_Year;
        }

        public void setPerform_Year(String Perform_Year) {
            this.Perform_Year = Perform_Year;
        }

    }

}
