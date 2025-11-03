package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomev3req02.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomev3req02 {

    private Incomev3req incomev3req;

    public Incomev3req getIncomev3req() {
        return incomev3req;
    }

    public void setIncomev3req(Incomev3req incomev3req) {
        this.incomev3req = incomev3req;
    }

    public static class Incomev3req {

        private String Request_Number;

        private String Request_Mode;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        private String InOut;

        private String Invoice_Number;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getRequest_Mode() {
            return Request_Mode;
        }

        public void setRequest_Mode(String Request_Mode) {
            this.Request_Mode = Request_Mode;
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

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

    }

}
