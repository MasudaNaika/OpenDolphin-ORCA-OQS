package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_address_masterlstv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_address_masterlstv3res {

    private Address_masterlstv3res address_masterlstv3res;

    public Address_masterlstv3res getAddress_masterlstv3res() {
        return address_masterlstv3res;
    }

    public void setAddress_masterlstv3res(Address_masterlstv3res address_masterlstv3res) {
        this.address_masterlstv3res = address_masterlstv3res;
    }

    public static class Address_masterlstv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Prefecture_Code_Information[] Prefecture_Code_Information;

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

        public Prefecture_Code_Information[] getPrefecture_Code_Information() {
            return Prefecture_Code_Information;
        }

        public void setPrefecture_Code_Information(Prefecture_Code_Information[] Prefecture_Code_Information) {
            this.Prefecture_Code_Information = Prefecture_Code_Information;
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

    public static class Prefecture_Code_Information {

        private String Prefecture_Code;

        public String getPrefecture_Code() {
            return Prefecture_Code;
        }

        public void setPrefecture_Code(String Prefecture_Code) {
            this.Prefecture_Code = Prefecture_Code;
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
