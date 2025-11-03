package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_disease_allv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patient_disease_allv3req {

    private Patient_disease_allv3req patient_disease_allv3req;

    public Patient_disease_allv3req getPatient_disease_allv3req() {
        return patient_disease_allv3req;
    }

    public void setPatient_disease_allv3req(Patient_disease_allv3req patient_disease_allv3req) {
        this.patient_disease_allv3req = patient_disease_allv3req;
    }

    public static class Patient_disease_allv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Month;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getKarte_Uid() {
            return Karte_Uid;
        }

        public void setKarte_Uid(String Karte_Uid) {
            this.Karte_Uid = Karte_Uid;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getBase_Month() {
            return Base_Month;
        }

        public void setBase_Month(String Base_Month) {
            this.Base_Month = Base_Month;
        }

    }

}
