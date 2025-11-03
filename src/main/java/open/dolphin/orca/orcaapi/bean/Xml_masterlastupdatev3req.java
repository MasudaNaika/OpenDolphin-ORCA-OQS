package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_masterlastupdatev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_masterlastupdatev3req {

    private Masterlastupdatev3req masterlastupdatev3req;

    public Masterlastupdatev3req getMasterlastupdatev3req() {
        return masterlastupdatev3req;
    }

    public void setMasterlastupdatev3req(Masterlastupdatev3req masterlastupdatev3req) {
        this.masterlastupdatev3req = masterlastupdatev3req;
    }

    public static class Masterlastupdatev3req {

        private String Master_Id;

        public String getMaster_Id() {
            return Master_Id;
        }

        public void setMaster_Id(String Master_Id) {
            this.Master_Id = Master_Id;
        }

    }

}
