package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req6.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req6 {

    private Medicalv3req6 medicalv3req6;

    public Medicalv3req6 getMedicalv3req6() {
        return medicalv3req6;
    }

    public void setMedicalv3req6(Medicalv3req6 medicalv3req6) {
        this.medicalv3req6 = medicalv3req6;
    }

    public static class Medicalv3req6 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        /**
         * 診療年月
         */
        private String Perform_Date;

        /**
         * 診療科
         */
        private String Department_Code;

        /**
         * 入外区分
         */
        private String InOut;

        private Change_Information Change_Information;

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

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public Change_Information getChange_Information() {
            return Change_Information;
        }

        public void setChange_Information(Change_Information Change_Information) {
            this.Change_Information = Change_Information;
        }

    }

    public static class Change_Information {

        /**
         * 前保険組合せ番号
         */
        private String Bf_Insurance_Combination_Number;

        /**
         * 後保険組合せ番号
         */
        private String Af_Insurance_Combination_Number;

        /**
         * 変更期間
         */
        private String Md_Start_Day;

        private String Md_End_Day;

        /**
         * 収納一括更新区分
         */
        private String Income_Change;

        public String getBf_Insurance_Combination_Number() {
            return Bf_Insurance_Combination_Number;
        }

        public void setBf_Insurance_Combination_Number(String Bf_Insurance_Combination_Number) {
            this.Bf_Insurance_Combination_Number = Bf_Insurance_Combination_Number;
        }

        public String getAf_Insurance_Combination_Number() {
            return Af_Insurance_Combination_Number;
        }

        public void setAf_Insurance_Combination_Number(String Af_Insurance_Combination_Number) {
            this.Af_Insurance_Combination_Number = Af_Insurance_Combination_Number;
        }

        public String getMd_Start_Day() {
            return Md_Start_Day;
        }

        public void setMd_Start_Day(String Md_Start_Day) {
            this.Md_Start_Day = Md_Start_Day;
        }

        public String getMd_End_Day() {
            return Md_End_Day;
        }

        public void setMd_End_Day(String Md_End_Day) {
            this.Md_End_Day = Md_End_Day;
        }

        public String getIncome_Change() {
            return Income_Change;
        }

        public void setIncome_Change(String Income_Change) {
            this.Income_Change = Income_Change;
        }

    }

}
