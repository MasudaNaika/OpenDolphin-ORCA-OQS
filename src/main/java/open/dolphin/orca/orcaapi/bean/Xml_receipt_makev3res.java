package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receipt_makev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_receipt_makev3res {

    private Receipt_makev3res receipt_makev3res;

    public Receipt_makev3res getReceipt_makev3res() {
        return receipt_makev3res;
    }

    public void setReceipt_makev3res(Receipt_makev3res receipt_makev3res) {
        this.receipt_makev3res = receipt_makev3res;
    }

    public static class Receipt_makev3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Api_Warning;

        private String Api_Warning_Message;

        /**
         * (Receipt_Make 固定値)
         */
        private String Reskey;

        private String Perform_Month;

        private String Perform_Title;

        private Err_Patient_Information[] Err_Patient_Information;

        private String Print_Order1;

        private String Print_Order2;

        private String Print_Order3;

        private String All_Count;

        private String All_Number_Of_Sheets;

        private Receipt_Information Receipt_Information;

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

        public String getPerform_Title() {
            return Perform_Title;
        }

        public void setPerform_Title(String Perform_Title) {
            this.Perform_Title = Perform_Title;
        }

        public Err_Patient_Information[] getErr_Patient_Information() {
            return Err_Patient_Information;
        }

        public void setErr_Patient_Information(Err_Patient_Information[] Err_Patient_Information) {
            this.Err_Patient_Information = Err_Patient_Information;
        }

        public String getPrint_Order1() {
            return Print_Order1;
        }

        public void setPrint_Order1(String Print_Order1) {
            this.Print_Order1 = Print_Order1;
        }

        public String getPrint_Order2() {
            return Print_Order2;
        }

        public void setPrint_Order2(String Print_Order2) {
            this.Print_Order2 = Print_Order2;
        }

        public String getPrint_Order3() {
            return Print_Order3;
        }

        public void setPrint_Order3(String Print_Order3) {
            this.Print_Order3 = Print_Order3;
        }

        public String getAll_Count() {
            return All_Count;
        }

        public void setAll_Count(String All_Count) {
            this.All_Count = All_Count;
        }

        public String getAll_Number_Of_Sheets() {
            return All_Number_Of_Sheets;
        }

        public void setAll_Number_Of_Sheets(String All_Number_Of_Sheets) {
            this.All_Number_Of_Sheets = All_Number_Of_Sheets;
        }

        public Receipt_Information getReceipt_Information() {
            return Receipt_Information;
        }

        public void setReceipt_Information(Receipt_Information Receipt_Information) {
            this.Receipt_Information = Receipt_Information;
        }

    }

    public static class Err_Patient_Information {

        private String Patient_ID;

        private String Perform_Month;

        private String Error_Code;

        private String Error_Message;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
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

    public static class Receipt_Information {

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

        private String Submission_Title;

        private Detail_Information[] Detail_Information;

        public String getSubmission_Position() {
            return Submission_Position;
        }

        public void setSubmission_Position(String Submission_Position) {
            this.Submission_Position = Submission_Position;
        }

        public String getSubmission_Title() {
            return Submission_Title;
        }

        public void setSubmission_Title(String Submission_Title) {
            this.Submission_Title = Submission_Title;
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

        private String Submission_Identification;

        private String Submission_Code;

        /**
         * 種別
         */
        private String Submission_Type;

        /**
         * 件数
         */
        private String Count;

        /**
         * 枚数
         */
        private String Number_Of_Sheets;

        public String getDetail_Position() {
            return Detail_Position;
        }

        public void setDetail_Position(String Detail_Position) {
            this.Detail_Position = Detail_Position;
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

    }

}
