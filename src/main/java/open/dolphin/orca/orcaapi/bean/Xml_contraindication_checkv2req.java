package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_contraindication_checkv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_contraindication_checkv2req {

    private Contraindication_checkreq contraindication_checkreq;

    public Contraindication_checkreq getContraindication_checkreq() {
        return contraindication_checkreq;
    }

    public void setContraindication_checkreq(Contraindication_checkreq contraindication_checkreq) {
        this.contraindication_checkreq = contraindication_checkreq;
    }

    public static class Contraindication_checkreq {

        /**
         * リクエスト番号
         */
        private String Request_Number;

        /**
         * 患者番号
         */
        private String Patient_ID;

        /**
         * 診療年月
         */
        private String Perform_Month;

        /**
         * チェック月数
         */
        private String Check_Term;

        private Medical_Information[] Medical_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getCheck_Term() {
            return Check_Term;
        }

        public void setCheck_Term(String Check_Term) {
            this.Check_Term = Check_Term;
        }

        public Medical_Information[] getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information[] Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

    }

    public static class Medical_Information {

        /**
         * 薬剤コード
         */
        private String Medication_Code;

        private String Medication_Name;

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

    }

}
