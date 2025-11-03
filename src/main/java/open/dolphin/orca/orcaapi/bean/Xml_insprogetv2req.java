package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_insprogetv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_insprogetv2req {

    private Insprogetreq insprogetreq;

    public Insprogetreq getInsprogetreq() {
        return insprogetreq;
    }

    public void setInsprogetreq(Insprogetreq insprogetreq) {
        this.insprogetreq = insprogetreq;
    }

    public static class Insprogetreq {

        private String InsuranceProvider_Number;

        private String Insurance_Number;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsurance_Number() {
            return Insurance_Number;
        }

        public void setInsurance_Number(String Insurance_Number) {
            this.Insurance_Number = Insurance_Number;
        }

    }

}
