package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_data_checkv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_data_checkv3res {

    private Data_checkv3res data_checkv3res;

    public Data_checkv3res getData_checkv3res() {
        return data_checkv3res;
    }

    public void setData_checkv3res(Data_checkv3res data_checkv3res) {
        this.data_checkv3res = data_checkv3res;
    }

    public static class Data_checkv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Check_Insurance_Information[] Check_Insurance_Information;

        private Check_Item_Information[] Check_Item_Information;

        private String Outside_Processing_Class;

        private String Outside_Processing_Name;

        private String Print_Order_Class;

        private String Print_Order_Name;

        private Err_Patient_Information[] Err_Patient_Information;

        private Data_Id_Information Data_Id_Information;

        private String All_Number_Of_Records;

        private String All_Number_Of_Sheets;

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

        public Check_Insurance_Information[] getCheck_Insurance_Information() {
            return Check_Insurance_Information;
        }

        public void setCheck_Insurance_Information(Check_Insurance_Information[] Check_Insurance_Information) {
            this.Check_Insurance_Information = Check_Insurance_Information;
        }

        public Check_Item_Information[] getCheck_Item_Information() {
            return Check_Item_Information;
        }

        public void setCheck_Item_Information(Check_Item_Information[] Check_Item_Information) {
            this.Check_Item_Information = Check_Item_Information;
        }

        public String getOutside_Processing_Class() {
            return Outside_Processing_Class;
        }

        public void setOutside_Processing_Class(String Outside_Processing_Class) {
            this.Outside_Processing_Class = Outside_Processing_Class;
        }

        public String getOutside_Processing_Name() {
            return Outside_Processing_Name;
        }

        public void setOutside_Processing_Name(String Outside_Processing_Name) {
            this.Outside_Processing_Name = Outside_Processing_Name;
        }

        public String getPrint_Order_Class() {
            return Print_Order_Class;
        }

        public void setPrint_Order_Class(String Print_Order_Class) {
            this.Print_Order_Class = Print_Order_Class;
        }

        public String getPrint_Order_Name() {
            return Print_Order_Name;
        }

        public void setPrint_Order_Name(String Print_Order_Name) {
            this.Print_Order_Name = Print_Order_Name;
        }

        public Err_Patient_Information[] getErr_Patient_Information() {
            return Err_Patient_Information;
        }

        public void setErr_Patient_Information(Err_Patient_Information[] Err_Patient_Information) {
            this.Err_Patient_Information = Err_Patient_Information;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

        public String getAll_Number_Of_Records() {
            return All_Number_Of_Records;
        }

        public void setAll_Number_Of_Records(String All_Number_Of_Records) {
            this.All_Number_Of_Records = All_Number_Of_Records;
        }

        public String getAll_Number_Of_Sheets() {
            return All_Number_Of_Sheets;
        }

        public void setAll_Number_Of_Sheets(String All_Number_Of_Sheets) {
            this.All_Number_Of_Sheets = All_Number_Of_Sheets;
        }

    }

    public static class Check_Insurance_Information {

        private String Id;

        private String Name;

        public String getId() {
            return Id;
        }

        public void setId(String Id) {
            this.Id = Id;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Check_Item_Information {

        private String Id;

        private String Name;

        public String getId() {
            return Id;
        }

        public void setId(String Id) {
            this.Id = Id;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Err_Patient_Information {

        private String Patient_ID;

        private String Error_Code;

        private String Error_Message;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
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

}
