package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medication_masterlstv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_medication_masterlstv3req {

    private Medication_masterlstv3req medication_masterlstv3req;

    public Medication_masterlstv3req getMedication_masterlstv3req() {
        return medication_masterlstv3req;
    }

    public void setMedication_masterlstv3req(Medication_masterlstv3req medication_masterlstv3req) {
        this.medication_masterlstv3req = medication_masterlstv3req;
    }

    public static class Medication_masterlstv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String Effective_Mode;

        private String Base_Date2;

        private String Data_Format;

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

        public String getEffective_Mode() {
            return Effective_Mode;
        }

        public void setEffective_Mode(String Effective_Mode) {
            this.Effective_Mode = Effective_Mode;
        }

        public String getBase_Date2() {
            return Base_Date2;
        }

        public void setBase_Date2(String Base_Date2) {
            this.Base_Date2 = Base_Date2;
        }

        public String getData_Format() {
            return Data_Format;
        }

        public void setData_Format(String Data_Format) {
            this.Data_Format = Data_Format;
        }

    }

}
