package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_patient_makev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_receiptdata_patient_makev3req {

    private Receiptdata_patient_makev3req receiptdata_patient_makev3req;

    public Receiptdata_patient_makev3req getReceiptdata_patient_makev3req() {
        return receiptdata_patient_makev3req;
    }

    public void setReceiptdata_patient_makev3req(Receiptdata_patient_makev3req receiptdata_patient_makev3req) {
        this.receiptdata_patient_makev3req = receiptdata_patient_makev3req;
    }

    public static class Receiptdata_patient_makev3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Perform_Date;

        /**
         * 診療年月(2016-09)
         */
        private String Perform_Month;

        /**
         * 請求年月日
         */
        private String Ac_Date;

        /**
         * 作成モード(Check:点検用 Ckeck以外:提出用)
         */
        private String Create_Mode;

        /**
         * 提出先(1:社保 2:国保 3:広域 4:労災)
         */
        private String Submission_Mode;

        /**
         * レセ電データチェック(Yes:チェックする Yes以外:チェックしない)
         */
        private String Check_Mode;

        /**
         * 保険者番号(00000000:直接請求する保険者以外 00000000以外:直接請求する保険者以外)
         */
        private String InsuranceProvider_Number;

        /**
         * 期間指定
         */
        private String Start_Month;

        private String End_Month;

        /**
         * 個別対象患者一覧
         */
        private Patient_Information[] Patient_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getAc_Date() {
            return Ac_Date;
        }

        public void setAc_Date(String Ac_Date) {
            this.Ac_Date = Ac_Date;
        }

        public String getCreate_Mode() {
            return Create_Mode;
        }

        public void setCreate_Mode(String Create_Mode) {
            this.Create_Mode = Create_Mode;
        }

        public String getSubmission_Mode() {
            return Submission_Mode;
        }

        public void setSubmission_Mode(String Submission_Mode) {
            this.Submission_Mode = Submission_Mode;
        }

        public String getCheck_Mode() {
            return Check_Mode;
        }

        public void setCheck_Mode(String Check_Mode) {
            this.Check_Mode = Check_Mode;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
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

        public Patient_Information[] getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information[] Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String Patient_Perform_Month;

        private String Patient_InOut;

        private Patient_Detail_Information[] Patient_Detail_Information;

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

        public Patient_Detail_Information[] getPatient_Detail_Information() {
            return Patient_Detail_Information;
        }

        public void setPatient_Detail_Information(Patient_Detail_Information[] Patient_Detail_Information) {
            this.Patient_Detail_Information = Patient_Detail_Information;
        }

    }

    public static class Patient_Detail_Information {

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

        /**
         * 実施確認指示（警告）
         */
        private String Patient_Detail_Receipt_Perform_Flag;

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

        public String getPatient_Detail_Receipt_Perform_Flag() {
            return Patient_Detail_Receipt_Perform_Flag;
        }

        public void setPatient_Detail_Receipt_Perform_Flag(String Patient_Detail_Receipt_Perform_Flag) {
            this.Patient_Detail_Receipt_Perform_Flag = Patient_Detail_Receipt_Perform_Flag;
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
