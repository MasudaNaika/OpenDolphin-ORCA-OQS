package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_medical_allv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patient_medical_allv3req {

    private Patient_medical_allv3req patient_medical_allv3req;

    public Patient_medical_allv3req getPatient_medical_allv3req() {
        return patient_medical_allv3req;
    }

    public void setPatient_medical_allv3req(Patient_medical_allv3req patient_medical_allv3req) {
        this.patient_medical_allv3req = patient_medical_allv3req;
    }

    public static class Patient_medical_allv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String InOut;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

    }

}
