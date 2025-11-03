package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_reprintv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_reprintv3req {

    private Reprintv3req reprintv3req;

    public Reprintv3req getReprintv3req() {
        return reprintv3req;
    }

    public void setReprintv3req(Reprintv3req reprintv3req) {
        this.reprintv3req = reprintv3req;
    }

    public static class Reprintv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Reprint_Mode;

        private String Reprint_Select;

        private String Reprint_Create_Date;

        private Reprint_Information Reprint_Information;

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

        public String getReprint_Mode() {
            return Reprint_Mode;
        }

        public void setReprint_Mode(String Reprint_Mode) {
            this.Reprint_Mode = Reprint_Mode;
        }

        public String getReprint_Select() {
            return Reprint_Select;
        }

        public void setReprint_Select(String Reprint_Select) {
            this.Reprint_Select = Reprint_Select;
        }

        public String getReprint_Create_Date() {
            return Reprint_Create_Date;
        }

        public void setReprint_Create_Date(String Reprint_Create_Date) {
            this.Reprint_Create_Date = Reprint_Create_Date;
        }

        public Reprint_Information getReprint_Information() {
            return Reprint_Information;
        }

        public void setReprint_Information(Reprint_Information Reprint_Information) {
            this.Reprint_Information = Reprint_Information;
        }

    }

    public static class Reprint_Information {

        private String Reprint_Group_No;

        private String Reprint_Uuid;

        private String Reprint_Patient_ID;

        private String Reprint_Proccessing_Number;

        private String Reprint_Serial_Number;

        private String Reprint_Start_Page;

        private String Reprint_End_Page;

        public String getReprint_Group_No() {
            return Reprint_Group_No;
        }

        public void setReprint_Group_No(String Reprint_Group_No) {
            this.Reprint_Group_No = Reprint_Group_No;
        }

        public String getReprint_Uuid() {
            return Reprint_Uuid;
        }

        public void setReprint_Uuid(String Reprint_Uuid) {
            this.Reprint_Uuid = Reprint_Uuid;
        }

        public String getReprint_Patient_ID() {
            return Reprint_Patient_ID;
        }

        public void setReprint_Patient_ID(String Reprint_Patient_ID) {
            this.Reprint_Patient_ID = Reprint_Patient_ID;
        }

        public String getReprint_Proccessing_Number() {
            return Reprint_Proccessing_Number;
        }

        public void setReprint_Proccessing_Number(String Reprint_Proccessing_Number) {
            this.Reprint_Proccessing_Number = Reprint_Proccessing_Number;
        }

        public String getReprint_Serial_Number() {
            return Reprint_Serial_Number;
        }

        public void setReprint_Serial_Number(String Reprint_Serial_Number) {
            this.Reprint_Serial_Number = Reprint_Serial_Number;
        }

        public String getReprint_Start_Page() {
            return Reprint_Start_Page;
        }

        public void setReprint_Start_Page(String Reprint_Start_Page) {
            this.Reprint_Start_Page = Reprint_Start_Page;
        }

        public String getReprint_End_Page() {
            return Reprint_End_Page;
        }

        public void setReprint_End_Page(String Reprint_End_Page) {
            this.Reprint_End_Page = Reprint_End_Page;
        }

    }

}
