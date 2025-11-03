package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_patient_makev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_receiptdata_patient_makev3res {

    private Receiptdata_patient_makev3res receiptdata_patient_makev3res;

    public Receiptdata_patient_makev3res getReceiptdata_patient_makev3res() {
        return receiptdata_patient_makev3res;
    }

    public void setReceiptdata_patient_makev3res(Receiptdata_patient_makev3res receiptdata_patient_makev3res) {
        this.receiptdata_patient_makev3res = receiptdata_patient_makev3res;
    }

    public static class Receiptdata_patient_makev3res {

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

        private String Err_Patient_Information_Overflow;

        private Err_Patient_Information[] Err_Patient_Information;

        private String Selection_Patient_Information_Overflow;

        private Selection_Patient_Information[] Selection_Patient_Information;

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

        public String getErr_Patient_Information_Overflow() {
            return Err_Patient_Information_Overflow;
        }

        public void setErr_Patient_Information_Overflow(String Err_Patient_Information_Overflow) {
            this.Err_Patient_Information_Overflow = Err_Patient_Information_Overflow;
        }

        public Err_Patient_Information[] getErr_Patient_Information() {
            return Err_Patient_Information;
        }

        public void setErr_Patient_Information(Err_Patient_Information[] Err_Patient_Information) {
            this.Err_Patient_Information = Err_Patient_Information;
        }

        public String getSelection_Patient_Information_Overflow() {
            return Selection_Patient_Information_Overflow;
        }

        public void setSelection_Patient_Information_Overflow(String Selection_Patient_Information_Overflow) {
            this.Selection_Patient_Information_Overflow = Selection_Patient_Information_Overflow;
        }

        public Selection_Patient_Information[] getSelection_Patient_Information() {
            return Selection_Patient_Information;
        }

        public void setSelection_Patient_Information(Selection_Patient_Information[] Selection_Patient_Information) {
            this.Selection_Patient_Information = Selection_Patient_Information;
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

        private String Err_Patient_Item_Position;

        private String Err_Patient_ID;

        private String Err_Patient_Perform_Month;

        private String Err_Patient_InOut;

        private String Err_Patient_Error_Code;

        private String Err_Patient_Error_Message;

        private Err_Patient_Detail_Information[] Err_Patient_Detail_Information;

        public String getErr_Patient_Item_Position() {
            return Err_Patient_Item_Position;
        }

        public void setErr_Patient_Item_Position(String Err_Patient_Item_Position) {
            this.Err_Patient_Item_Position = Err_Patient_Item_Position;
        }

        public String getErr_Patient_ID() {
            return Err_Patient_ID;
        }

        public void setErr_Patient_ID(String Err_Patient_ID) {
            this.Err_Patient_ID = Err_Patient_ID;
        }

        public String getErr_Patient_Perform_Month() {
            return Err_Patient_Perform_Month;
        }

        public void setErr_Patient_Perform_Month(String Err_Patient_Perform_Month) {
            this.Err_Patient_Perform_Month = Err_Patient_Perform_Month;
        }

        public String getErr_Patient_InOut() {
            return Err_Patient_InOut;
        }

        public void setErr_Patient_InOut(String Err_Patient_InOut) {
            this.Err_Patient_InOut = Err_Patient_InOut;
        }

        public String getErr_Patient_Error_Code() {
            return Err_Patient_Error_Code;
        }

        public void setErr_Patient_Error_Code(String Err_Patient_Error_Code) {
            this.Err_Patient_Error_Code = Err_Patient_Error_Code;
        }

        public String getErr_Patient_Error_Message() {
            return Err_Patient_Error_Message;
        }

        public void setErr_Patient_Error_Message(String Err_Patient_Error_Message) {
            this.Err_Patient_Error_Message = Err_Patient_Error_Message;
        }

        public Err_Patient_Detail_Information[] getErr_Patient_Detail_Information() {
            return Err_Patient_Detail_Information;
        }

        public void setErr_Patient_Detail_Information(Err_Patient_Detail_Information[] Err_Patient_Detail_Information) {
            this.Err_Patient_Detail_Information = Err_Patient_Detail_Information;
        }

    }

    public static class Selection_Patient_Information {

        private String Selection_Patient_Item_Position;

        private String Selection_Patient_ID;

        private String Selection_Patient_Perform_Month;

        private String Selection_Patient_InOut;

        private Selection_Patient_Detail_Information[] Selection_Patient_Detail_Information;

        public String getSelection_Patient_Item_Position() {
            return Selection_Patient_Item_Position;
        }

        public void setSelection_Patient_Item_Position(String Selection_Patient_Item_Position) {
            this.Selection_Patient_Item_Position = Selection_Patient_Item_Position;
        }

        public String getSelection_Patient_ID() {
            return Selection_Patient_ID;
        }

        public void setSelection_Patient_ID(String Selection_Patient_ID) {
            this.Selection_Patient_ID = Selection_Patient_ID;
        }

        public String getSelection_Patient_Perform_Month() {
            return Selection_Patient_Perform_Month;
        }

        public void setSelection_Patient_Perform_Month(String Selection_Patient_Perform_Month) {
            this.Selection_Patient_Perform_Month = Selection_Patient_Perform_Month;
        }

        public String getSelection_Patient_InOut() {
            return Selection_Patient_InOut;
        }

        public void setSelection_Patient_InOut(String Selection_Patient_InOut) {
            this.Selection_Patient_InOut = Selection_Patient_InOut;
        }

        public Selection_Patient_Detail_Information[] getSelection_Patient_Detail_Information() {
            return Selection_Patient_Detail_Information;
        }

        public void setSelection_Patient_Detail_Information(Selection_Patient_Detail_Information[] Selection_Patient_Detail_Information) {
            this.Selection_Patient_Detail_Information = Selection_Patient_Detail_Information;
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

        private String Err_Patient_Detail_Item_Position;

        private String Err_Patient_Detail_Code;

        private String Err_Patient_Detail_Type;

        private String Err_Patient_Detail_InOut;

        private String Err_Patient_Detail_InsuranceProvider_Id;

        private String Err_Patient_Detail_InsuranceProvider_Class;

        private String Err_Patient_Detail_InsuranceProvider_Number;

        private String Err_Patient_Detail_HealthInsuredPerson_Symbol;

        private String Err_Patient_Detail_HealthInsuredPerson_Number;

        private String Err_Patient_Detail_HealthInsuredPerson_Assistance;

        private Err_Patient_Detail_PublicInsurance_Information[] Err_Patient_Detail_PublicInsurance_Information;

        private String Err_Patient_Detail_Accident_Target_Class;

        private String Err_Patient_Detail_Incare_Class;

        /**
         * Err_Patient_Detail_Disease_Location varchar(100);
         */
        private String Err_Patient_Detail_Accident_Insurance;

        private String Err_Patient_Detail_Accident_Insurance_Number;

        private String Err_Patient_Detail_PensionCertificate_Number;

        private String Err_Patient_Detail_Accident_Class;

        private String Err_Patient_Detail_PersonalHealthRecord_Number;

        private String Err_Patient_Detail_Perform_Day;

        private String Err_Patient_Detail_Error_Code;

        private String Err_Patient_Detail_Error_Message;

        public String getErr_Patient_Detail_Item_Position() {
            return Err_Patient_Detail_Item_Position;
        }

        public void setErr_Patient_Detail_Item_Position(String Err_Patient_Detail_Item_Position) {
            this.Err_Patient_Detail_Item_Position = Err_Patient_Detail_Item_Position;
        }

        public String getErr_Patient_Detail_Code() {
            return Err_Patient_Detail_Code;
        }

        public void setErr_Patient_Detail_Code(String Err_Patient_Detail_Code) {
            this.Err_Patient_Detail_Code = Err_Patient_Detail_Code;
        }

        public String getErr_Patient_Detail_Type() {
            return Err_Patient_Detail_Type;
        }

        public void setErr_Patient_Detail_Type(String Err_Patient_Detail_Type) {
            this.Err_Patient_Detail_Type = Err_Patient_Detail_Type;
        }

        public String getErr_Patient_Detail_InOut() {
            return Err_Patient_Detail_InOut;
        }

        public void setErr_Patient_Detail_InOut(String Err_Patient_Detail_InOut) {
            this.Err_Patient_Detail_InOut = Err_Patient_Detail_InOut;
        }

        public String getErr_Patient_Detail_InsuranceProvider_Id() {
            return Err_Patient_Detail_InsuranceProvider_Id;
        }

        public void setErr_Patient_Detail_InsuranceProvider_Id(String Err_Patient_Detail_InsuranceProvider_Id) {
            this.Err_Patient_Detail_InsuranceProvider_Id = Err_Patient_Detail_InsuranceProvider_Id;
        }

        public String getErr_Patient_Detail_InsuranceProvider_Class() {
            return Err_Patient_Detail_InsuranceProvider_Class;
        }

        public void setErr_Patient_Detail_InsuranceProvider_Class(String Err_Patient_Detail_InsuranceProvider_Class) {
            this.Err_Patient_Detail_InsuranceProvider_Class = Err_Patient_Detail_InsuranceProvider_Class;
        }

        public String getErr_Patient_Detail_InsuranceProvider_Number() {
            return Err_Patient_Detail_InsuranceProvider_Number;
        }

        public void setErr_Patient_Detail_InsuranceProvider_Number(String Err_Patient_Detail_InsuranceProvider_Number) {
            this.Err_Patient_Detail_InsuranceProvider_Number = Err_Patient_Detail_InsuranceProvider_Number;
        }

        public String getErr_Patient_Detail_HealthInsuredPerson_Symbol() {
            return Err_Patient_Detail_HealthInsuredPerson_Symbol;
        }

        public void setErr_Patient_Detail_HealthInsuredPerson_Symbol(String Err_Patient_Detail_HealthInsuredPerson_Symbol) {
            this.Err_Patient_Detail_HealthInsuredPerson_Symbol = Err_Patient_Detail_HealthInsuredPerson_Symbol;
        }

        public String getErr_Patient_Detail_HealthInsuredPerson_Number() {
            return Err_Patient_Detail_HealthInsuredPerson_Number;
        }

        public void setErr_Patient_Detail_HealthInsuredPerson_Number(String Err_Patient_Detail_HealthInsuredPerson_Number) {
            this.Err_Patient_Detail_HealthInsuredPerson_Number = Err_Patient_Detail_HealthInsuredPerson_Number;
        }

        public String getErr_Patient_Detail_HealthInsuredPerson_Assistance() {
            return Err_Patient_Detail_HealthInsuredPerson_Assistance;
        }

        public void setErr_Patient_Detail_HealthInsuredPerson_Assistance(String Err_Patient_Detail_HealthInsuredPerson_Assistance) {
            this.Err_Patient_Detail_HealthInsuredPerson_Assistance = Err_Patient_Detail_HealthInsuredPerson_Assistance;
        }

        public Err_Patient_Detail_PublicInsurance_Information[] getErr_Patient_Detail_PublicInsurance_Information() {
            return Err_Patient_Detail_PublicInsurance_Information;
        }

        public void setErr_Patient_Detail_PublicInsurance_Information(Err_Patient_Detail_PublicInsurance_Information[] Err_Patient_Detail_PublicInsurance_Information) {
            this.Err_Patient_Detail_PublicInsurance_Information = Err_Patient_Detail_PublicInsurance_Information;
        }

        public String getErr_Patient_Detail_Accident_Target_Class() {
            return Err_Patient_Detail_Accident_Target_Class;
        }

        public void setErr_Patient_Detail_Accident_Target_Class(String Err_Patient_Detail_Accident_Target_Class) {
            this.Err_Patient_Detail_Accident_Target_Class = Err_Patient_Detail_Accident_Target_Class;
        }

        public String getErr_Patient_Detail_Incare_Class() {
            return Err_Patient_Detail_Incare_Class;
        }

        public void setErr_Patient_Detail_Incare_Class(String Err_Patient_Detail_Incare_Class) {
            this.Err_Patient_Detail_Incare_Class = Err_Patient_Detail_Incare_Class;
        }

        public String getErr_Patient_Detail_Accident_Insurance() {
            return Err_Patient_Detail_Accident_Insurance;
        }

        public void setErr_Patient_Detail_Accident_Insurance(String Err_Patient_Detail_Accident_Insurance) {
            this.Err_Patient_Detail_Accident_Insurance = Err_Patient_Detail_Accident_Insurance;
        }

        public String getErr_Patient_Detail_Accident_Insurance_Number() {
            return Err_Patient_Detail_Accident_Insurance_Number;
        }

        public void setErr_Patient_Detail_Accident_Insurance_Number(String Err_Patient_Detail_Accident_Insurance_Number) {
            this.Err_Patient_Detail_Accident_Insurance_Number = Err_Patient_Detail_Accident_Insurance_Number;
        }

        public String getErr_Patient_Detail_PensionCertificate_Number() {
            return Err_Patient_Detail_PensionCertificate_Number;
        }

        public void setErr_Patient_Detail_PensionCertificate_Number(String Err_Patient_Detail_PensionCertificate_Number) {
            this.Err_Patient_Detail_PensionCertificate_Number = Err_Patient_Detail_PensionCertificate_Number;
        }

        public String getErr_Patient_Detail_Accident_Class() {
            return Err_Patient_Detail_Accident_Class;
        }

        public void setErr_Patient_Detail_Accident_Class(String Err_Patient_Detail_Accident_Class) {
            this.Err_Patient_Detail_Accident_Class = Err_Patient_Detail_Accident_Class;
        }

        public String getErr_Patient_Detail_PersonalHealthRecord_Number() {
            return Err_Patient_Detail_PersonalHealthRecord_Number;
        }

        public void setErr_Patient_Detail_PersonalHealthRecord_Number(String Err_Patient_Detail_PersonalHealthRecord_Number) {
            this.Err_Patient_Detail_PersonalHealthRecord_Number = Err_Patient_Detail_PersonalHealthRecord_Number;
        }

        public String getErr_Patient_Detail_Perform_Day() {
            return Err_Patient_Detail_Perform_Day;
        }

        public void setErr_Patient_Detail_Perform_Day(String Err_Patient_Detail_Perform_Day) {
            this.Err_Patient_Detail_Perform_Day = Err_Patient_Detail_Perform_Day;
        }

        public String getErr_Patient_Detail_Error_Code() {
            return Err_Patient_Detail_Error_Code;
        }

        public void setErr_Patient_Detail_Error_Code(String Err_Patient_Detail_Error_Code) {
            this.Err_Patient_Detail_Error_Code = Err_Patient_Detail_Error_Code;
        }

        public String getErr_Patient_Detail_Error_Message() {
            return Err_Patient_Detail_Error_Message;
        }

        public void setErr_Patient_Detail_Error_Message(String Err_Patient_Detail_Error_Message) {
            this.Err_Patient_Detail_Error_Message = Err_Patient_Detail_Error_Message;
        }

    }

    public static class Err_Patient_Detail_PublicInsurance_Information {

        private String Err_Patient_Detail_PublicInsurance_Id;

        private String Err_Patient_Detail_PublicInsurance_Class;

        private String Err_Patient_Detail_PublicInsurer_Number;

        private String Err_Patient_Detail_PublicInsuredPerson_Number;

        public String getErr_Patient_Detail_PublicInsurance_Id() {
            return Err_Patient_Detail_PublicInsurance_Id;
        }

        public void setErr_Patient_Detail_PublicInsurance_Id(String Err_Patient_Detail_PublicInsurance_Id) {
            this.Err_Patient_Detail_PublicInsurance_Id = Err_Patient_Detail_PublicInsurance_Id;
        }

        public String getErr_Patient_Detail_PublicInsurance_Class() {
            return Err_Patient_Detail_PublicInsurance_Class;
        }

        public void setErr_Patient_Detail_PublicInsurance_Class(String Err_Patient_Detail_PublicInsurance_Class) {
            this.Err_Patient_Detail_PublicInsurance_Class = Err_Patient_Detail_PublicInsurance_Class;
        }

        public String getErr_Patient_Detail_PublicInsurer_Number() {
            return Err_Patient_Detail_PublicInsurer_Number;
        }

        public void setErr_Patient_Detail_PublicInsurer_Number(String Err_Patient_Detail_PublicInsurer_Number) {
            this.Err_Patient_Detail_PublicInsurer_Number = Err_Patient_Detail_PublicInsurer_Number;
        }

        public String getErr_Patient_Detail_PublicInsuredPerson_Number() {
            return Err_Patient_Detail_PublicInsuredPerson_Number;
        }

        public void setErr_Patient_Detail_PublicInsuredPerson_Number(String Err_Patient_Detail_PublicInsuredPerson_Number) {
            this.Err_Patient_Detail_PublicInsuredPerson_Number = Err_Patient_Detail_PublicInsuredPerson_Number;
        }

    }

    public static class Selection_Patient_Detail_Information {

        private String Selection_Patient_Detail_Item_Position;

        private Selection_Receipt_Detail_Information[] Selection_Receipt_Detail_Information;

        public String getSelection_Patient_Detail_Item_Position() {
            return Selection_Patient_Detail_Item_Position;
        }

        public void setSelection_Patient_Detail_Item_Position(String Selection_Patient_Detail_Item_Position) {
            this.Selection_Patient_Detail_Item_Position = Selection_Patient_Detail_Item_Position;
        }

        public Selection_Receipt_Detail_Information[] getSelection_Receipt_Detail_Information() {
            return Selection_Receipt_Detail_Information;
        }

        public void setSelection_Receipt_Detail_Information(Selection_Receipt_Detail_Information[] Selection_Receipt_Detail_Information) {
            this.Selection_Receipt_Detail_Information = Selection_Receipt_Detail_Information;
        }

    }

    public static class Selection_Receipt_Detail_Information {

        private String Patient_Detail_Code;

        private String Patient_Detail_Type;

        private String Patient_Detail_InOut;

        private String Patient_Detail_InsuranceProvider_Id;

        private String Patient_Detail_InsuranceProvider_Class;

        private String Patient_Detail_InsuranceProvider_Number;

        private String Patient_Detail_HealthInsuredPerson_Symbol;

        private String Patient_Detail_HealthInsuredPerson_Number;

        private String Patient_Detail_HealthInsuredPerson_Assistance;

        private Patient_Detail_PublicInsurance_Information[] Patient_Detail_PublicInsurance_Information;

        private String Patient_Detail_Accident_Target_Class;

        private String Patient_Detail_Incare_Class;

        /**
         * Patient_Detail_Disease_Location varchar(100);
         */
        private String Patient_Detail_Accident_Insurance;

        private String Patient_Detail_Accident_Insurance_Number;

        private String Patient_Detail_PensionCertificate_Number;

        private String Patient_Detail_Accident_Class;

        private String Patient_Detail_PersonalHealthRecord_Number;

        private String Patient_Detail_Perform_Day;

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

        public String getPatient_Detail_InsuranceProvider_Id() {
            return Patient_Detail_InsuranceProvider_Id;
        }

        public void setPatient_Detail_InsuranceProvider_Id(String Patient_Detail_InsuranceProvider_Id) {
            this.Patient_Detail_InsuranceProvider_Id = Patient_Detail_InsuranceProvider_Id;
        }

        public String getPatient_Detail_InsuranceProvider_Class() {
            return Patient_Detail_InsuranceProvider_Class;
        }

        public void setPatient_Detail_InsuranceProvider_Class(String Patient_Detail_InsuranceProvider_Class) {
            this.Patient_Detail_InsuranceProvider_Class = Patient_Detail_InsuranceProvider_Class;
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

        public Patient_Detail_PublicInsurance_Information[] getPatient_Detail_PublicInsurance_Information() {
            return Patient_Detail_PublicInsurance_Information;
        }

        public void setPatient_Detail_PublicInsurance_Information(Patient_Detail_PublicInsurance_Information[] Patient_Detail_PublicInsurance_Information) {
            this.Patient_Detail_PublicInsurance_Information = Patient_Detail_PublicInsurance_Information;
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

        public String getPatient_Detail_Accident_Insurance() {
            return Patient_Detail_Accident_Insurance;
        }

        public void setPatient_Detail_Accident_Insurance(String Patient_Detail_Accident_Insurance) {
            this.Patient_Detail_Accident_Insurance = Patient_Detail_Accident_Insurance;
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

        public String getPatient_Detail_Accident_Class() {
            return Patient_Detail_Accident_Class;
        }

        public void setPatient_Detail_Accident_Class(String Patient_Detail_Accident_Class) {
            this.Patient_Detail_Accident_Class = Patient_Detail_Accident_Class;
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

    public static class Patient_Detail_PublicInsurance_Information {

        private String Patient_Detail_PublicInsurance_Id;

        private String Patient_Detail_PublicInsurance_Class;

        private String Patient_Detail_PublicInsurer_Number;

        private String Patient_Detail_PublicInsuredPerson_Number;

        public String getPatient_Detail_PublicInsurance_Id() {
            return Patient_Detail_PublicInsurance_Id;
        }

        public void setPatient_Detail_PublicInsurance_Id(String Patient_Detail_PublicInsurance_Id) {
            this.Patient_Detail_PublicInsurance_Id = Patient_Detail_PublicInsurance_Id;
        }

        public String getPatient_Detail_PublicInsurance_Class() {
            return Patient_Detail_PublicInsurance_Class;
        }

        public void setPatient_Detail_PublicInsurance_Class(String Patient_Detail_PublicInsurance_Class) {
            this.Patient_Detail_PublicInsurance_Class = Patient_Detail_PublicInsurance_Class;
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

    }

}
