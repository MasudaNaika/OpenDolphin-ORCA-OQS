package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_claimed_managementv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_claimed_managementv3res {

    private Claimed_managementv3res claimed_managementv3res;

    public Claimed_managementv3res getClaimed_managementv3res() {
        return claimed_managementv3res;
    }

    public void setClaimed_managementv3res(Claimed_managementv3res claimed_managementv3res) {
        this.claimed_managementv3res = claimed_managementv3res;
    }

    public static class Claimed_managementv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Api_Warning_Info[] Api_Warning_Info;

        private String Reskey;

        private Patient_Information Patient_Information;

        private Error_Patient_Detail_Information[] Error_Patient_Detail_Information;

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

        public Api_Warning_Info[] getApi_Warning_Info() {
            return Api_Warning_Info;
        }

        public void setApi_Warning_Info(Api_Warning_Info[] Api_Warning_Info) {
            this.Api_Warning_Info = Api_Warning_Info;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Error_Patient_Detail_Information[] getError_Patient_Detail_Information() {
            return Error_Patient_Detail_Information;
        }

        public void setError_Patient_Detail_Information(Error_Patient_Detail_Information[] Error_Patient_Detail_Information) {
            this.Error_Patient_Detail_Information = Error_Patient_Detail_Information;
        }

    }

    public static class Api_Warning_Info {

        private String Api_Warning;

        private String Api_Warning_Message;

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

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String Perform_Month;

        private Ac_Information Ac_Information;

        private Receipt_Information Receipt_Information;

        private Local_Public_Information Local_Public_Information;

        private Patient_Detail_Information[] Patient_Detail_Information;

        private Patient_Detail_Examining_Return_Information[] Patient_Detail_Examining_Return_Information;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public Ac_Information getAc_Information() {
            return Ac_Information;
        }

        public void setAc_Information(Ac_Information Ac_Information) {
            this.Ac_Information = Ac_Information;
        }

        public Receipt_Information getReceipt_Information() {
            return Receipt_Information;
        }

        public void setReceipt_Information(Receipt_Information Receipt_Information) {
            this.Receipt_Information = Receipt_Information;
        }

        public Local_Public_Information getLocal_Public_Information() {
            return Local_Public_Information;
        }

        public void setLocal_Public_Information(Local_Public_Information Local_Public_Information) {
            this.Local_Public_Information = Local_Public_Information;
        }

        public Patient_Detail_Information[] getPatient_Detail_Information() {
            return Patient_Detail_Information;
        }

        public void setPatient_Detail_Information(Patient_Detail_Information[] Patient_Detail_Information) {
            this.Patient_Detail_Information = Patient_Detail_Information;
        }

        public Patient_Detail_Examining_Return_Information[] getPatient_Detail_Examining_Return_Information() {
            return Patient_Detail_Examining_Return_Information;
        }

        public void setPatient_Detail_Examining_Return_Information(Patient_Detail_Examining_Return_Information[] Patient_Detail_Examining_Return_Information) {
            this.Patient_Detail_Examining_Return_Information = Patient_Detail_Examining_Return_Information;
        }

    }

    public static class Error_Patient_Detail_Information {

        private String Patient_Detail_Error_Code;

        private String Patient_Detail_Error_Message;

        private String Patient_Detail_Submission_Mode;

        private String Patient_Detail_InOut;

        private String Patient_Detail_Code;

        private String Patient_Detail_Type;

        private Patient_Detail_Insurance_Information Patient_Detail_Insurance_Information;

        private Patient_Detail_Local_Public_Information Patient_Detail_Local_Public_Information;

        private Patient_Detail_Examining_Return_Information Patient_Detail_Examining_Return_Information;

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

        public String getPatient_Detail_Submission_Mode() {
            return Patient_Detail_Submission_Mode;
        }

        public void setPatient_Detail_Submission_Mode(String Patient_Detail_Submission_Mode) {
            this.Patient_Detail_Submission_Mode = Patient_Detail_Submission_Mode;
        }

        public String getPatient_Detail_InOut() {
            return Patient_Detail_InOut;
        }

        public void setPatient_Detail_InOut(String Patient_Detail_InOut) {
            this.Patient_Detail_InOut = Patient_Detail_InOut;
        }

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

        public Patient_Detail_Insurance_Information getPatient_Detail_Insurance_Information() {
            return Patient_Detail_Insurance_Information;
        }

        public void setPatient_Detail_Insurance_Information(Patient_Detail_Insurance_Information Patient_Detail_Insurance_Information) {
            this.Patient_Detail_Insurance_Information = Patient_Detail_Insurance_Information;
        }

        public Patient_Detail_Local_Public_Information getPatient_Detail_Local_Public_Information() {
            return Patient_Detail_Local_Public_Information;
        }

        public void setPatient_Detail_Local_Public_Information(Patient_Detail_Local_Public_Information Patient_Detail_Local_Public_Information) {
            this.Patient_Detail_Local_Public_Information = Patient_Detail_Local_Public_Information;
        }

        public Patient_Detail_Examining_Return_Information getPatient_Detail_Examining_Return_Information() {
            return Patient_Detail_Examining_Return_Information;
        }

        public void setPatient_Detail_Examining_Return_Information(Patient_Detail_Examining_Return_Information Patient_Detail_Examining_Return_Information) {
            this.Patient_Detail_Examining_Return_Information = Patient_Detail_Examining_Return_Information;
        }

    }

    public static class Ac_Information {

        private String Ac_Class;

        public String getAc_Class() {
            return Ac_Class;
        }

        public void setAc_Class(String Ac_Class) {
            this.Ac_Class = Ac_Class;
        }

    }

    public static class Receipt_Information {

        private String Receipt_Ac_Month;

        private String Receipt_Return_Month;

        public String getReceipt_Ac_Month() {
            return Receipt_Ac_Month;
        }

        public void setReceipt_Ac_Month(String Receipt_Ac_Month) {
            this.Receipt_Ac_Month = Receipt_Ac_Month;
        }

        public String getReceipt_Return_Month() {
            return Receipt_Return_Month;
        }

        public void setReceipt_Return_Month(String Receipt_Return_Month) {
            this.Receipt_Return_Month = Receipt_Return_Month;
        }

    }

    public static class Local_Public_Information {

        private String Local_Public_Ac_Month;

        private String Local_Public_Return_Month;

        public String getLocal_Public_Ac_Month() {
            return Local_Public_Ac_Month;
        }

        public void setLocal_Public_Ac_Month(String Local_Public_Ac_Month) {
            this.Local_Public_Ac_Month = Local_Public_Ac_Month;
        }

        public String getLocal_Public_Return_Month() {
            return Local_Public_Return_Month;
        }

        public void setLocal_Public_Return_Month(String Local_Public_Return_Month) {
            this.Local_Public_Return_Month = Local_Public_Return_Month;
        }

    }

    public static class Patient_Detail_Information {

        private String Patient_Detail_Error_Code;

        private String Patient_Detail_Error_Message;

        private String Patient_Detail_Submission_Mode;

        private String Patient_Detail_InOut;

        private String Patient_Detail_Code;

        private String Patient_Detail_Type;

        private String Patient_Detail_Ac_Class;

        private Patient_Detail_Insurance_Information Patient_Detail_Insurance_Information;

        private Patient_Detail_Local_Public_Information Patient_Detail_Local_Public_Information;

        private Patient_Detail_Examining_Return_Information Patient_Detail_Examining_Return_Information;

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

        public String getPatient_Detail_Submission_Mode() {
            return Patient_Detail_Submission_Mode;
        }

        public void setPatient_Detail_Submission_Mode(String Patient_Detail_Submission_Mode) {
            this.Patient_Detail_Submission_Mode = Patient_Detail_Submission_Mode;
        }

        public String getPatient_Detail_InOut() {
            return Patient_Detail_InOut;
        }

        public void setPatient_Detail_InOut(String Patient_Detail_InOut) {
            this.Patient_Detail_InOut = Patient_Detail_InOut;
        }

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

        public String getPatient_Detail_Ac_Class() {
            return Patient_Detail_Ac_Class;
        }

        public void setPatient_Detail_Ac_Class(String Patient_Detail_Ac_Class) {
            this.Patient_Detail_Ac_Class = Patient_Detail_Ac_Class;
        }

        public Patient_Detail_Insurance_Information getPatient_Detail_Insurance_Information() {
            return Patient_Detail_Insurance_Information;
        }

        public void setPatient_Detail_Insurance_Information(Patient_Detail_Insurance_Information Patient_Detail_Insurance_Information) {
            this.Patient_Detail_Insurance_Information = Patient_Detail_Insurance_Information;
        }

        public Patient_Detail_Local_Public_Information getPatient_Detail_Local_Public_Information() {
            return Patient_Detail_Local_Public_Information;
        }

        public void setPatient_Detail_Local_Public_Information(Patient_Detail_Local_Public_Information Patient_Detail_Local_Public_Information) {
            this.Patient_Detail_Local_Public_Information = Patient_Detail_Local_Public_Information;
        }

        public Patient_Detail_Examining_Return_Information getPatient_Detail_Examining_Return_Information() {
            return Patient_Detail_Examining_Return_Information;
        }

        public void setPatient_Detail_Examining_Return_Information(Patient_Detail_Examining_Return_Information Patient_Detail_Examining_Return_Information) {
            this.Patient_Detail_Examining_Return_Information = Patient_Detail_Examining_Return_Information;
        }

    }

    public static class Patient_Detail_Examining_Return_Information {

        private String Patient_Detail_Examining_Return_Return_Month;

        private String Patient_Detail_Examining_Return_Submission_Mode;

        private String Patient_Detail_Examining_Return_Submission_Sign;

        private String Patient_Detail_Examining_Return_InOut;

        private String Patient_Detail_Examining_Return_Code;

        private String Patient_Detail_Examining_Return_Type;

        private Patient_Detail_Examining_Return_Insurance_Information Patient_Detail_Examining_Return_Insurance_Information;

        private Patient_Detail_Examining_Return_Accident_Insurance_Information Patient_Detail_Examining_Return_Accident_Insurance_Information;

        private String Patient_Detail_Examining_Return_Error_Message;

        public String getPatient_Detail_Examining_Return_Return_Month() {
            return Patient_Detail_Examining_Return_Return_Month;
        }

        public void setPatient_Detail_Examining_Return_Return_Month(String Patient_Detail_Examining_Return_Return_Month) {
            this.Patient_Detail_Examining_Return_Return_Month = Patient_Detail_Examining_Return_Return_Month;
        }

        public String getPatient_Detail_Examining_Return_Submission_Mode() {
            return Patient_Detail_Examining_Return_Submission_Mode;
        }

        public void setPatient_Detail_Examining_Return_Submission_Mode(String Patient_Detail_Examining_Return_Submission_Mode) {
            this.Patient_Detail_Examining_Return_Submission_Mode = Patient_Detail_Examining_Return_Submission_Mode;
        }

        public String getPatient_Detail_Examining_Return_Submission_Sign() {
            return Patient_Detail_Examining_Return_Submission_Sign;
        }

        public void setPatient_Detail_Examining_Return_Submission_Sign(String Patient_Detail_Examining_Return_Submission_Sign) {
            this.Patient_Detail_Examining_Return_Submission_Sign = Patient_Detail_Examining_Return_Submission_Sign;
        }

        public String getPatient_Detail_Examining_Return_InOut() {
            return Patient_Detail_Examining_Return_InOut;
        }

        public void setPatient_Detail_Examining_Return_InOut(String Patient_Detail_Examining_Return_InOut) {
            this.Patient_Detail_Examining_Return_InOut = Patient_Detail_Examining_Return_InOut;
        }

        public String getPatient_Detail_Examining_Return_Code() {
            return Patient_Detail_Examining_Return_Code;
        }

        public void setPatient_Detail_Examining_Return_Code(String Patient_Detail_Examining_Return_Code) {
            this.Patient_Detail_Examining_Return_Code = Patient_Detail_Examining_Return_Code;
        }

        public String getPatient_Detail_Examining_Return_Type() {
            return Patient_Detail_Examining_Return_Type;
        }

        public void setPatient_Detail_Examining_Return_Type(String Patient_Detail_Examining_Return_Type) {
            this.Patient_Detail_Examining_Return_Type = Patient_Detail_Examining_Return_Type;
        }

        public Patient_Detail_Examining_Return_Insurance_Information getPatient_Detail_Examining_Return_Insurance_Information() {
            return Patient_Detail_Examining_Return_Insurance_Information;
        }

        public void setPatient_Detail_Examining_Return_Insurance_Information(Patient_Detail_Examining_Return_Insurance_Information Patient_Detail_Examining_Return_Insurance_Information) {
            this.Patient_Detail_Examining_Return_Insurance_Information = Patient_Detail_Examining_Return_Insurance_Information;
        }

        public Patient_Detail_Examining_Return_Accident_Insurance_Information getPatient_Detail_Examining_Return_Accident_Insurance_Information() {
            return Patient_Detail_Examining_Return_Accident_Insurance_Information;
        }

        public void setPatient_Detail_Examining_Return_Accident_Insurance_Information(Patient_Detail_Examining_Return_Accident_Insurance_Information Patient_Detail_Examining_Return_Accident_Insurance_Information) {
            this.Patient_Detail_Examining_Return_Accident_Insurance_Information = Patient_Detail_Examining_Return_Accident_Insurance_Information;
        }

        public String getPatient_Detail_Examining_Return_Error_Message() {
            return Patient_Detail_Examining_Return_Error_Message;
        }

        public void setPatient_Detail_Examining_Return_Error_Message(String Patient_Detail_Examining_Return_Error_Message) {
            this.Patient_Detail_Examining_Return_Error_Message = Patient_Detail_Examining_Return_Error_Message;
        }

    }

    public static class Patient_Detail_Insurance_Information {

        private String Patient_Detail_Receipt_Ac_Month;

        private String Patient_Detail_Receipt_Return_Month;

        private String Patient_Detail_InsuranceProvider_Id;

        private String Patient_Detail_InsuranceProvider_Class;

        private Patient_Detail_HealthInsurance_Information Patient_Detail_HealthInsurance_Information;

        private Patient_Detail_Accident_Insurance_Information Patient_Detail_Accident_Insurance_Information;

        private Patient_Detail_Liability_Insurance_Information Patient_Detail_Liability_Insurance_Information;

        private Patient_Detail_PollutionInsurance_Information Patient_Detail_PollutionInsurance_Information;

        public String getPatient_Detail_Receipt_Ac_Month() {
            return Patient_Detail_Receipt_Ac_Month;
        }

        public void setPatient_Detail_Receipt_Ac_Month(String Patient_Detail_Receipt_Ac_Month) {
            this.Patient_Detail_Receipt_Ac_Month = Patient_Detail_Receipt_Ac_Month;
        }

        public String getPatient_Detail_Receipt_Return_Month() {
            return Patient_Detail_Receipt_Return_Month;
        }

        public void setPatient_Detail_Receipt_Return_Month(String Patient_Detail_Receipt_Return_Month) {
            this.Patient_Detail_Receipt_Return_Month = Patient_Detail_Receipt_Return_Month;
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

        public Patient_Detail_HealthInsurance_Information getPatient_Detail_HealthInsurance_Information() {
            return Patient_Detail_HealthInsurance_Information;
        }

        public void setPatient_Detail_HealthInsurance_Information(Patient_Detail_HealthInsurance_Information Patient_Detail_HealthInsurance_Information) {
            this.Patient_Detail_HealthInsurance_Information = Patient_Detail_HealthInsurance_Information;
        }

        public Patient_Detail_Accident_Insurance_Information getPatient_Detail_Accident_Insurance_Information() {
            return Patient_Detail_Accident_Insurance_Information;
        }

        public void setPatient_Detail_Accident_Insurance_Information(Patient_Detail_Accident_Insurance_Information Patient_Detail_Accident_Insurance_Information) {
            this.Patient_Detail_Accident_Insurance_Information = Patient_Detail_Accident_Insurance_Information;
        }

        public Patient_Detail_Liability_Insurance_Information getPatient_Detail_Liability_Insurance_Information() {
            return Patient_Detail_Liability_Insurance_Information;
        }

        public void setPatient_Detail_Liability_Insurance_Information(Patient_Detail_Liability_Insurance_Information Patient_Detail_Liability_Insurance_Information) {
            this.Patient_Detail_Liability_Insurance_Information = Patient_Detail_Liability_Insurance_Information;
        }

        public Patient_Detail_PollutionInsurance_Information getPatient_Detail_PollutionInsurance_Information() {
            return Patient_Detail_PollutionInsurance_Information;
        }

        public void setPatient_Detail_PollutionInsurance_Information(Patient_Detail_PollutionInsurance_Information Patient_Detail_PollutionInsurance_Information) {
            this.Patient_Detail_PollutionInsurance_Information = Patient_Detail_PollutionInsurance_Information;
        }

    }

    public static class Patient_Detail_Local_Public_Information {

        private String Patient_Detail_Local_Public_Ac_Month;

        private String Patient_Detail_Local_Public_Return_Month;

        private Patient_Detail_Local_PublicInsurance_Information[] Patient_Detail_Local_PublicInsurance_Information;

        public String getPatient_Detail_Local_Public_Ac_Month() {
            return Patient_Detail_Local_Public_Ac_Month;
        }

        public void setPatient_Detail_Local_Public_Ac_Month(String Patient_Detail_Local_Public_Ac_Month) {
            this.Patient_Detail_Local_Public_Ac_Month = Patient_Detail_Local_Public_Ac_Month;
        }

        public String getPatient_Detail_Local_Public_Return_Month() {
            return Patient_Detail_Local_Public_Return_Month;
        }

        public void setPatient_Detail_Local_Public_Return_Month(String Patient_Detail_Local_Public_Return_Month) {
            this.Patient_Detail_Local_Public_Return_Month = Patient_Detail_Local_Public_Return_Month;
        }

        public Patient_Detail_Local_PublicInsurance_Information[] getPatient_Detail_Local_PublicInsurance_Information() {
            return Patient_Detail_Local_PublicInsurance_Information;
        }

        public void setPatient_Detail_Local_PublicInsurance_Information(Patient_Detail_Local_PublicInsurance_Information[] Patient_Detail_Local_PublicInsurance_Information) {
            this.Patient_Detail_Local_PublicInsurance_Information = Patient_Detail_Local_PublicInsurance_Information;
        }

    }

    public static class Patient_Detail_HealthInsurance_Information {

        private String Patient_Detail_InsuranceProvider_Number;

        private String Patient_Detail_HealthInsuredPerson_Symbol;

        private String Patient_Detail_HealthInsuredPerson_Number;

        private String Patient_Detail_HealthInsuredPerson_Assistance;

        private String Patient_Detail_Accident_Target_Class;

        private String Patient_Detail_Incare_Class;

        private Patient_Detail_PublicInsurance_Information[] Patient_Detail_PublicInsurance_Information;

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

        public Patient_Detail_PublicInsurance_Information[] getPatient_Detail_PublicInsurance_Information() {
            return Patient_Detail_PublicInsurance_Information;
        }

        public void setPatient_Detail_PublicInsurance_Information(Patient_Detail_PublicInsurance_Information[] Patient_Detail_PublicInsurance_Information) {
            this.Patient_Detail_PublicInsurance_Information = Patient_Detail_PublicInsurance_Information;
        }

    }

    public static class Patient_Detail_Accident_Insurance_Information {

        private String Patient_Detail_Accident_Insurance;

        private String Patient_Detail_Accident_Insurance_Number;

        private String Patient_Detail_PensionCertificate_Number;

        private String Patient_Detail_Accident_Class;

        private String Patient_Detail_PersonalHealthRecord_Number;

        private String Patient_Detail_D_Code;

        private String Patient_Detail_Perform_Date;

        private String Patient_Detail_Disease_Location;

        private String Patient_Detail_Accident_StartDate;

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

        public String getPatient_Detail_D_Code() {
            return Patient_Detail_D_Code;
        }

        public void setPatient_Detail_D_Code(String Patient_Detail_D_Code) {
            this.Patient_Detail_D_Code = Patient_Detail_D_Code;
        }

        public String getPatient_Detail_Perform_Date() {
            return Patient_Detail_Perform_Date;
        }

        public void setPatient_Detail_Perform_Date(String Patient_Detail_Perform_Date) {
            this.Patient_Detail_Perform_Date = Patient_Detail_Perform_Date;
        }

        public String getPatient_Detail_Disease_Location() {
            return Patient_Detail_Disease_Location;
        }

        public void setPatient_Detail_Disease_Location(String Patient_Detail_Disease_Location) {
            this.Patient_Detail_Disease_Location = Patient_Detail_Disease_Location;
        }

        public String getPatient_Detail_Accident_StartDate() {
            return Patient_Detail_Accident_StartDate;
        }

        public void setPatient_Detail_Accident_StartDate(String Patient_Detail_Accident_StartDate) {
            this.Patient_Detail_Accident_StartDate = Patient_Detail_Accident_StartDate;
        }

    }

    public static class Patient_Detail_Liability_Insurance_Information {

        private String Patient_Detail_Liability_Disease_Location;

        private String Patient_Detail_Liability_Form_Style;

        private String Patient_Detail_Liability_StartDate;

        public String getPatient_Detail_Liability_Disease_Location() {
            return Patient_Detail_Liability_Disease_Location;
        }

        public void setPatient_Detail_Liability_Disease_Location(String Patient_Detail_Liability_Disease_Location) {
            this.Patient_Detail_Liability_Disease_Location = Patient_Detail_Liability_Disease_Location;
        }

        public String getPatient_Detail_Liability_Form_Style() {
            return Patient_Detail_Liability_Form_Style;
        }

        public void setPatient_Detail_Liability_Form_Style(String Patient_Detail_Liability_Form_Style) {
            this.Patient_Detail_Liability_Form_Style = Patient_Detail_Liability_Form_Style;
        }

        public String getPatient_Detail_Liability_StartDate() {
            return Patient_Detail_Liability_StartDate;
        }

        public void setPatient_Detail_Liability_StartDate(String Patient_Detail_Liability_StartDate) {
            this.Patient_Detail_Liability_StartDate = Patient_Detail_Liability_StartDate;
        }

    }

    public static class Patient_Detail_PollutionInsurance_Information {

        private String Patient_Detail_PollutionInsuredPerson_Symbol;

        private String Patient_Detail_PollutionInsuredPerson_Number;

        public String getPatient_Detail_PollutionInsuredPerson_Symbol() {
            return Patient_Detail_PollutionInsuredPerson_Symbol;
        }

        public void setPatient_Detail_PollutionInsuredPerson_Symbol(String Patient_Detail_PollutionInsuredPerson_Symbol) {
            this.Patient_Detail_PollutionInsuredPerson_Symbol = Patient_Detail_PollutionInsuredPerson_Symbol;
        }

        public String getPatient_Detail_PollutionInsuredPerson_Number() {
            return Patient_Detail_PollutionInsuredPerson_Number;
        }

        public void setPatient_Detail_PollutionInsuredPerson_Number(String Patient_Detail_PollutionInsuredPerson_Number) {
            this.Patient_Detail_PollutionInsuredPerson_Number = Patient_Detail_PollutionInsuredPerson_Number;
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

    public static class Patient_Detail_Local_PublicInsurance_Information {

        private String Patient_Detail_Local_PublicInsurance_Id;

        private String Patient_Detail_Local_PublicInsurance_Class;

        private String Patient_Detail_Local_PublicInsurer_Number;

        private String Patient_Detail_Local_PublicInsuredPerson_Number;

        public String getPatient_Detail_Local_PublicInsurance_Id() {
            return Patient_Detail_Local_PublicInsurance_Id;
        }

        public void setPatient_Detail_Local_PublicInsurance_Id(String Patient_Detail_Local_PublicInsurance_Id) {
            this.Patient_Detail_Local_PublicInsurance_Id = Patient_Detail_Local_PublicInsurance_Id;
        }

        public String getPatient_Detail_Local_PublicInsurance_Class() {
            return Patient_Detail_Local_PublicInsurance_Class;
        }

        public void setPatient_Detail_Local_PublicInsurance_Class(String Patient_Detail_Local_PublicInsurance_Class) {
            this.Patient_Detail_Local_PublicInsurance_Class = Patient_Detail_Local_PublicInsurance_Class;
        }

        public String getPatient_Detail_Local_PublicInsurer_Number() {
            return Patient_Detail_Local_PublicInsurer_Number;
        }

        public void setPatient_Detail_Local_PublicInsurer_Number(String Patient_Detail_Local_PublicInsurer_Number) {
            this.Patient_Detail_Local_PublicInsurer_Number = Patient_Detail_Local_PublicInsurer_Number;
        }

        public String getPatient_Detail_Local_PublicInsuredPerson_Number() {
            return Patient_Detail_Local_PublicInsuredPerson_Number;
        }

        public void setPatient_Detail_Local_PublicInsuredPerson_Number(String Patient_Detail_Local_PublicInsuredPerson_Number) {
            this.Patient_Detail_Local_PublicInsuredPerson_Number = Patient_Detail_Local_PublicInsuredPerson_Number;
        }

    }

    public static class Patient_Detail_Examining_Return_Insurance_Information {

        private String Patient_Detail_Examining_Return_InsuranceProvider_Number;

        private String Patient_Detail_Examining_Return_HealthInsuredPerson_Symbol;

        private String Patient_Detail_Examining_Return_HealthInsuredPerson_Number;

        private String Patient_Detail_Examining_Return_Accident_Target_Class;

        private String Patient_Detail_Examining_Return_Incare_Class;

        private Patient_Detail_Examining_Return_PublicInsurance_Information[] Patient_Detail_Examining_Return_PublicInsurance_Information;

        public String getPatient_Detail_Examining_Return_InsuranceProvider_Number() {
            return Patient_Detail_Examining_Return_InsuranceProvider_Number;
        }

        public void setPatient_Detail_Examining_Return_InsuranceProvider_Number(String Patient_Detail_Examining_Return_InsuranceProvider_Number) {
            this.Patient_Detail_Examining_Return_InsuranceProvider_Number = Patient_Detail_Examining_Return_InsuranceProvider_Number;
        }

        public String getPatient_Detail_Examining_Return_HealthInsuredPerson_Symbol() {
            return Patient_Detail_Examining_Return_HealthInsuredPerson_Symbol;
        }

        public void setPatient_Detail_Examining_Return_HealthInsuredPerson_Symbol(String Patient_Detail_Examining_Return_HealthInsuredPerson_Symbol) {
            this.Patient_Detail_Examining_Return_HealthInsuredPerson_Symbol = Patient_Detail_Examining_Return_HealthInsuredPerson_Symbol;
        }

        public String getPatient_Detail_Examining_Return_HealthInsuredPerson_Number() {
            return Patient_Detail_Examining_Return_HealthInsuredPerson_Number;
        }

        public void setPatient_Detail_Examining_Return_HealthInsuredPerson_Number(String Patient_Detail_Examining_Return_HealthInsuredPerson_Number) {
            this.Patient_Detail_Examining_Return_HealthInsuredPerson_Number = Patient_Detail_Examining_Return_HealthInsuredPerson_Number;
        }

        public String getPatient_Detail_Examining_Return_Accident_Target_Class() {
            return Patient_Detail_Examining_Return_Accident_Target_Class;
        }

        public void setPatient_Detail_Examining_Return_Accident_Target_Class(String Patient_Detail_Examining_Return_Accident_Target_Class) {
            this.Patient_Detail_Examining_Return_Accident_Target_Class = Patient_Detail_Examining_Return_Accident_Target_Class;
        }

        public String getPatient_Detail_Examining_Return_Incare_Class() {
            return Patient_Detail_Examining_Return_Incare_Class;
        }

        public void setPatient_Detail_Examining_Return_Incare_Class(String Patient_Detail_Examining_Return_Incare_Class) {
            this.Patient_Detail_Examining_Return_Incare_Class = Patient_Detail_Examining_Return_Incare_Class;
        }

        public Patient_Detail_Examining_Return_PublicInsurance_Information[] getPatient_Detail_Examining_Return_PublicInsurance_Information() {
            return Patient_Detail_Examining_Return_PublicInsurance_Information;
        }

        public void setPatient_Detail_Examining_Return_PublicInsurance_Information(Patient_Detail_Examining_Return_PublicInsurance_Information[] Patient_Detail_Examining_Return_PublicInsurance_Information) {
            this.Patient_Detail_Examining_Return_PublicInsurance_Information = Patient_Detail_Examining_Return_PublicInsurance_Information;
        }

    }

    public static class Patient_Detail_Examining_Return_Accident_Insurance_Information {

        private String Patient_Detail_Examining_Return_Accident_Insurance;

        private String Patient_Detail_Examining_Return_Accident_Insurance_Number;

        private String Patient_Detail_Examining_Return_PensionCertificate_Number;

        private String Patient_Detail_Examining_Return_Accident_Class;

        public String getPatient_Detail_Examining_Return_Accident_Insurance() {
            return Patient_Detail_Examining_Return_Accident_Insurance;
        }

        public void setPatient_Detail_Examining_Return_Accident_Insurance(String Patient_Detail_Examining_Return_Accident_Insurance) {
            this.Patient_Detail_Examining_Return_Accident_Insurance = Patient_Detail_Examining_Return_Accident_Insurance;
        }

        public String getPatient_Detail_Examining_Return_Accident_Insurance_Number() {
            return Patient_Detail_Examining_Return_Accident_Insurance_Number;
        }

        public void setPatient_Detail_Examining_Return_Accident_Insurance_Number(String Patient_Detail_Examining_Return_Accident_Insurance_Number) {
            this.Patient_Detail_Examining_Return_Accident_Insurance_Number = Patient_Detail_Examining_Return_Accident_Insurance_Number;
        }

        public String getPatient_Detail_Examining_Return_PensionCertificate_Number() {
            return Patient_Detail_Examining_Return_PensionCertificate_Number;
        }

        public void setPatient_Detail_Examining_Return_PensionCertificate_Number(String Patient_Detail_Examining_Return_PensionCertificate_Number) {
            this.Patient_Detail_Examining_Return_PensionCertificate_Number = Patient_Detail_Examining_Return_PensionCertificate_Number;
        }

        public String getPatient_Detail_Examining_Return_Accident_Class() {
            return Patient_Detail_Examining_Return_Accident_Class;
        }

        public void setPatient_Detail_Examining_Return_Accident_Class(String Patient_Detail_Examining_Return_Accident_Class) {
            this.Patient_Detail_Examining_Return_Accident_Class = Patient_Detail_Examining_Return_Accident_Class;
        }

    }

    public static class Patient_Detail_Examining_Return_PublicInsurance_Information {

        private String Patient_Detail_Examining_Return_PublicInsurer_Number;

        private String Patient_Detail_Examining_Return_PublicInsuredPerson_Number;

        public String getPatient_Detail_Examining_Return_PublicInsurer_Number() {
            return Patient_Detail_Examining_Return_PublicInsurer_Number;
        }

        public void setPatient_Detail_Examining_Return_PublicInsurer_Number(String Patient_Detail_Examining_Return_PublicInsurer_Number) {
            this.Patient_Detail_Examining_Return_PublicInsurer_Number = Patient_Detail_Examining_Return_PublicInsurer_Number;
        }

        public String getPatient_Detail_Examining_Return_PublicInsuredPerson_Number() {
            return Patient_Detail_Examining_Return_PublicInsuredPerson_Number;
        }

        public void setPatient_Detail_Examining_Return_PublicInsuredPerson_Number(String Patient_Detail_Examining_Return_PublicInsuredPerson_Number) {
            this.Patient_Detail_Examining_Return_PublicInsuredPerson_Number = Patient_Detail_Examining_Return_PublicInsuredPerson_Number;
        }

    }

}
