package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_onlinespecgetv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_onlinespecgetv2req {

    private Onlinespecgetreq onlinespecgetreq;

    public Onlinespecgetreq getOnlinespecgetreq() {
        return onlinespecgetreq;
    }

    public void setOnlinespecgetreq(Onlinespecgetreq onlinespecgetreq) {
        this.onlinespecgetreq = onlinespecgetreq;
    }

    public static class Onlinespecgetreq {

        private String Request_Number;

        private String Patient_ID;

        private String EffectiveTime;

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

        public String getEffectiveTime() {
            return EffectiveTime;
        }

        public void setEffectiveTime(String EffectiveTime) {
            this.EffectiveTime = EffectiveTime;
        }

    }

}
