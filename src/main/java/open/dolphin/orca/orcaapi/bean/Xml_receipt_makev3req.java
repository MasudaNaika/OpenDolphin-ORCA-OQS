package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receipt_makev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_receipt_makev3req {

    private Receipt_makev3req receipt_makev3req;

    public Receipt_makev3req getReceipt_makev3req() {
        return receipt_makev3req;
    }

    public void setReceipt_makev3req(Receipt_makev3req receipt_makev3req) {
        this.receipt_makev3req = receipt_makev3req;
    }

    public static class Receipt_makev3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Perform_Date;

        /**
         * 診療年月(2016-09)
         */
        private String Perform_Month;

        /**
         * 入外区分(O :外来 I :入院)
         */
        private String InOut;

        /**
         * 処理区分(All :一括 All以外:個別)
         */
        private String Receipt_Mode;

        /**
         * 印刷モード(Check:点検用 Ckeck以外:提出用)
         */
        private String Print_Mode;

        /**
         * 提出先(医保 01:全件 02:社保 03:国保 04:広域 労災 05 自賠責 06:新様式 07:従来様式 08:第三者行為 公害
         * 09)
         */
        private String Submission_Mode;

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

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getReceipt_Mode() {
            return Receipt_Mode;
        }

        public void setReceipt_Mode(String Receipt_Mode) {
            this.Receipt_Mode = Receipt_Mode;
        }

        public String getPrint_Mode() {
            return Print_Mode;
        }

        public void setPrint_Mode(String Print_Mode) {
            this.Print_Mode = Print_Mode;
        }

        public String getSubmission_Mode() {
            return Submission_Mode;
        }

        public void setSubmission_Mode(String Submission_Mode) {
            this.Submission_Mode = Submission_Mode;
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

    }

}
