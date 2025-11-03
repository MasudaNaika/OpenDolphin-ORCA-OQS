package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_receiptdata_check_makev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_receiptdata_check_makev3req {

    private Receiptdata_check_makev3req receiptdata_check_makev3req;

    public Receiptdata_check_makev3req getReceiptdata_check_makev3req() {
        return receiptdata_check_makev3req;
    }

    public void setReceiptdata_check_makev3req(Receiptdata_check_makev3req receiptdata_check_makev3req) {
        this.receiptdata_check_makev3req = receiptdata_check_makev3req;
    }

    public static class Receiptdata_check_makev3req {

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

    }

}
