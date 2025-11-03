package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinedruggetv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_onlinedruggetv2req {

    private Onlinedruggetreq onlinedruggetreq;

    public Onlinedruggetreq getOnlinedruggetreq() {
        return onlinedruggetreq;
    }

    public void setOnlinedruggetreq(Onlinedruggetreq onlinedruggetreq) {
        this.onlinedruggetreq = onlinedruggetreq;
    }

    public static class Onlinedruggetreq {

        private String Request_Number;

        private String Patient_ID;

        private String MeTrMonth;

        private String InOut;

        /**
         * 医療機関・薬局コード(2022/7 追加)
         */
        private String MeTrDiHCd;

        /**
         * 処方箋発行医療機関コード(2022/7 追加)
         */
        private String PrlsHCd;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getMeTrMonth() {
            return MeTrMonth;
        }

        public void setMeTrMonth(String MeTrMonth) {
            this.MeTrMonth = MeTrMonth;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getMeTrDiHCd() {
            return MeTrDiHCd;
        }

        public void setMeTrDiHCd(String MeTrDiHCd) {
            this.MeTrDiHCd = MeTrDiHCd;
        }

        public String getPrlsHCd() {
            return PrlsHCd;
        }

        public void setPrlsHCd(String PrlsHCd) {
            this.PrlsHCd = PrlsHCd;
        }

    }

}
