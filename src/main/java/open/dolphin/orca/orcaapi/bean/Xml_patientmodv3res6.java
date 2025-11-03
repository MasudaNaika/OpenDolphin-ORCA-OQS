package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res6.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res6 {

    private Patientmodv3res6 patientmodv3res6;

    public Patientmodv3res6 getPatientmodv3res6() {
        return patientmodv3res6;
    }

    public void setPatientmodv3res6(Patientmodv3res6 patientmodv3res6) {
        this.patientmodv3res6 = patientmodv3res6;
    }

    public static class Patientmodv3res6 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Continue_Mode;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Patient_Information Patient_Information;

        /**
         * 介護保険者情報
         */
        private Care_Insurance_Information Care_Insurance_Information;

        /**
         * 要介護認定情報
         */
        private Care_Certification_Information Care_Certification_Information;

        /**
         * エラーメッセージ
         */
        private Patient_Message_Information Patient_Message_Information;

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

        public String getContinue_Mode() {
            return Continue_Mode;
        }

        public void setContinue_Mode(String Continue_Mode) {
            this.Continue_Mode = Continue_Mode;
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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Care_Insurance_Information getCare_Insurance_Information() {
            return Care_Insurance_Information;
        }

        public void setCare_Insurance_Information(Care_Insurance_Information Care_Insurance_Information) {
            this.Care_Insurance_Information = Care_Insurance_Information;
        }

        public Care_Certification_Information getCare_Certification_Information() {
            return Care_Certification_Information;
        }

        public void setCare_Certification_Information(Care_Certification_Information Care_Certification_Information) {
            this.Care_Certification_Information = Care_Certification_Information;
        }

        public Patient_Message_Information getPatient_Message_Information() {
            return Patient_Message_Information;
        }

        public void setPatient_Message_Information(Patient_Message_Information Patient_Message_Information) {
            this.Patient_Message_Information = Patient_Message_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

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

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(String BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

    }

    public static class Care_Insurance_Information {

        private Care_Insurance_Info[] Care_Insurance_Info;

        public Care_Insurance_Info[] getCare_Insurance_Info() {
            return Care_Insurance_Info;
        }

        public void setCare_Insurance_Info(Care_Insurance_Info[] Care_Insurance_Info) {
            this.Care_Insurance_Info = Care_Insurance_Info;
        }

    }

    public static class Care_Certification_Information {

        private Certification_Info[] Certification_Info;

        public Certification_Info[] getCertification_Info() {
            return Certification_Info;
        }

        public void setCertification_Info(Certification_Info[] Certification_Info) {
            this.Certification_Info = Certification_Info;
        }

    }

    public static class Patient_Message_Information {

        private Patient_Message_Info[] Patient_Message_Info;

        public Patient_Message_Info[] getPatient_Message_Info() {
            return Patient_Message_Info;
        }

        public void setPatient_Message_Info(Patient_Message_Info[] Patient_Message_Info) {
            this.Patient_Message_Info = Patient_Message_Info;
        }

    }

    public static class Care_Insurance_Info {

        /**
         * 保険者番号
         */
        private String InsuranceProvider_Number;

        /**
         * 被保険者番号
         */
        private String HealthInsuredPerson_Number;

        /**
         * 開始日
         */
        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
        }

    }

    public static class Certification_Info {

        /**
         * 要介護状態区分
         */
        private String Need_Care_State_Code;

        /**
         * 要介護状態区分名称
         */
        private String Need_Care_State;

        /**
         * 認定日付
         */
        private String Certification_Date;

        /**
         * 有効開始日
         */
        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getNeed_Care_State_Code() {
            return Need_Care_State_Code;
        }

        public void setNeed_Care_State_Code(String Need_Care_State_Code) {
            this.Need_Care_State_Code = Need_Care_State_Code;
        }

        public String getNeed_Care_State() {
            return Need_Care_State;
        }

        public void setNeed_Care_State(String Need_Care_State) {
            this.Need_Care_State = Need_Care_State;
        }

        public String getCertification_Date() {
            return Certification_Date;
        }

        public void setCertification_Date(String Certification_Date) {
            this.Certification_Date = Certification_Date;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
        }

    }

    public static class Patient_Message_Info {

        private String Patient_Result;

        private String Patient_Result_Message;

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
        }

    }

}
