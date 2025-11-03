package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_master_exportv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_master_exportv3req {

    private Master_exportv3req master_exportv3req;

    public Master_exportv3req getMaster_exportv3req() {
        return master_exportv3req;
    }

    public void setMaster_exportv3req(Master_exportv3req master_exportv3req) {
        this.master_exportv3req = master_exportv3req;
    }

    public static class Master_exportv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Master_Id;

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

        public String getMaster_Id() {
            return Master_Id;
        }

        public void setMaster_Id(String Master_Id) {
            this.Master_Id = Master_Id;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
