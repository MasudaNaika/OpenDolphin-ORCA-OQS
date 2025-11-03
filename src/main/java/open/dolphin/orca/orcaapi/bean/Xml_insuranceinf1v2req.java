package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_insuranceinf1v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_insuranceinf1v2req {

    private Insuranceinfreq insuranceinfreq;

    public Insuranceinfreq getInsuranceinfreq() {
        return insuranceinfreq;
    }

    public void setInsuranceinfreq(Insuranceinfreq insuranceinfreq) {
        this.insuranceinfreq = insuranceinfreq;
    }

    public static class Insuranceinfreq {

        private String Request_Number;

        private String Base_Date;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
