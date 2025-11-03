package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receipt_printv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_receipt_printv3req {

    private Receipt_printv3req receipt_printv3req;

    public Receipt_printv3req getReceipt_printv3req() {
        return receipt_printv3req;
    }

    public void setReceipt_printv3req(Receipt_printv3req receipt_printv3req) {
        this.receipt_printv3req = receipt_printv3req;
    }

    public static class Receipt_printv3req {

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
         * 印刷区分(All :全件印刷 All以外:個別印刷)
         */
        private String Print_Mode;

        /**
         * 提出先(医保 01:全件 02:社保 03:国保 04:広域 労災 05 自賠責 06:新様式 07:従来様式 08:第三者行為 公害
         * 09)
         */
        private String Submission_Mode;

        private Receipt_Information Receipt_Information;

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

        public Receipt_Information getReceipt_Information() {
            return Receipt_Information;
        }

        public void setReceipt_Information(Receipt_Information Receipt_Information) {
            this.Receipt_Information = Receipt_Information;
        }

    }

    public static class Receipt_Information {

        private Submission_Information[] Submission_Information;

        public Submission_Information[] getSubmission_Information() {
            return Submission_Information;
        }

        public void setSubmission_Information(Submission_Information[] Submission_Information) {
            this.Submission_Information = Submission_Information;
        }

    }

    public static class Submission_Information {

        /**
         * $BO"HV(B
         */
        private String Submission_Position;

        private Detail_Information[] Detail_Information;

        public String getSubmission_Position() {
            return Submission_Position;
        }

        public void setSubmission_Position(String Submission_Position) {
            this.Submission_Position = Submission_Position;
        }

        public Detail_Information[] getDetail_Information() {
            return Detail_Information;
        }

        public void setDetail_Information(Detail_Information[] Detail_Information) {
            this.Detail_Information = Detail_Information;
        }

    }

    public static class Detail_Information {

        /**
         * $BO"HV(B
         */
        private String Detail_Position;

        /**
         * $B0u:~;X<((B(Yes :$B0u:~(B $B$=$l0J30(B :$B0u:~$7$J$$(B)
         */
        private String Print_Instruct;

        private String Submission_Identification;

        /**
         * $B<oJL%3!<%I(B
         */
        private String Submission_Code;

        /**
         * $B<oJL(B
         */
        private String Submission_Type;

        /**
         * $B7o?t(B
         */
        private String Count;

        /**
         * $BKg?t(B
         */
        private String Number_Of_Sheets;

        public String getDetail_Position() {
            return Detail_Position;
        }

        public void setDetail_Position(String Detail_Position) {
            this.Detail_Position = Detail_Position;
        }

        public String getPrint_Instruct() {
            return Print_Instruct;
        }

        public void setPrint_Instruct(String Print_Instruct) {
            this.Print_Instruct = Print_Instruct;
        }

        public String getSubmission_Identification() {
            return Submission_Identification;
        }

        public void setSubmission_Identification(String Submission_Identification) {
            this.Submission_Identification = Submission_Identification;
        }

        public String getSubmission_Code() {
            return Submission_Code;
        }

        public void setSubmission_Code(String Submission_Code) {
            this.Submission_Code = Submission_Code;
        }

        public String getSubmission_Type() {
            return Submission_Type;
        }

        public void setSubmission_Type(String Submission_Type) {
            this.Submission_Type = Submission_Type;
        }

        public String getCount() {
            return Count;
        }

        public void setCount(String Count) {
            this.Count = Count;
        }

        public String getNumber_Of_Sheets() {
            return Number_Of_Sheets;
        }

        public void setNumber_Of_Sheets(String Number_Of_Sheets) {
            this.Number_Of_Sheets = Number_Of_Sheets;
        }

    }

}
