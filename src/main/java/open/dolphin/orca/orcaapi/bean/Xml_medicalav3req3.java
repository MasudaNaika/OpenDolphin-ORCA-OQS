package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalav3req3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalav3req3 {

    private Medicalav3req3 medicalav3req3;

    public Medicalav3req3 getMedicalav3req3() {
        return medicalav3req3;
    }

    public void setMedicalav3req3(Medicalav3req3 medicalav3req3) {
        this.medicalav3req3 = medicalav3req3;
    }

    public static class Medicalav3req3 {

        private String Request_Number;

        private String Karte_Uid;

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

        private String Print_Mode;

        /**
         * 印刷区分
         */
        private Print_Information Print_Information;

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

        public String getPrint_Mode() {
            return Print_Mode;
        }

        public void setPrint_Mode(String Print_Mode) {
            this.Print_Mode = Print_Mode;
        }

        public Print_Information getPrint_Information() {
            return Print_Information;
        }

        public void setPrint_Information(Print_Information Print_Information) {
            this.Print_Information = Print_Information;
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

    public static class Print_Information {

        /**
         * 処方せん
         */
        private String Print_Prescription_H_Class;

        /**
         * 注射せん
         */
        private String Print_Order_Injection_Class;

        /**
         * 指示せん
         */
        private String Print_Order_Direction_Class;

        /**
         * 印刷ドクター
         */
        private String Print_Physician_Code;

        public String getPrint_Prescription_H_Class() {
            return Print_Prescription_H_Class;
        }

        public void setPrint_Prescription_H_Class(String Print_Prescription_H_Class) {
            this.Print_Prescription_H_Class = Print_Prescription_H_Class;
        }

        public String getPrint_Order_Injection_Class() {
            return Print_Order_Injection_Class;
        }

        public void setPrint_Order_Injection_Class(String Print_Order_Injection_Class) {
            this.Print_Order_Injection_Class = Print_Order_Injection_Class;
        }

        public String getPrint_Order_Direction_Class() {
            return Print_Order_Direction_Class;
        }

        public void setPrint_Order_Direction_Class(String Print_Order_Direction_Class) {
            this.Print_Order_Direction_Class = Print_Order_Direction_Class;
        }

        public String getPrint_Physician_Code() {
            return Print_Physician_Code;
        }

        public void setPrint_Physician_Code(String Print_Physician_Code) {
            this.Print_Physician_Code = Print_Physician_Code;
        }

    }

}
