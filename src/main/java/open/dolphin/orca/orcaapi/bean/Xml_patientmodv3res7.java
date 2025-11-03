package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res7.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res7 {

    private Patientmodv3res7 patientmodv3res7;

    public Patientmodv3res7 getPatientmodv3res7() {
        return patientmodv3res7;
    }

    public void setPatientmodv3res7(Patientmodv3res7 patientmodv3res7) {
        this.patientmodv3res7 = patientmodv3res7;
    }

    public static class Patientmodv3res7 {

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
         * 患者禁忌薬剤情報
         */
        private Patient_Contra_Information Patient_Contra_Information;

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

        public Patient_Contra_Information getPatient_Contra_Information() {
            return Patient_Contra_Information;
        }

        public void setPatient_Contra_Information(Patient_Contra_Information Patient_Contra_Information) {
            this.Patient_Contra_Information = Patient_Contra_Information;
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

    public static class Patient_Contra_Information {

        private Patient_Contra_Info[] Patient_Contra_Info;

        public Patient_Contra_Info[] getPatient_Contra_Info() {
            return Patient_Contra_Info;
        }

        public void setPatient_Contra_Info(Patient_Contra_Info[] Patient_Contra_Info) {
            this.Patient_Contra_Info = Patient_Contra_Info;
        }

    }

    public static class Patient_Contra_Info {

        /**
         * 薬剤コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 薬剤コード終了日
         */
        private String Medication_EndDate;

        /**
         * 経過措置品目移行コード
         */
        private String Medication_Change_Code;

        private String Medication_Change_Name;

        /**
         * 禁忌開始日付
         */
        private String Contra_StartDate;

        /**
         * 投薬日付
         */
        private String Medication_StartDate;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_EndDate() {
            return Medication_EndDate;
        }

        public void setMedication_EndDate(String Medication_EndDate) {
            this.Medication_EndDate = Medication_EndDate;
        }

        public String getMedication_Change_Code() {
            return Medication_Change_Code;
        }

        public void setMedication_Change_Code(String Medication_Change_Code) {
            this.Medication_Change_Code = Medication_Change_Code;
        }

        public String getMedication_Change_Name() {
            return Medication_Change_Name;
        }

        public void setMedication_Change_Name(String Medication_Change_Name) {
            this.Medication_Change_Name = Medication_Change_Name;
        }

        public String getContra_StartDate() {
            return Contra_StartDate;
        }

        public void setContra_StartDate(String Contra_StartDate) {
            this.Contra_StartDate = Contra_StartDate;
        }

        public String getMedication_StartDate() {
            return Medication_StartDate;
        }

        public void setMedication_StartDate(String Medication_StartDate) {
            this.Medication_StartDate = Medication_StartDate;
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

}
