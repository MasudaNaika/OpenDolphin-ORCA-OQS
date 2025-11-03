package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalav3req5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalav3req5 {

    private Medicalav3req5 medicalav3req5;

    public Medicalav3req5 getMedicalav3req5() {
        return medicalav3req5;
    }

    public void setMedicalav3req5(Medicalav3req5 medicalav3req5) {
        this.medicalav3req5 = medicalav3req5;
    }

    public static class Medicalav3req5 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        private String Perform_Date;

        /**
         * 入院調剤料
         */
        private Ad_Dispensing_Information Ad_Dispensing_Information;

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

        public Ad_Dispensing_Information getAd_Dispensing_Information() {
            return Ad_Dispensing_Information;
        }

        public void setAd_Dispensing_Information(Ad_Dispensing_Information Ad_Dispensing_Information) {
            this.Ad_Dispensing_Information = Ad_Dispensing_Information;
        }

    }

    public static class Ad_Dispensing_Information {

        private Ad_Dispensing_Info Ad_Dispensing_Info;

        public Ad_Dispensing_Info getAd_Dispensing_Info() {
            return Ad_Dispensing_Info;
        }

        public void setAd_Dispensing_Info(Ad_Dispensing_Info Ad_Dispensing_Info) {
            this.Ad_Dispensing_Info = Ad_Dispensing_Info;
        }

    }

    public static class Ad_Dispensing_Info {

        /**
         * 診療科・保険組合せ情報
         */
        private String Department_Code;

        private String Insurance_Combination_Number;

        /**
         * 剤番号
         */
        private String Medical_Number;

        /**
         * 診療種別区分
         */
        private String Medical_Class;

        private String Medical_Class_Name;

        /**
         * 算定日（合計）
         */
        private Medical_Day_Information[] Medical_Day_Information;

        /**
         * 同日再入院日
         */
        private Readmission_Day_Information Readmission_Day_Information;

        private Medication_Info[] Medication_Info;

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getMedical_Number() {
            return Medical_Number;
        }

        public void setMedical_Number(String Medical_Number) {
            this.Medical_Number = Medical_Number;
        }

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class_Name() {
            return Medical_Class_Name;
        }

        public void setMedical_Class_Name(String Medical_Class_Name) {
            this.Medical_Class_Name = Medical_Class_Name;
        }

        public Medical_Day_Information[] getMedical_Day_Information() {
            return Medical_Day_Information;
        }

        public void setMedical_Day_Information(Medical_Day_Information[] Medical_Day_Information) {
            this.Medical_Day_Information = Medical_Day_Information;
        }

        public Readmission_Day_Information getReadmission_Day_Information() {
            return Readmission_Day_Information;
        }

        public void setReadmission_Day_Information(Readmission_Day_Information Readmission_Day_Information) {
            this.Readmission_Day_Information = Readmission_Day_Information;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medical_Day_Information {

        private Medical_Day_Info[] Medical_Day_Info;

        public Medical_Day_Info[] getMedical_Day_Info() {
            return Medical_Day_Info;
        }

        public void setMedical_Day_Info(Medical_Day_Info[] Medical_Day_Info) {
            this.Medical_Day_Info = Medical_Day_Info;
        }

    }

    public static class Readmission_Day_Information {

        private Readmission_Day_Info[] Readmission_Day_Info;

        public Readmission_Day_Info[] getReadmission_Day_Info() {
            return Readmission_Day_Info;
        }

        public void setReadmission_Day_Info(Readmission_Day_Info[] Readmission_Day_Info) {
            this.Readmission_Day_Info = Readmission_Day_Info;
        }

    }

    public static class Medication_Info {

        private String Medication_Code;

        private String Medication_Name;

        private String Medication_Auto_Addition;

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

        public String getMedication_Auto_Addition() {
            return Medication_Auto_Addition;
        }

        public void setMedication_Auto_Addition(String Medication_Auto_Addition) {
            this.Medication_Auto_Addition = Medication_Auto_Addition;
        }

    }

    public static class Medical_Day_Info {

        private String Medical_Class_Number;

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

    }

    public static class Readmission_Day_Info {

        private String Readmission_Day;

        private String Readmission_Class_Number;

        public String getReadmission_Day() {
            return Readmission_Day;
        }

        public void setReadmission_Day(String Readmission_Day) {
            this.Readmission_Day = Readmission_Day;
        }

        public String getReadmission_Class_Number() {
            return Readmission_Class_Number;
        }

        public void setReadmission_Class_Number(String Readmission_Class_Number) {
            this.Readmission_Class_Number = Readmission_Class_Number;
        }

    }

}
