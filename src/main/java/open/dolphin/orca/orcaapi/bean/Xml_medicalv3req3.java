package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req3 {

    private Medicalv3req3 medicalv3req3;

    public Medicalv3req3 getMedicalv3req3() {
        return medicalv3req3;
    }

    public void setMedicalv3req3(Medicalv3req3 medicalv3req3) {
        this.medicalv3req3 = medicalv3req3;
    }

    public static class Medicalv3req3 {

        private String Request_Number;

        private String Karte_Uid;

        private String Base_Date;

        private String Patient_ID;

        private String Perform_Date;

        private String Perform_Time;

        private String Orca_Uid;

        /**
         * 処理区分
         */
        private String Patient_Mode;

        private String Medical_Mode;

        private Delete_Number_Info[] Delete_Number_Info;

        /**
         * 登録処理区分
         */
        private String Request_Mode;

        /**
         * 入金方法
         */
        private String Ic_Code;

        /**
         * 入金取り扱い区分
         */
        private String Ic_Request_Code;

        /**
         * 一括入返金区分
         */
        private String Ic_All_Code;

        /**
         * 収納内容
         */
        private Cd_Information Cd_Information;

        private String Print_Mode;

        /**
         * 発行区分
         */
        private Print_Issue_Information Print_Issue_Information;

        /**
         * 印刷区分
         */
        private Print_Information Print_Information;

        private String Medical_Push;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Time() {
            return Perform_Time;
        }

        public void setPerform_Time(String Perform_Time) {
            this.Perform_Time = Perform_Time;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getPatient_Mode() {
            return Patient_Mode;
        }

        public void setPatient_Mode(String Patient_Mode) {
            this.Patient_Mode = Patient_Mode;
        }

        public String getMedical_Mode() {
            return Medical_Mode;
        }

        public void setMedical_Mode(String Medical_Mode) {
            this.Medical_Mode = Medical_Mode;
        }

        public Delete_Number_Info[] getDelete_Number_Info() {
            return Delete_Number_Info;
        }

        public void setDelete_Number_Info(Delete_Number_Info[] Delete_Number_Info) {
            this.Delete_Number_Info = Delete_Number_Info;
        }

        public String getRequest_Mode() {
            return Request_Mode;
        }

        public void setRequest_Mode(String Request_Mode) {
            this.Request_Mode = Request_Mode;
        }

        public String getIc_Code() {
            return Ic_Code;
        }

        public void setIc_Code(String Ic_Code) {
            this.Ic_Code = Ic_Code;
        }

        public String getIc_Request_Code() {
            return Ic_Request_Code;
        }

        public void setIc_Request_Code(String Ic_Request_Code) {
            this.Ic_Request_Code = Ic_Request_Code;
        }

        public String getIc_All_Code() {
            return Ic_All_Code;
        }

        public void setIc_All_Code(String Ic_All_Code) {
            this.Ic_All_Code = Ic_All_Code;
        }

        public Cd_Information getCd_Information() {
            return Cd_Information;
        }

        public void setCd_Information(Cd_Information Cd_Information) {
            this.Cd_Information = Cd_Information;
        }

        public String getPrint_Mode() {
            return Print_Mode;
        }

        public void setPrint_Mode(String Print_Mode) {
            this.Print_Mode = Print_Mode;
        }

        public Print_Issue_Information getPrint_Issue_Information() {
            return Print_Issue_Information;
        }

        public void setPrint_Issue_Information(Print_Issue_Information Print_Issue_Information) {
            this.Print_Issue_Information = Print_Issue_Information;
        }

        public Print_Information getPrint_Information() {
            return Print_Information;
        }

        public void setPrint_Information(Print_Information Print_Information) {
            this.Print_Information = Print_Information;
        }

        public String getMedical_Push() {
            return Medical_Push;
        }

        public void setMedical_Push(String Medical_Push) {
            this.Medical_Push = Medical_Push;
        }

    }

    public static class Delete_Number_Info {

        private String Delete_Number;

        public String getDelete_Number() {
            return Delete_Number;
        }

        public void setDelete_Number(String Delete_Number) {
            this.Delete_Number = Delete_Number;
        }

    }

    public static class Cd_Information {

        /**
         * !!!!! 複数科・保険組合せ情報
         */
        private Cd_Change_Information[] Cd_Change_Information;

        /**
         * !!!!! 単独の調整金
         */
        private String Ad_Money1;

        private String Ad_Money2;

        /**
         * !!!!!
         */
        private String Ic_Money;

        private String Re_Money;

        public Cd_Change_Information[] getCd_Change_Information() {
            return Cd_Change_Information;
        }

        public void setCd_Change_Information(Cd_Change_Information[] Cd_Change_Information) {
            this.Cd_Change_Information = Cd_Change_Information;
        }

        public String getAd_Money1() {
            return Ad_Money1;
        }

        public void setAd_Money1(String Ad_Money1) {
            this.Ad_Money1 = Ad_Money1;
        }

        public String getAd_Money2() {
            return Ad_Money2;
        }

        public void setAd_Money2(String Ad_Money2) {
            this.Ad_Money2 = Ad_Money2;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
        }

        public String getRe_Money() {
            return Re_Money;
        }

        public void setRe_Money(String Re_Money) {
            this.Re_Money = Re_Money;
        }

    }

    public static class Print_Issue_Information {

        /**
         * 請求書明細書発行区分
         */
        private String Print_Issue_Class;

        public String getPrint_Issue_Class() {
            return Print_Issue_Class;
        }

        public void setPrint_Issue_Class(String Print_Issue_Class) {
            this.Print_Issue_Class = Print_Issue_Class;
        }

    }

    public static class Print_Information {

        private String Print_Prescription_Class;

        private String Print_Invoice_Receipt_Class;

        private String Print_Statement_Class;

        private String Print_Medicine_Information_Class;

        private String Print_Medication_Note_Class;

        private String Print_Appointment_Form_Class;

        public String getPrint_Prescription_Class() {
            return Print_Prescription_Class;
        }

        public void setPrint_Prescription_Class(String Print_Prescription_Class) {
            this.Print_Prescription_Class = Print_Prescription_Class;
        }

        public String getPrint_Invoice_Receipt_Class() {
            return Print_Invoice_Receipt_Class;
        }

        public void setPrint_Invoice_Receipt_Class(String Print_Invoice_Receipt_Class) {
            this.Print_Invoice_Receipt_Class = Print_Invoice_Receipt_Class;
        }

        public String getPrint_Statement_Class() {
            return Print_Statement_Class;
        }

        public void setPrint_Statement_Class(String Print_Statement_Class) {
            this.Print_Statement_Class = Print_Statement_Class;
        }

        public String getPrint_Medicine_Information_Class() {
            return Print_Medicine_Information_Class;
        }

        public void setPrint_Medicine_Information_Class(String Print_Medicine_Information_Class) {
            this.Print_Medicine_Information_Class = Print_Medicine_Information_Class;
        }

        public String getPrint_Medication_Note_Class() {
            return Print_Medication_Note_Class;
        }

        public void setPrint_Medication_Note_Class(String Print_Medication_Note_Class) {
            this.Print_Medication_Note_Class = Print_Medication_Note_Class;
        }

        public String getPrint_Appointment_Form_Class() {
            return Print_Appointment_Form_Class;
        }

        public void setPrint_Appointment_Form_Class(String Print_Appointment_Form_Class) {
            this.Print_Appointment_Form_Class = Print_Appointment_Form_Class;
        }

    }

    public static class Cd_Change_Information {

        /**
         * 複数科・保険組合せ情報
         */
        private String Insurance_Combination_Number;

        private String Department_Code;

        private String Cd_Ic_Money;

        private String Cd_Ad_Money1;

        private String Cd_Ad_Money2;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getCd_Ic_Money() {
            return Cd_Ic_Money;
        }

        public void setCd_Ic_Money(String Cd_Ic_Money) {
            this.Cd_Ic_Money = Cd_Ic_Money;
        }

        public String getCd_Ad_Money1() {
            return Cd_Ad_Money1;
        }

        public void setCd_Ad_Money1(String Cd_Ad_Money1) {
            this.Cd_Ad_Money1 = Cd_Ad_Money1;
        }

        public String getCd_Ad_Money2() {
            return Cd_Ad_Money2;
        }

        public void setCd_Ad_Money2(String Cd_Ad_Money2) {
            this.Cd_Ad_Money2 = Cd_Ad_Money2;
        }

    }

}
