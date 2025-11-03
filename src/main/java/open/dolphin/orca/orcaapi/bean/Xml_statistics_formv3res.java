package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_statistics_formv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_statistics_formv3res {

    private Statistics_formv3res statistics_formv3res;

    public Statistics_formv3res getStatistics_formv3res() {
        return statistics_formv3res;
    }

    public void setStatistics_formv3res(Statistics_formv3res statistics_formv3res) {
        this.statistics_formv3res = statistics_formv3res;
    }

    public static class Statistics_formv3res {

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

        private Statistics_Processing_List_Information[] Statistics_Processing_List_Information;

        private Err_Processing_Information[] Err_Processing_Information;

        private String All_Number_Of_Sheets;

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

        public Statistics_Processing_List_Information[] getStatistics_Processing_List_Information() {
            return Statistics_Processing_List_Information;
        }

        public void setStatistics_Processing_List_Information(Statistics_Processing_List_Information[] Statistics_Processing_List_Information) {
            this.Statistics_Processing_List_Information = Statistics_Processing_List_Information;
        }

        public Err_Processing_Information[] getErr_Processing_Information() {
            return Err_Processing_Information;
        }

        public void setErr_Processing_Information(Err_Processing_Information[] Err_Processing_Information) {
            this.Err_Processing_Information = Err_Processing_Information;
        }

        public String getAll_Number_Of_Sheets() {
            return All_Number_Of_Sheets;
        }

        public void setAll_Number_Of_Sheets(String All_Number_Of_Sheets) {
            this.All_Number_Of_Sheets = All_Number_Of_Sheets;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Statistics_Processing_List_Information {

        private String Statistics_Program_No;

        private String Statistics_Program_Name;

        private String Statistics_Program_Label;

        private String Statistics_Perform_Class;

        private Statistics_Parameter_Information[] Statistics_Parameter_Information;

        private String Statistics_Message;

        private String Statistics_Number_Of_Sheets;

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

        public String getStatistics_Perform_Class() {
            return Statistics_Perform_Class;
        }

        public void setStatistics_Perform_Class(String Statistics_Perform_Class) {
            this.Statistics_Perform_Class = Statistics_Perform_Class;
        }

        public Statistics_Parameter_Information[] getStatistics_Parameter_Information() {
            return Statistics_Parameter_Information;
        }

        public void setStatistics_Parameter_Information(Statistics_Parameter_Information[] Statistics_Parameter_Information) {
            this.Statistics_Parameter_Information = Statistics_Parameter_Information;
        }

        public String getStatistics_Message() {
            return Statistics_Message;
        }

        public void setStatistics_Message(String Statistics_Message) {
            this.Statistics_Message = Statistics_Message;
        }

        public String getStatistics_Number_Of_Sheets() {
            return Statistics_Number_Of_Sheets;
        }

        public void setStatistics_Number_Of_Sheets(String Statistics_Number_Of_Sheets) {
            this.Statistics_Number_Of_Sheets = Statistics_Number_Of_Sheets;
        }

    }

    public static class Err_Processing_Information {

        private String Err_Program_No;

        private String Err_Program_Name;

        private String Err_Program_Label;

        private Err_Parameter_Information[] Err_Parameter_Information;

        private String Error_Code;

        private String Error_Message;

        public String getErr_Program_No() {
            return Err_Program_No;
        }

        public void setErr_Program_No(String Err_Program_No) {
            this.Err_Program_No = Err_Program_No;
        }

        public String getErr_Program_Name() {
            return Err_Program_Name;
        }

        public void setErr_Program_Name(String Err_Program_Name) {
            this.Err_Program_Name = Err_Program_Name;
        }

        public String getErr_Program_Label() {
            return Err_Program_Label;
        }

        public void setErr_Program_Label(String Err_Program_Label) {
            this.Err_Program_Label = Err_Program_Label;
        }

        public Err_Parameter_Information[] getErr_Parameter_Information() {
            return Err_Parameter_Information;
        }

        public void setErr_Parameter_Information(Err_Parameter_Information[] Err_Parameter_Information) {
            this.Err_Parameter_Information = Err_Parameter_Information;
        }

        public String getError_Code() {
            return Error_Code;
        }

        public void setError_Code(String Error_Code) {
            this.Error_Code = Error_Code;
        }

        public String getError_Message() {
            return Error_Message;
        }

        public void setError_Message(String Error_Message) {
            this.Error_Message = Error_Message;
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

    public static class Statistics_Parameter_Information {

        private String Statistics_Parm_No;

        private String Statistics_Parm_Class;

        private String Statistics_Parm_Label;

        private String Statistics_Parm_Required_Item;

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

    }

    public static class Err_Parameter_Information {

        private String Err_Parm_No;

        private String Err_Parm_Class;

        private String Err_Parm_Label;

        private String Err_Parm_Required_Item;

        private String Err_Parm_Value;

        public String getErr_Parm_No() {
            return Err_Parm_No;
        }

        public void setErr_Parm_No(String Err_Parm_No) {
            this.Err_Parm_No = Err_Parm_No;
        }

        public String getErr_Parm_Class() {
            return Err_Parm_Class;
        }

        public void setErr_Parm_Class(String Err_Parm_Class) {
            this.Err_Parm_Class = Err_Parm_Class;
        }

        public String getErr_Parm_Label() {
            return Err_Parm_Label;
        }

        public void setErr_Parm_Label(String Err_Parm_Label) {
            this.Err_Parm_Label = Err_Parm_Label;
        }

        public String getErr_Parm_Required_Item() {
            return Err_Parm_Required_Item;
        }

        public void setErr_Parm_Required_Item(String Err_Parm_Required_Item) {
            this.Err_Parm_Required_Item = Err_Parm_Required_Item;
        }

        public String getErr_Parm_Value() {
            return Err_Parm_Value;
        }

        public void setErr_Parm_Value(String Err_Parm_Value) {
            this.Err_Parm_Value = Err_Parm_Value;
        }

    }

}
