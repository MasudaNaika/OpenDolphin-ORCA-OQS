package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_master_exportv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_master_exportv3res {

    private Master_exportv3res master_exportv3res;

    public Master_exportv3res getMaster_exportv3res() {
        return master_exportv3res;
    }

    public void setMaster_exportv3res(Master_exportv3res master_exportv3res) {
        this.master_exportv3res = master_exportv3res;
    }

    public static class Master_exportv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Master_Information[] Master_Information;

        private Data_Id_Information Data_Id_Information;

        private String Output_Count;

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

        public Master_Information[] getMaster_Information() {
            return Master_Information;
        }

        public void setMaster_Information(Master_Information[] Master_Information) {
            this.Master_Information = Master_Information;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

        public String getOutput_Count() {
            return Output_Count;
        }

        public void setOutput_Count(String Output_Count) {
            this.Output_Count = Output_Count;
        }

    }

    public static class Master_Information {

        private String Master_Id;

        private String Master_Name;

        private String Exists_Update_Date;

        public String getMaster_Id() {
            return Master_Id;
        }

        public void setMaster_Id(String Master_Id) {
            this.Master_Id = Master_Id;
        }

        public String getMaster_Name() {
            return Master_Name;
        }

        public void setMaster_Name(String Master_Name) {
            this.Master_Name = Master_Name;
        }

        public String getExists_Update_Date() {
            return Exists_Update_Date;
        }

        public void setExists_Update_Date(String Exists_Update_Date) {
            this.Exists_Update_Date = Exists_Update_Date;
        }

    }

    public static class Data_Id_Information {

        private String Data_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

    }

}
