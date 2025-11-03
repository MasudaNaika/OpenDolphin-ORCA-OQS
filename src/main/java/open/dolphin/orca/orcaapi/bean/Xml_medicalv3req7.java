package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req7.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req7 {

    private Medicalv3req7 medicalv3req7;

    public Medicalv3req7 getMedicalv3req7() {
        return medicalv3req7;
    }

    public void setMedicalv3req7(Medicalv3req7 medicalv3req7) {
        this.medicalv3req7 = medicalv3req7;
    }

    public static class Medicalv3req7 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private Delete_Information Delete_Information;

        private String Select_Answer;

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

        public Delete_Information getDelete_Information() {
            return Delete_Information;
        }

        public void setDelete_Information(Delete_Information Delete_Information) {
            this.Delete_Information = Delete_Information;
        }

        public String getSelect_Answer() {
            return Select_Answer;
        }

        public void setSelect_Answer(String Select_Answer) {
            this.Select_Answer = Select_Answer;
        }

    }

    public static class Delete_Information {

        /**
         * 一括解除
         */
        private String Delete_Class;

        /**
         * 解除カルテＵＩＤ
         */
        private String Delete_Karte_Uid;

        /**
         * 解除オルカＵＩＤ
         */
        private String Delete_Orca_Uid;

        public String getDelete_Class() {
            return Delete_Class;
        }

        public void setDelete_Class(String Delete_Class) {
            this.Delete_Class = Delete_Class;
        }

        public String getDelete_Karte_Uid() {
            return Delete_Karte_Uid;
        }

        public void setDelete_Karte_Uid(String Delete_Karte_Uid) {
            this.Delete_Karte_Uid = Delete_Karte_Uid;
        }

        public String getDelete_Orca_Uid() {
            return Delete_Orca_Uid;
        }

        public void setDelete_Orca_Uid(String Delete_Orca_Uid) {
            this.Delete_Orca_Uid = Delete_Orca_Uid;
        }

    }

}
