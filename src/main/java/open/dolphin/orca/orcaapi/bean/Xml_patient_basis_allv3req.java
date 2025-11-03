package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_basis_allv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patient_basis_allv3req {

    private Patient_basis_allv3req patient_basis_allv3req;

    public Patient_basis_allv3req getPatient_basis_allv3req() {
        return patient_basis_allv3req;
    }

    public void setPatient_basis_allv3req(Patient_basis_allv3req patient_basis_allv3req) {
        this.patient_basis_allv3req = patient_basis_allv3req;
    }

    public static class Patient_basis_allv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Request_Mode;

        private String Start_Date;

        private String End_Date;

        private String Base_Date;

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

        public String getRequest_Mode() {
            return Request_Mode;
        }

        public void setRequest_Mode(String Request_Mode) {
            this.Request_Mode = Request_Mode;
        }

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getEnd_Date() {
            return End_Date;
        }

        public void setEnd_Date(String End_Date) {
            this.End_Date = End_Date;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
