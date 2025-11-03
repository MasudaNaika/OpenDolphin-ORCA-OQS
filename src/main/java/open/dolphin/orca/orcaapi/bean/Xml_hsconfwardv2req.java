package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsconfwardv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsconfwardv2req {

    private Hsconfwardv2req private_objects;

    public Hsconfwardv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsconfwardv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsconfwardv2req {

        private String Request_Number;

        private String Base_Date;

        private String Ward_Number;

        private String Room_Number;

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

        public String getWard_Number() {
            return Ward_Number;
        }

        public void setWard_Number(String Ward_Number) {
            this.Ward_Number = Ward_Number;
        }

        public String getRoom_Number() {
            return Room_Number;
        }

        public void setRoom_Number(String Room_Number) {
            this.Room_Number = Room_Number;
        }

    }

}
