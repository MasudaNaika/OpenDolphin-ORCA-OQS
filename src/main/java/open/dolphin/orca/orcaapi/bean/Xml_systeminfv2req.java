package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_systeminfv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_systeminfv2req {

    private Systeminfv2req private_objects;

    public Systeminfv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Systeminfv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Systeminfv2req {

        private String Request_Date;

        private String Request_Time;

        public String getRequest_Date() {
            return Request_Date;
        }

        public void setRequest_Date(String Request_Date) {
            this.Request_Date = Request_Date;
        }

        public String getRequest_Time() {
            return Request_Time;
        }

        public void setRequest_Time(String Request_Time) {
            this.Request_Time = Request_Time;
        }

    }

}
