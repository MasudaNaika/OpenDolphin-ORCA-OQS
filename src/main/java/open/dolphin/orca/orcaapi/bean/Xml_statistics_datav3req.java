package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_statistics_datav3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_statistics_datav3req {

    private Statistics_datav3req statistics_datav3req;

    public Statistics_datav3req getStatistics_datav3req() {
        return statistics_datav3req;
    }

    public void setStatistics_datav3req(Statistics_datav3req statistics_datav3req) {
        this.statistics_datav3req = statistics_datav3req;
    }

    public static class Statistics_datav3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Statistics_Mode;

        private String Statistics_Data_Format;

        private Statistics_Data_Information Statistics_Data_Information;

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

        public String getStatistics_Data_Format() {
            return Statistics_Data_Format;
        }

        public void setStatistics_Data_Format(String Statistics_Data_Format) {
            this.Statistics_Data_Format = Statistics_Data_Format;
        }

        public Statistics_Data_Information getStatistics_Data_Information() {
            return Statistics_Data_Information;
        }

        public void setStatistics_Data_Information(Statistics_Data_Information Statistics_Data_Information) {
            this.Statistics_Data_Information = Statistics_Data_Information;
        }

    }

    public static class Statistics_Data_Information {

        private String Statistics_Group_No;

        private String Statistics_Processing_Number;

        private String Statistics_Serial_Number;

        private String Statistics_Character_Code;

        private String Statistics_File_Name;

        public String getStatistics_Group_No() {
            return Statistics_Group_No;
        }

        public void setStatistics_Group_No(String Statistics_Group_No) {
            this.Statistics_Group_No = Statistics_Group_No;
        }

        public String getStatistics_Processing_Number() {
            return Statistics_Processing_Number;
        }

        public void setStatistics_Processing_Number(String Statistics_Processing_Number) {
            this.Statistics_Processing_Number = Statistics_Processing_Number;
        }

        public String getStatistics_Serial_Number() {
            return Statistics_Serial_Number;
        }

        public void setStatistics_Serial_Number(String Statistics_Serial_Number) {
            this.Statistics_Serial_Number = Statistics_Serial_Number;
        }

        public String getStatistics_Character_Code() {
            return Statistics_Character_Code;
        }

        public void setStatistics_Character_Code(String Statistics_Character_Code) {
            this.Statistics_Character_Code = Statistics_Character_Code;
        }

        public String getStatistics_File_Name() {
            return Statistics_File_Name;
        }

        public void setStatistics_File_Name(String Statistics_File_Name) {
            this.Statistics_File_Name = Statistics_File_Name;
        }

    }

}
