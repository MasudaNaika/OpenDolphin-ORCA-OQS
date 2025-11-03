package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_check_makev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_receiptdata_check_makev3res {

    private Receiptdata_check_makev3res receiptdata_check_makev3res;

    public Receiptdata_check_makev3res getReceiptdata_check_makev3res() {
        return receiptdata_check_makev3res;
    }

    public void setReceiptdata_check_makev3res(Receiptdata_check_makev3res receiptdata_check_makev3res) {
        this.receiptdata_check_makev3res = receiptdata_check_makev3res;
    }

    public static class Receiptdata_check_makev3res {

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

        private Err_Patient_Information[] Err_Patient_Information;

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

        public Err_Patient_Information[] getErr_Patient_Information() {
            return Err_Patient_Information;
        }

        public void setErr_Patient_Information(Err_Patient_Information[] Err_Patient_Information) {
            this.Err_Patient_Information = Err_Patient_Information;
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

    public static class Err_Patient_Information {

        private String Patient_ID;

        private String Patient_Perform_Month;

        private String Patient_InOut;

        private String Patient_Error_Code;

        private String Patient_Error_Message;

        private Err_Patient_Detail_Information[] Err_Patient_Detail_Information;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPatient_Perform_Month() {
            return Patient_Perform_Month;
        }

        public void setPatient_Perform_Month(String Patient_Perform_Month) {
            this.Patient_Perform_Month = Patient_Perform_Month;
        }

        public String getPatient_InOut() {
            return Patient_InOut;
        }

        public void setPatient_InOut(String Patient_InOut) {
            this.Patient_InOut = Patient_InOut;
        }

        public String getPatient_Error_Code() {
            return Patient_Error_Code;
        }

        public void setPatient_Error_Code(String Patient_Error_Code) {
            this.Patient_Error_Code = Patient_Error_Code;
        }

        public String getPatient_Error_Message() {
            return Patient_Error_Message;
        }

        public void setPatient_Error_Message(String Patient_Error_Message) {
            this.Patient_Error_Message = Patient_Error_Message;
        }

        public Err_Patient_Detail_Information[] getErr_Patient_Detail_Information() {
            return Err_Patient_Detail_Information;
        }

        public void setErr_Patient_Detail_Information(Err_Patient_Detail_Information[] Err_Patient_Detail_Information) {
            this.Err_Patient_Detail_Information = Err_Patient_Detail_Information;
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

    public static class Err_Patient_Detail_Information {

        private String Patient_Detail_Code;

        private String Patient_Detail_Type;

        private String Patient_Detail_InOut;

        private String Patient_Detail_InsuranceProvider_Number;

        private String Patient_Detail_HealthInsuredPerson_Symbol;

        private String Patient_Detail_HealthInsuredPerson_Number;

        private String Patient_Detail_HealthInsuredPerson_Assistance;

        private String Patient_Detail_PublicInsurer_Number;

        private String Patient_Detail_PublicInsuredPerson_Number;

        /**
         * Patient_Detail_Disease_Location varchar(100);
         */
        private String Patient_Detail_Accident_Insurance_Number;

        private String Patient_Detail_PensionCertificate_Number;

        /**
         * Patient_Detail_Accident_Class varchar(1);
         */
        private String Patient_Detail_PersonalHealthRecord_Number;

        private String Patient_Detail_Perform_Day;

        private String Patient_Detail_Accident_Target_Class;

        private String Patient_Detail_Incare_Class;

        private String Patient_Detail_Error_Code;

        private String Patient_Detail_Error_Message;

        private String Patient_Detail_Warning;

        private String Patient_Detail_Warning_Message;

        public String getPatient_Detail_Code() {
            return Patient_Detail_Code;
        }

        public void setPatient_Detail_Code(String Patient_Detail_Code) {
            this.Patient_Detail_Code = Patient_Detail_Code;
        }

        public String getPatient_Detail_Type() {
            return Patient_Detail_Type;
        }

        public void setPatient_Detail_Type(String Patient_Detail_Type) {
            this.Patient_Detail_Type = Patient_Detail_Type;
        }

        public String getPatient_Detail_InOut() {
            return Patient_Detail_InOut;
        }

        public void setPatient_Detail_InOut(String Patient_Detail_InOut) {
            this.Patient_Detail_InOut = Patient_Detail_InOut;
        }

        public String getPatient_Detail_InsuranceProvider_Number() {
            return Patient_Detail_InsuranceProvider_Number;
        }

        public void setPatient_Detail_InsuranceProvider_Number(String Patient_Detail_InsuranceProvider_Number) {
            this.Patient_Detail_InsuranceProvider_Number = Patient_Detail_InsuranceProvider_Number;
        }

        public String getPatient_Detail_HealthInsuredPerson_Symbol() {
            return Patient_Detail_HealthInsuredPerson_Symbol;
        }

        public void setPatient_Detail_HealthInsuredPerson_Symbol(String Patient_Detail_HealthInsuredPerson_Symbol) {
            this.Patient_Detail_HealthInsuredPerson_Symbol = Patient_Detail_HealthInsuredPerson_Symbol;
        }

        public String getPatient_Detail_HealthInsuredPerson_Number() {
            return Patient_Detail_HealthInsuredPerson_Number;
        }

        public void setPatient_Detail_HealthInsuredPerson_Number(String Patient_Detail_HealthInsuredPerson_Number) {
            this.Patient_Detail_HealthInsuredPerson_Number = Patient_Detail_HealthInsuredPerson_Number;
        }

        public String getPatient_Detail_HealthInsuredPerson_Assistance() {
            return Patient_Detail_HealthInsuredPerson_Assistance;
        }

        public void setPatient_Detail_HealthInsuredPerson_Assistance(String Patient_Detail_HealthInsuredPerson_Assistance) {
            this.Patient_Detail_HealthInsuredPerson_Assistance = Patient_Detail_HealthInsuredPerson_Assistance;
        }

        public String getPatient_Detail_PublicInsurer_Number() {
            return Patient_Detail_PublicInsurer_Number;
        }

        public void setPatient_Detail_PublicInsurer_Number(String Patient_Detail_PublicInsurer_Number) {
            this.Patient_Detail_PublicInsurer_Number = Patient_Detail_PublicInsurer_Number;
        }

        public String getPatient_Detail_PublicInsuredPerson_Number() {
            return Patient_Detail_PublicInsuredPerson_Number;
        }

        public void setPatient_Detail_PublicInsuredPerson_Number(String Patient_Detail_PublicInsuredPerson_Number) {
            this.Patient_Detail_PublicInsuredPerson_Number = Patient_Detail_PublicInsuredPerson_Number;
        }

        public String getPatient_Detail_Accident_Insurance_Number() {
            return Patient_Detail_Accident_Insurance_Number;
        }

        public void setPatient_Detail_Accident_Insurance_Number(String Patient_Detail_Accident_Insurance_Number) {
            this.Patient_Detail_Accident_Insurance_Number = Patient_Detail_Accident_Insurance_Number;
        }

        public String getPatient_Detail_PensionCertificate_Number() {
            return Patient_Detail_PensionCertificate_Number;
        }

        public void setPatient_Detail_PensionCertificate_Number(String Patient_Detail_PensionCertificate_Number) {
            this.Patient_Detail_PensionCertificate_Number = Patient_Detail_PensionCertificate_Number;
        }

        public String getPatient_Detail_PersonalHealthRecord_Number() {
            return Patient_Detail_PersonalHealthRecord_Number;
        }

        public void setPatient_Detail_PersonalHealthRecord_Number(String Patient_Detail_PersonalHealthRecord_Number) {
            this.Patient_Detail_PersonalHealthRecord_Number = Patient_Detail_PersonalHealthRecord_Number;
        }

        public String getPatient_Detail_Perform_Day() {
            return Patient_Detail_Perform_Day;
        }

        public void setPatient_Detail_Perform_Day(String Patient_Detail_Perform_Day) {
            this.Patient_Detail_Perform_Day = Patient_Detail_Perform_Day;
        }

        public String getPatient_Detail_Accident_Target_Class() {
            return Patient_Detail_Accident_Target_Class;
        }

        public void setPatient_Detail_Accident_Target_Class(String Patient_Detail_Accident_Target_Class) {
            this.Patient_Detail_Accident_Target_Class = Patient_Detail_Accident_Target_Class;
        }

        public String getPatient_Detail_Incare_Class() {
            return Patient_Detail_Incare_Class;
        }

        public void setPatient_Detail_Incare_Class(String Patient_Detail_Incare_Class) {
            this.Patient_Detail_Incare_Class = Patient_Detail_Incare_Class;
        }

        public String getPatient_Detail_Error_Code() {
            return Patient_Detail_Error_Code;
        }

        public void setPatient_Detail_Error_Code(String Patient_Detail_Error_Code) {
            this.Patient_Detail_Error_Code = Patient_Detail_Error_Code;
        }

        public String getPatient_Detail_Error_Message() {
            return Patient_Detail_Error_Message;
        }

        public void setPatient_Detail_Error_Message(String Patient_Detail_Error_Message) {
            this.Patient_Detail_Error_Message = Patient_Detail_Error_Message;
        }

        public String getPatient_Detail_Warning() {
            return Patient_Detail_Warning;
        }

        public void setPatient_Detail_Warning(String Patient_Detail_Warning) {
            this.Patient_Detail_Warning = Patient_Detail_Warning;
        }

        public String getPatient_Detail_Warning_Message() {
            return Patient_Detail_Warning_Message;
        }

        public void setPatient_Detail_Warning_Message(String Patient_Detail_Warning_Message) {
            this.Patient_Detail_Warning_Message = Patient_Detail_Warning_Message;
        }

    }

}
