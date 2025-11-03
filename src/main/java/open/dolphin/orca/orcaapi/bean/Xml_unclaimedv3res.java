package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_unclaimedv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_unclaimedv3res {

    private Unclaimedv3res unclaimedv3res;

    public Unclaimedv3res getUnclaimedv3res() {
        return unclaimedv3res;
    }

    public void setUnclaimedv3res(Unclaimedv3res unclaimedv3res) {
        this.unclaimedv3res = unclaimedv3res;
    }

    public static class Unclaimedv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Api_Result_Warning;

        private String Api_Result_Warning_Message;

        private String Reskey;

        private String Perform_Month;

        private String InOut;

        /**
         * 未請求設定患者一覧
         */
        private String Unclaimed_Patient_Information_Overflow;

        private Unclaimed_Patient_Information[] Unclaimed_Patient_Information;

        /**
         * 未請求解除設定患者一覧
         */
        private Claimed_Patient_Information[] Claimed_Patient_Information;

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

        public String getApi_Result_Warning() {
            return Api_Result_Warning;
        }

        public void setApi_Result_Warning(String Api_Result_Warning) {
            this.Api_Result_Warning = Api_Result_Warning;
        }

        public String getApi_Result_Warning_Message() {
            return Api_Result_Warning_Message;
        }

        public void setApi_Result_Warning_Message(String Api_Result_Warning_Message) {
            this.Api_Result_Warning_Message = Api_Result_Warning_Message;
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

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getUnclaimed_Patient_Information_Overflow() {
            return Unclaimed_Patient_Information_Overflow;
        }

        public void setUnclaimed_Patient_Information_Overflow(String Unclaimed_Patient_Information_Overflow) {
            this.Unclaimed_Patient_Information_Overflow = Unclaimed_Patient_Information_Overflow;
        }

        public Unclaimed_Patient_Information[] getUnclaimed_Patient_Information() {
            return Unclaimed_Patient_Information;
        }

        public void setUnclaimed_Patient_Information(Unclaimed_Patient_Information[] Unclaimed_Patient_Information) {
            this.Unclaimed_Patient_Information = Unclaimed_Patient_Information;
        }

        public Claimed_Patient_Information[] getClaimed_Patient_Information() {
            return Claimed_Patient_Information;
        }

        public void setClaimed_Patient_Information(Claimed_Patient_Information[] Claimed_Patient_Information) {
            this.Claimed_Patient_Information = Claimed_Patient_Information;
        }

    }

    public static class Unclaimed_Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String Patient_Perform_Month;

        private String Patient_Error_Code;

        private String Patient_Error_Message;

        private String Patient_Warning_Code;

        private String Patient_Warning_Message;

        /**
         * レセプト一覧
         */
        private Patient_Detail_Information[] Patient_Detail_Information;

        private String Patient_Add;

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

        public String getPatient_Perform_Month() {
            return Patient_Perform_Month;
        }

        public void setPatient_Perform_Month(String Patient_Perform_Month) {
            this.Patient_Perform_Month = Patient_Perform_Month;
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

        public String getPatient_Warning_Code() {
            return Patient_Warning_Code;
        }

        public void setPatient_Warning_Code(String Patient_Warning_Code) {
            this.Patient_Warning_Code = Patient_Warning_Code;
        }

        public String getPatient_Warning_Message() {
            return Patient_Warning_Message;
        }

        public void setPatient_Warning_Message(String Patient_Warning_Message) {
            this.Patient_Warning_Message = Patient_Warning_Message;
        }

        public Patient_Detail_Information[] getPatient_Detail_Information() {
            return Patient_Detail_Information;
        }

        public void setPatient_Detail_Information(Patient_Detail_Information[] Patient_Detail_Information) {
            this.Patient_Detail_Information = Patient_Detail_Information;
        }

        public String getPatient_Add() {
            return Patient_Add;
        }

        public void setPatient_Add(String Patient_Add) {
            this.Patient_Add = Patient_Add;
        }

    }

    public static class Claimed_Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String Patient_Perform_Month;

        private String Patient_Error_Code;

        private String Patient_Error_Message;

        /**
         * レセプト一覧
         */
        private Patient_Detail_Information[] Patient_Detail_Information;

        private String Patient_Add;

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

        public String getPatient_Perform_Month() {
            return Patient_Perform_Month;
        }

        public void setPatient_Perform_Month(String Patient_Perform_Month) {
            this.Patient_Perform_Month = Patient_Perform_Month;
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

        public Patient_Detail_Information[] getPatient_Detail_Information() {
            return Patient_Detail_Information;
        }

        public void setPatient_Detail_Information(Patient_Detail_Information[] Patient_Detail_Information) {
            this.Patient_Detail_Information = Patient_Detail_Information;
        }

        public String getPatient_Add() {
            return Patient_Add;
        }

        public void setPatient_Add(String Patient_Add) {
            this.Patient_Add = Patient_Add;
        }

    }

    public static class Patient_Detail_Information {

        private String Patient_Detail_Submission_Mode;

        /**
         * レセプト種別コード
         */
        private String Patient_Detail_Code;

        /**
         * 保険者番号
         */
        private String Patient_Detail_InsuranceProvider_Number;

        /**
         * 職務上の事由
         */
        private String Patient_Detail_HealthInsuredPerson_Assistance;

        public String getPatient_Detail_Submission_Mode() {
            return Patient_Detail_Submission_Mode;
        }

        public void setPatient_Detail_Submission_Mode(String Patient_Detail_Submission_Mode) {
            this.Patient_Detail_Submission_Mode = Patient_Detail_Submission_Mode;
        }

        public String getPatient_Detail_Code() {
            return Patient_Detail_Code;
        }

        public void setPatient_Detail_Code(String Patient_Detail_Code) {
            this.Patient_Detail_Code = Patient_Detail_Code;
        }

        public String getPatient_Detail_InsuranceProvider_Number() {
            return Patient_Detail_InsuranceProvider_Number;
        }

        public void setPatient_Detail_InsuranceProvider_Number(String Patient_Detail_InsuranceProvider_Number) {
            this.Patient_Detail_InsuranceProvider_Number = Patient_Detail_InsuranceProvider_Number;
        }

        public String getPatient_Detail_HealthInsuredPerson_Assistance() {
            return Patient_Detail_HealthInsuredPerson_Assistance;
        }

        public void setPatient_Detail_HealthInsuredPerson_Assistance(String Patient_Detail_HealthInsuredPerson_Assistance) {
            this.Patient_Detail_HealthInsuredPerson_Assistance = Patient_Detail_HealthInsuredPerson_Assistance;
        }

    }

}
