package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_disease_masterlstv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_disease_masterlstv3req {

    private Disease_masterlstv3req disease_masterlstv3req;

    public Disease_masterlstv3req getDisease_masterlstv3req() {
        return disease_masterlstv3req;
    }

    public void setDisease_masterlstv3req(Disease_masterlstv3req disease_masterlstv3req) {
        this.disease_masterlstv3req = disease_masterlstv3req;
    }

    public static class Disease_masterlstv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getKarte_Uid() {
            return Karte_Uid;
        }

        public void setKarte_Uid(String Karte_Uid) {
            this.Karte_Uid = Karte_Uid;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
