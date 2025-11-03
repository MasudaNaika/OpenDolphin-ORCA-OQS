package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3req4.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3req4 {

    private Medicalv3req4 medicalv3req4;

    public Medicalv3req4 getMedicalv3req4() {
        return medicalv3req4;
    }

    public void setMedicalv3req4(Medicalv3req4 medicalv3req4) {
        this.medicalv3req4 = medicalv3req4;
    }

    public static class Medicalv3req4 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        private String Perform_Date;

        private String Patient_Mode;

        /**
         * 伝票番号
         */
        private String Invoice_Number;

        /**
         * 診療科
         */
        private String Department_Code;

        /**
         * 保険組合せ
         */
        private String Insurance_Combination_Number;

        /**
         * 連番
         */
        private String Sequential_Number;

        private String Select_Answer;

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

        public String getPatient_Mode() {
            return Patient_Mode;
        }

        public void setPatient_Mode(String Patient_Mode) {
            this.Patient_Mode = Patient_Mode;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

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

        public String getSequential_Number() {
            return Sequential_Number;
        }

        public void setSequential_Number(String Sequential_Number) {
            this.Sequential_Number = Sequential_Number;
        }

        public String getSelect_Answer() {
            return Select_Answer;
        }

        public void setSelect_Answer(String Select_Answer) {
            this.Select_Answer = Select_Answer;
        }

        public String getMedical_Push() {
            return Medical_Push;
        }

        public void setMedical_Push(String Medical_Push) {
            this.Medical_Push = Medical_Push;
        }

    }

}
