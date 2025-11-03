package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_address_masterlstv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_address_masterlstv3req {

    private Address_masterlstv3req address_masterlstv3req;

    public Address_masterlstv3req getAddress_masterlstv3req() {
        return address_masterlstv3req;
    }

    public void setAddress_masterlstv3req(Address_masterlstv3req address_masterlstv3req) {
        this.address_masterlstv3req = address_masterlstv3req;
    }

    public static class Address_masterlstv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private Prefecture_Code_Information[] Prefecture_Code_Information;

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

        public Prefecture_Code_Information[] getPrefecture_Code_Information() {
            return Prefecture_Code_Information;
        }

        public void setPrefecture_Code_Information(Prefecture_Code_Information[] Prefecture_Code_Information) {
            this.Prefecture_Code_Information = Prefecture_Code_Information;
        }

    }

    public static class Prefecture_Code_Information {

        private String Prefecture_Code;

        public String getPrefecture_Code() {
            return Prefecture_Code;
        }

        public void setPrefecture_Code(String Prefecture_Code) {
            this.Prefecture_Code = Prefecture_Code;
        }

    }

}
