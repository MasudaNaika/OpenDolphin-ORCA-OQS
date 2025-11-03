package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_statistics_formv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_statistics_formv3req {

    private Statistics_formv3req statistics_formv3req;

    public Statistics_formv3req getStatistics_formv3req() {
        return statistics_formv3req;
    }

    public void setStatistics_formv3req(Statistics_formv3req statistics_formv3req) {
        this.statistics_formv3req = statistics_formv3req;
    }

    public static class Statistics_formv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Statistics_Mode;

        private Statistics_Processing_List_Information[] Statistics_Processing_List_Information;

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

        public String getStatistics_Mode() {
            return Statistics_Mode;
        }

        public void setStatistics_Mode(String Statistics_Mode) {
            this.Statistics_Mode = Statistics_Mode;
        }

        public Statistics_Processing_List_Information[] getStatistics_Processing_List_Information() {
            return Statistics_Processing_List_Information;
        }

        public void setStatistics_Processing_List_Information(Statistics_Processing_List_Information[] Statistics_Processing_List_Information) {
            this.Statistics_Processing_List_Information = Statistics_Processing_List_Information;
        }

    }

    public static class Statistics_Processing_List_Information {

        private String Statistics_Program_No;

        private String Statistics_Program_Name;

        private String Statistics_Program_Label;

        private Statistics_Parameter_Information[] Statistics_Parameter_Information;

        public String getStatistics_Program_No() {
            return Statistics_Program_No;
        }

        public void setStatistics_Program_No(String Statistics_Program_No) {
            this.Statistics_Program_No = Statistics_Program_No;
        }

        public String getStatistics_Program_Name() {
            return Statistics_Program_Name;
        }

        public void setStatistics_Program_Name(String Statistics_Program_Name) {
            this.Statistics_Program_Name = Statistics_Program_Name;
        }

        public String getStatistics_Program_Label() {
            return Statistics_Program_Label;
        }

        public void setStatistics_Program_Label(String Statistics_Program_Label) {
            this.Statistics_Program_Label = Statistics_Program_Label;
        }

        public Statistics_Parameter_Information[] getStatistics_Parameter_Information() {
            return Statistics_Parameter_Information;
        }

        public void setStatistics_Parameter_Information(Statistics_Parameter_Information[] Statistics_Parameter_Information) {
            this.Statistics_Parameter_Information = Statistics_Parameter_Information;
        }

    }

    public static class Statistics_Parameter_Information {

        private String Statistics_Parm_No;

        private String Statistics_Parm_Class;

        private String Statistics_Parm_Label;

        private String Statistics_Parm_Required_Item;

        private String Statistics_Parm_Value;

        public String getStatistics_Parm_No() {
            return Statistics_Parm_No;
        }

        public void setStatistics_Parm_No(String Statistics_Parm_No) {
            this.Statistics_Parm_No = Statistics_Parm_No;
        }

        public String getStatistics_Parm_Class() {
            return Statistics_Parm_Class;
        }

        public void setStatistics_Parm_Class(String Statistics_Parm_Class) {
            this.Statistics_Parm_Class = Statistics_Parm_Class;
        }

        public String getStatistics_Parm_Label() {
            return Statistics_Parm_Label;
        }

        public void setStatistics_Parm_Label(String Statistics_Parm_Label) {
            this.Statistics_Parm_Label = Statistics_Parm_Label;
        }

        public String getStatistics_Parm_Required_Item() {
            return Statistics_Parm_Required_Item;
        }

        public void setStatistics_Parm_Required_Item(String Statistics_Parm_Required_Item) {
            this.Statistics_Parm_Required_Item = Statistics_Parm_Required_Item;
        }

        public String getStatistics_Parm_Value() {
            return Statistics_Parm_Value;
        }

        public void setStatistics_Parm_Value(String Statistics_Parm_Value) {
            this.Statistics_Parm_Value = Statistics_Parm_Value;
        }

    }

}
