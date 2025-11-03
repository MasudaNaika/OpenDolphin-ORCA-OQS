package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptevalmodv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsptevalmodv2req {

    private Hsptevalmodv2req private_objects;

    public Hsptevalmodv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptevalmodv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptevalmodv2req {

        private String Save_Request;

        private String Patient_ID;

        private String Admission_Date;

        private String Perform_Date;

        private Medical_Condition[] Medical_Condition;

        private ADL_Score[] ADL_Score;

        private String Designr_Total_Score_Daily;

        public String getSave_Request() {
            return Save_Request;
        }

        public void setSave_Request(String Save_Request) {
            this.Save_Request = Save_Request;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public Medical_Condition[] getMedical_Condition() {
            return Medical_Condition;
        }

        public void setMedical_Condition(Medical_Condition[] Medical_Condition) {
            this.Medical_Condition = Medical_Condition;
        }

        public ADL_Score[] getADL_Score() {
            return ADL_Score;
        }

        public void setADL_Score(ADL_Score[] ADL_Score) {
            this.ADL_Score = ADL_Score;
        }

        public String getDesignr_Total_Score_Daily() {
            return Designr_Total_Score_Daily;
        }

        public void setDesignr_Total_Score_Daily(String Designr_Total_Score_Daily) {
            this.Designr_Total_Score_Daily = Designr_Total_Score_Daily;
        }

    }

    public static class Medical_Condition {

        private String ID;

        private String Evaluation;

        private String Evaluation_Daily;

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getEvaluation() {
            return Evaluation;
        }

        public void setEvaluation(String Evaluation) {
            this.Evaluation = Evaluation;
        }

        public String getEvaluation_Daily() {
            return Evaluation_Daily;
        }

        public void setEvaluation_Daily(String Evaluation_Daily) {
            this.Evaluation_Daily = Evaluation_Daily;
        }

    }

    public static class ADL_Score {

        private String ID;

        private String Evaluation;

        private String Evaluation_Daily;

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getEvaluation() {
            return Evaluation;
        }

        public void setEvaluation(String Evaluation) {
            this.Evaluation = Evaluation;
        }

        public String getEvaluation_Daily() {
            return Evaluation_Daily;
        }

        public void setEvaluation_Daily(String Evaluation_Daily) {
            this.Evaluation_Daily = Evaluation_Daily;
        }

    }

}
