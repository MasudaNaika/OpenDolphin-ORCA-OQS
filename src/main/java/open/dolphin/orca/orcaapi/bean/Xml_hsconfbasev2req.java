package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsconfbasev2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsconfbasev2req {

    private Hsconfbasev2req private_objects;

    public Hsconfbasev2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsconfbasev2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsconfbasev2req {

        private String Base_Date;

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
