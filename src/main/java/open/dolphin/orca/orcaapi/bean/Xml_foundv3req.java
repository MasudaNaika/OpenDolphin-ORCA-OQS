package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_foundv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_foundv3req {

    private Foundv3req foundv3req;

    public Foundv3req getFoundv3req() {
        return foundv3req;
    }

    public void setFoundv3req(Foundv3req foundv3req) {
        this.foundv3req = foundv3req;
    }

    public static class Foundv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private Export_Information Export_Information;

        private Print_Information Print_Information;

        private Patient_List_Information Patient_List_Information;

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

        public Export_Information getExport_Information() {
            return Export_Information;
        }

        public void setExport_Information(Export_Information Export_Information) {
            this.Export_Information = Export_Information;
        }

        public Print_Information getPrint_Information() {
            return Print_Information;
        }

        public void setPrint_Information(Print_Information Print_Information) {
            this.Print_Information = Print_Information;
        }

        public Patient_List_Information getPatient_List_Information() {
            return Patient_List_Information;
        }

        public void setPatient_List_Information(Patient_List_Information Patient_List_Information) {
            this.Patient_List_Information = Patient_List_Information;
        }

    }

    public static class Export_Information {

        private String Export_Patient_List_Class;

        public String getExport_Patient_List_Class() {
            return Export_Patient_List_Class;
        }

        public void setExport_Patient_List_Class(String Export_Patient_List_Class) {
            this.Export_Patient_List_Class = Export_Patient_List_Class;
        }

    }

    public static class Print_Information {

        private String Print_Patient_List_Class;

        public String getPrint_Patient_List_Class() {
            return Print_Patient_List_Class;
        }

        public void setPrint_Patient_List_Class(String Print_Patient_List_Class) {
            this.Print_Patient_List_Class = Print_Patient_List_Class;
        }

    }

    public static class Patient_List_Information {

        private String Title_Name;

        private String[] Target_Name;

        public String getTitle_Name() {
            return Title_Name;
        }

        public void setTitle_Name(String Title_Name) {
            this.Title_Name = Title_Name;
        }

        public String[] getTarget_Name() {
            return Target_Name;
        }

        public void setTarget_Name(String[] Target_Name) {
            this.Target_Name = Target_Name;
        }

    }

}
