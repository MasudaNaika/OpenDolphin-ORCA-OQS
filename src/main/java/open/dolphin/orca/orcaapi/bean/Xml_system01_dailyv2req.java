package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_system01_dailyv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_system01_dailyv2req {

    private System01_dailyreq system01_dailyreq;

    public System01_dailyreq getSystem01_dailyreq() {
        return system01_dailyreq;
    }

    public void setSystem01_dailyreq(System01_dailyreq system01_dailyreq) {
        this.system01_dailyreq = system01_dailyreq;
    }

    public static class System01_dailyreq {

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
