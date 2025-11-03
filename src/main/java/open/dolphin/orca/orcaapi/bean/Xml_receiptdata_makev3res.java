package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_makev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_receiptdata_makev3res {

    private Receiptdata_makev3res receiptdata_makev3res;

    public Receiptdata_makev3res getReceiptdata_makev3res() {
        return receiptdata_makev3res;
    }

    public void setReceiptdata_makev3res(Receiptdata_makev3res receiptdata_makev3res) {
        this.receiptdata_makev3res = receiptdata_makev3res;
    }

    public static class Receiptdata_makev3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Submission_Mode;

        private String Perform_Month;

        private String Start_Month;

        private String End_Month;

        private String InsuranceProvider_Number;

        private Data_Id_Information[] Data_Id_Information;

        private Receiptdata_Warning_Info[] Receiptdata_Warning_Info;

        private Effective_Period_Information[] Effective_Period_Information;

        private InsuranceProvider_Information[] InsuranceProvider_Information;

        private String All_Count;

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

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public String getSubmission_Mode() {
            return Submission_Mode;
        }

        public void setSubmission_Mode(String Submission_Mode) {
            this.Submission_Mode = Submission_Mode;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getStart_Month() {
            return Start_Month;
        }

        public void setStart_Month(String Start_Month) {
            this.Start_Month = Start_Month;
        }

        public String getEnd_Month() {
            return End_Month;
        }

        public void setEnd_Month(String End_Month) {
            this.End_Month = End_Month;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

        public Receiptdata_Warning_Info[] getReceiptdata_Warning_Info() {
            return Receiptdata_Warning_Info;
        }

        public void setReceiptdata_Warning_Info(Receiptdata_Warning_Info[] Receiptdata_Warning_Info) {
            this.Receiptdata_Warning_Info = Receiptdata_Warning_Info;
        }

        public Effective_Period_Information[] getEffective_Period_Information() {
            return Effective_Period_Information;
        }

        public void setEffective_Period_Information(Effective_Period_Information[] Effective_Period_Information) {
            this.Effective_Period_Information = Effective_Period_Information;
        }

        public InsuranceProvider_Information[] getInsuranceProvider_Information() {
            return InsuranceProvider_Information;
        }

        public void setInsuranceProvider_Information(InsuranceProvider_Information[] InsuranceProvider_Information) {
            this.InsuranceProvider_Information = InsuranceProvider_Information;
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

    public static class Receiptdata_Warning_Info {

        private String Receiptdata_Warning;

        private String Receiptdata_Warning_Message;

        public String getReceiptdata_Warning() {
            return Receiptdata_Warning;
        }

        public void setReceiptdata_Warning(String Receiptdata_Warning) {
            this.Receiptdata_Warning = Receiptdata_Warning;
        }

        public String getReceiptdata_Warning_Message() {
            return Receiptdata_Warning_Message;
        }

        public void setReceiptdata_Warning_Message(String Receiptdata_Warning_Message) {
            this.Receiptdata_Warning_Message = Receiptdata_Warning_Message;
        }

    }

    public static class Effective_Period_Information {

        private String Info_Period_Start_Month;

        private String Info_Period_End_Month;

        private String Info_Period_Select_Mode;

        public String getInfo_Period_Start_Month() {
            return Info_Period_Start_Month;
        }

        public void setInfo_Period_Start_Month(String Info_Period_Start_Month) {
            this.Info_Period_Start_Month = Info_Period_Start_Month;
        }

        public String getInfo_Period_End_Month() {
            return Info_Period_End_Month;
        }

        public void setInfo_Period_End_Month(String Info_Period_End_Month) {
            this.Info_Period_End_Month = Info_Period_End_Month;
        }

        public String getInfo_Period_Select_Mode() {
            return Info_Period_Select_Mode;
        }

        public void setInfo_Period_Select_Mode(String Info_Period_Select_Mode) {
            this.Info_Period_Select_Mode = Info_Period_Select_Mode;
        }

    }

    public static class InsuranceProvider_Information {

        private String Info_InsuranceProvider_Number;

        private String Info_InsuranceProvider_Name;

        public String getInfo_InsuranceProvider_Number() {
            return Info_InsuranceProvider_Number;
        }

        public void setInfo_InsuranceProvider_Number(String Info_InsuranceProvider_Number) {
            this.Info_InsuranceProvider_Number = Info_InsuranceProvider_Number;
        }

        public String getInfo_InsuranceProvider_Name() {
            return Info_InsuranceProvider_Name;
        }

        public void setInfo_InsuranceProvider_Name(String Info_InsuranceProvider_Name) {
            this.Info_InsuranceProvider_Name = Info_InsuranceProvider_Name;
        }

    }

}
