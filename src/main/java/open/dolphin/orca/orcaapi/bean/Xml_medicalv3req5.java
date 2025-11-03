package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req5 {

    private Medicalv3req5 medicalv3req5;

    public Medicalv3req5 getMedicalv3req5() {
        return medicalv3req5;
    }

    public void setMedicalv3req5(Medicalv3req5 medicalv3req5) {
        this.medicalv3req5 = medicalv3req5;
    }

    public static class Medicalv3req5 {

        private String Request_Number;

        private String Karte_Uid;

        private String Patient_ID;

        private String Orca_Uid;

        /**
         * 開始日選択
         */
        private Perform_Information Perform_Information;

        /**
         * コメント
         */
        private Comment_Information Comment_Information;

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

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public Perform_Information getPerform_Information() {
            return Perform_Information;
        }

        public void setPerform_Information(Perform_Information Perform_Information) {
            this.Perform_Information = Perform_Information;
        }

        public Comment_Information getComment_Information() {
            return Comment_Information;
        }

        public void setComment_Information(Comment_Information Comment_Information) {
            this.Comment_Information = Comment_Information;
        }

    }

    public static class Perform_Information {

        /**
         * 処理区分
         */
        private String Perform_Mode;

        /**
         * 開始日予約コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 算定年月
         */
        private String Perform_Date;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 算定日
         */
        private Perform_Day_Info[] Perform_Day_Info;

        public String getPerform_Mode() {
            return Perform_Mode;
        }

        public void setPerform_Mode(String Perform_Mode) {
            this.Perform_Mode = Perform_Mode;
        }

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public Perform_Day_Info[] getPerform_Day_Info() {
            return Perform_Day_Info;
        }

        public void setPerform_Day_Info(Perform_Day_Info[] Perform_Day_Info) {
            this.Perform_Day_Info = Perform_Day_Info;
        }

    }

    public static class Comment_Information {

        private String Comment_Mode;

        private Comment_Day_Info[] Comment_Day_Info;

        public String getComment_Mode() {
            return Comment_Mode;
        }

        public void setComment_Mode(String Comment_Mode) {
            this.Comment_Mode = Comment_Mode;
        }

        public Comment_Day_Info[] getComment_Day_Info() {
            return Comment_Day_Info;
        }

        public void setComment_Day_Info(Comment_Day_Info[] Comment_Day_Info) {
            this.Comment_Day_Info = Comment_Day_Info;
        }

    }

    public static class Perform_Day_Info {

        private String Perform_Day;

        public String getPerform_Day() {
            return Perform_Day;
        }

        public void setPerform_Day(String Perform_Day) {
            this.Perform_Day = Perform_Day;
        }

    }

    public static class Comment_Day_Info {

        private String Comment_Day;

        private String Perform_EndDate;

        private Comment_Info[] Comment_Info;

        public String getComment_Day() {
            return Comment_Day;
        }

        public void setComment_Day(String Comment_Day) {
            this.Comment_Day = Comment_Day;
        }

        public String getPerform_EndDate() {
            return Perform_EndDate;
        }

        public void setPerform_EndDate(String Perform_EndDate) {
            this.Perform_EndDate = Perform_EndDate;
        }

        public Comment_Info[] getComment_Info() {
            return Comment_Info;
        }

        public void setComment_Info(Comment_Info[] Comment_Info) {
            this.Comment_Info = Comment_Info;
        }

    }

    public static class Comment_Info {

        /**
         * コメント
         */
        private String Comment;

        /**
         * コメント終了日
         */
        private String Comment_EndDate;

        public String getComment() {
            return Comment;
        }

        public void setComment(String Comment) {
            this.Comment = Comment;
        }

        public String getComment_EndDate() {
            return Comment_EndDate;
        }

        public void setComment_EndDate(String Comment_EndDate) {
            this.Comment_EndDate = Comment_EndDate;
        }

    }

}
