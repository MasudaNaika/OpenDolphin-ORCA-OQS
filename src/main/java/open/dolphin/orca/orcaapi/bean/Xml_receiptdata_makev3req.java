package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_makev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_receiptdata_makev3req {

    private Receiptdata_makev3req receiptdata_makev3req;

    public Receiptdata_makev3req getReceiptdata_makev3req() {
        return receiptdata_makev3req;
    }

    public void setReceiptdata_makev3req(Receiptdata_makev3req receiptdata_makev3req) {
        this.receiptdata_makev3req = receiptdata_makev3req;
    }

    public static class Receiptdata_makev3req {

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
         * 処理区分(02:レセ電)
         */
        private String Receipt_Mode;

        /**
         * 入外区分(O :入院外 I :入院 IO:入院、入院外)
         */
        private String InOut;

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

        public String getReceipt_Mode() {
            return Receipt_Mode;
        }

        public void setReceipt_Mode(String Receipt_Mode) {
            this.Receipt_Mode = Receipt_Mode;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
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

    }

}
