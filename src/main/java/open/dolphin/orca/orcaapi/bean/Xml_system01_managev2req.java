package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_system01_managev2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_system01_managev2req {

    private System01_managereq system01_managereq;

    public System01_managereq getSystem01_managereq() {
        return system01_managereq;
    }

    public void setSystem01_managereq(System01_managereq system01_managereq) {
        this.system01_managereq = system01_managereq;
    }

    public static class System01_managereq {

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
