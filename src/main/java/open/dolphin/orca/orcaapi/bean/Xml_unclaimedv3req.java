package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_unclaimedv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_unclaimedv3req {

    private Unclaimedv3req unclaimedv3req;

    public Unclaimedv3req getUnclaimedv3req() {
        return unclaimedv3req;
    }

    public void setUnclaimedv3req(Unclaimedv3req unclaimedv3req) {
        this.unclaimedv3req = unclaimedv3req;
    }

    public static class Unclaimedv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Perform_Month;

        private String InOut;

        private Unclaimed_Patient_Information[] Unclaimed_Patient_Information;

        private Claimed_Patient_Information[] Claimed_Patient_Information;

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

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public Unclaimed_Patient_Information[] getUnclaimed_Patient_Information() {
            return Unclaimed_Patient_Information;
        }

        public void setUnclaimed_Patient_Information(Unclaimed_Patient_Information[] Unclaimed_Patient_Information) {
            this.Unclaimed_Patient_Information = Unclaimed_Patient_Information;
        }

        public Claimed_Patient_Information[] getClaimed_Patient_Information() {
            return Claimed_Patient_Information;
        }

        public void setClaimed_Patient_Information(Claimed_Patient_Information[] Claimed_Patient_Information) {
            this.Claimed_Patient_Information = Claimed_Patient_Information;
        }

    }

    public static class Unclaimed_Patient_Information {

        private String Patient_ID;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

    }

    public static class Claimed_Patient_Information {

        private String Patient_ID;

        private String Patient_Perform_Month;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPatient_Perform_Month() {
            return Patient_Perform_Month;
        }

        public void setPatient_Perform_Month(String Patient_Perform_Month) {
            this.Patient_Perform_Month = Patient_Perform_Month;
        }

    }

}
