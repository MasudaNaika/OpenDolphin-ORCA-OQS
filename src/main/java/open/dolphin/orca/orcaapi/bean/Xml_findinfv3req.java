package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_findinfv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_findinfv3req {

    private Findinfv3req findinfv3req;

    public Findinfv3req getFindinfv3req() {
        return findinfv3req;
    }

    public void setFindinfv3req(Findinfv3req findinfv3req) {
        this.findinfv3req = findinfv3req;
    }

    public static class Findinfv3req {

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
