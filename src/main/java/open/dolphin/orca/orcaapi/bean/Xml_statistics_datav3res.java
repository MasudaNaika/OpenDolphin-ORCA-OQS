package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_statistics_datav3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_statistics_datav3res {

    private Statistics_datav3res statistics_datav3res;

    public Statistics_datav3res getStatistics_datav3res() {
        return statistics_datav3res;
    }

    public void setStatistics_datav3res(Statistics_datav3res statistics_datav3res) {
        this.statistics_datav3res = statistics_datav3res;
    }

    public static class Statistics_datav3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Statistics_Mode;

        private String Statistics_Data_Format;

        private Statistics_Data_Information Statistics_Data_Information;

        private String Statistics_Data_List_Overflow;

        private Statistics_Data_List_Information[] Statistics_Data_List_Information;

        private String Statistics_Items_Overflow;

        private String Statistics_Length_Overflow;

        private String Output_Count;

        private Data_Id_Information[] Data_Id_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getResponse_Number() {
            return Response_Number;
        }

        public void setResponse_Number(String Response_Number) {
            this.Response_Number = Response_Number;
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

        public String getInformation_Date() {
            return Information_Date;
        }

        public void setInformation_Date(String Information_Date) {
            this.Information_Date = Information_Date;
        }

        public String getInformation_Time() {
            return Information_Time;
        }

        public void setInformation_Time(String Information_Time) {
            this.Information_Time = Information_Time;
        }

        public String getApi_Result() {
            return Api_Result;
        }

        public void setApi_Result(String Api_Result) {
            this.Api_Result = Api_Result;
        }

        public String getApi_Result_Message() {
            return Api_Result_Message;
        }

        public void setApi_Result_Message(String Api_Result_Message) {
            this.Api_Result_Message = Api_Result_Message;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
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

        public String getStatistics_Data_List_Overflow() {
            return Statistics_Data_List_Overflow;
        }

        public void setStatistics_Data_List_Overflow(String Statistics_Data_List_Overflow) {
            this.Statistics_Data_List_Overflow = Statistics_Data_List_Overflow;
        }

        public Statistics_Data_List_Information[] getStatistics_Data_List_Information() {
            return Statistics_Data_List_Information;
        }

        public void setStatistics_Data_List_Information(Statistics_Data_List_Information[] Statistics_Data_List_Information) {
            this.Statistics_Data_List_Information = Statistics_Data_List_Information;
        }

        public String getStatistics_Items_Overflow() {
            return Statistics_Items_Overflow;
        }

        public void setStatistics_Items_Overflow(String Statistics_Items_Overflow) {
            this.Statistics_Items_Overflow = Statistics_Items_Overflow;
        }

        public String getStatistics_Length_Overflow() {
            return Statistics_Length_Overflow;
        }

        public void setStatistics_Length_Overflow(String Statistics_Length_Overflow) {
            this.Statistics_Length_Overflow = Statistics_Length_Overflow;
        }

        public String getOutput_Count() {
            return Output_Count;
        }

        public void setOutput_Count(String Output_Count) {
            this.Output_Count = Output_Count;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Statistics_Data_Information {

        private String Statistics_Group_No;

        private String Statistics_Processing_Number;

        private String Statistics_Serial_Number;

        private String Statistics_Character_Code;

        private String Statistics_Data_Title;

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

        public String getStatistics_Data_Title() {
            return Statistics_Data_Title;
        }

        public void setStatistics_Data_Title(String Statistics_Data_Title) {
            this.Statistics_Data_Title = Statistics_Data_Title;
        }

        public String getStatistics_File_Name() {
            return Statistics_File_Name;
        }

        public void setStatistics_File_Name(String Statistics_File_Name) {
            this.Statistics_File_Name = Statistics_File_Name;
        }

    }

    public static class Statistics_Data_List_Information {

        private String Statistics_Group_No;

        private String Statistics_Processing_Number;

        private String Statistics_Serial_Number;

        private String Statistics_Character_Code;

        private String Statistics_File_Name;

        private String Statistics_Output_Count;

        private String Statistics_Perform_Month;

        private String Statistics_Perform_Date;

        private String Statistics_InOut;

        private String Statistics_Data_Title;

        private String Statistics_Create_Date;

        private String Statistics_Create_Still;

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

        public String getStatistics_Output_Count() {
            return Statistics_Output_Count;
        }

        public void setStatistics_Output_Count(String Statistics_Output_Count) {
            this.Statistics_Output_Count = Statistics_Output_Count;
        }

        public String getStatistics_Perform_Month() {
            return Statistics_Perform_Month;
        }

        public void setStatistics_Perform_Month(String Statistics_Perform_Month) {
            this.Statistics_Perform_Month = Statistics_Perform_Month;
        }

        public String getStatistics_Perform_Date() {
            return Statistics_Perform_Date;
        }

        public void setStatistics_Perform_Date(String Statistics_Perform_Date) {
            this.Statistics_Perform_Date = Statistics_Perform_Date;
        }

        public String getStatistics_InOut() {
            return Statistics_InOut;
        }

        public void setStatistics_InOut(String Statistics_InOut) {
            this.Statistics_InOut = Statistics_InOut;
        }

        public String getStatistics_Data_Title() {
            return Statistics_Data_Title;
        }

        public void setStatistics_Data_Title(String Statistics_Data_Title) {
            this.Statistics_Data_Title = Statistics_Data_Title;
        }

        public String getStatistics_Create_Date() {
            return Statistics_Create_Date;
        }

        public void setStatistics_Create_Date(String Statistics_Create_Date) {
            this.Statistics_Create_Date = Statistics_Create_Date;
        }

        public String getStatistics_Create_Still() {
            return Statistics_Create_Still;
        }

        public void setStatistics_Create_Still(String Statistics_Create_Still) {
            this.Statistics_Create_Still = Statistics_Create_Still;
        }

    }

    public static class Data_Id_Information {

        private String Data_Id;

        private String Print_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

        public String getPrint_Id() {
            return Print_Id;
        }

        public void setPrint_Id(String Print_Id) {
            this.Print_Id = Print_Id;
        }

    }

}
