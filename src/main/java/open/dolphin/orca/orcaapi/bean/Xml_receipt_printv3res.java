package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receipt_printv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_receipt_printv3res {

    private Receipt_printv3res receipt_printv3res;

    public Receipt_printv3res getReceipt_printv3res() {
        return receipt_printv3res;
    }

    public void setReceipt_printv3res(Receipt_printv3res receipt_printv3res) {
        this.receipt_printv3res = receipt_printv3res;
    }

    public static class Receipt_printv3res {

        private String Request_Number;

        private String Response_Number;

        /**
         * jobkanri write
         */
        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        /**
         * (ワーニングコード、メッセージ)
         */
        private String Api_Warning;

        private String Api_Warning_Message;

        /**
         * (Receipt_Print 固定値)
         */
        private String Reskey;

        private String Perform_Month;

        private Data_Id_Information[] Data_Id_Information;

        private String All_Number_Of_Sheets;

        /**
         * エラー明細一覧(実際の明細と内容の異なるもの)
         */
        private Err_Receipt_Information Err_Receipt_Information;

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

        public String getApi_Warning() {
            return Api_Warning;
        }

        public void setApi_Warning(String Api_Warning) {
            this.Api_Warning = Api_Warning;
        }

        public String getApi_Warning_Message() {
            return Api_Warning_Message;
        }

        public void setApi_Warning_Message(String Api_Warning_Message) {
            this.Api_Warning_Message = Api_Warning_Message;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

        public String getAll_Number_Of_Sheets() {
            return All_Number_Of_Sheets;
        }

        public void setAll_Number_Of_Sheets(String All_Number_Of_Sheets) {
            this.All_Number_Of_Sheets = All_Number_Of_Sheets;
        }

        public Err_Receipt_Information getErr_Receipt_Information() {
            return Err_Receipt_Information;
        }

        public void setErr_Receipt_Information(Err_Receipt_Information Err_Receipt_Information) {
            this.Err_Receipt_Information = Err_Receipt_Information;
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

    public static class Err_Receipt_Information {

        private Submission_Information[] Submission_Information;

        public Submission_Information[] getSubmission_Information() {
            return Submission_Information;
        }

        public void setSubmission_Information(Submission_Information[] Submission_Information) {
            this.Submission_Information = Submission_Information;
        }

    }

    public static class Submission_Information {

        private String Submission_Position;

        private String Error_Code;

        private Detail_Information[] Detail_Information;

        public String getSubmission_Position() {
            return Submission_Position;
        }

        public void setSubmission_Position(String Submission_Position) {
            this.Submission_Position = Submission_Position;
        }

        public String getError_Code() {
            return Error_Code;
        }

        public void setError_Code(String Error_Code) {
            this.Error_Code = Error_Code;
        }

        public Detail_Information[] getDetail_Information() {
            return Detail_Information;
        }

        public void setDetail_Information(Detail_Information[] Detail_Information) {
            this.Detail_Information = Detail_Information;
        }

    }

    public static class Detail_Information {

        private String Detail_Position;

        private String Print_Instruct;

        private String Submission_Identification;

        private String Submission_Code;

        private String Submission_Type;

        private String Count;

        private String Number_Of_Sheets;

        private String Detail_Error_Code;

        public String getDetail_Position() {
            return Detail_Position;
        }

        public void setDetail_Position(String Detail_Position) {
            this.Detail_Position = Detail_Position;
        }

        public String getPrint_Instruct() {
            return Print_Instruct;
        }

        public void setPrint_Instruct(String Print_Instruct) {
            this.Print_Instruct = Print_Instruct;
        }

        public String getSubmission_Identification() {
            return Submission_Identification;
        }

        public void setSubmission_Identification(String Submission_Identification) {
            this.Submission_Identification = Submission_Identification;
        }

        public String getSubmission_Code() {
            return Submission_Code;
        }

        public void setSubmission_Code(String Submission_Code) {
            this.Submission_Code = Submission_Code;
        }

        public String getSubmission_Type() {
            return Submission_Type;
        }

        public void setSubmission_Type(String Submission_Type) {
            this.Submission_Type = Submission_Type;
        }

        public String getCount() {
            return Count;
        }

        public void setCount(String Count) {
            this.Count = Count;
        }

        public String getNumber_Of_Sheets() {
            return Number_Of_Sheets;
        }

        public void setNumber_Of_Sheets(String Number_Of_Sheets) {
            this.Number_Of_Sheets = Number_Of_Sheets;
        }

        public String getDetail_Error_Code() {
            return Detail_Error_Code;
        }

        public void setDetail_Error_Code(String Detail_Error_Code) {
            this.Detail_Error_Code = Detail_Error_Code;
        }

    }

}
