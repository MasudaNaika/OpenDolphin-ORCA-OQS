package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_subjectiveslstv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_subjectiveslstv2req {

    private Subjectiveslstreq subjectiveslstreq;

    public Subjectiveslstreq getSubjectiveslstreq() {
        return subjectiveslstreq;
    }

    public void setSubjectiveslstreq(Subjectiveslstreq subjectiveslstreq) {
        this.subjectiveslstreq = subjectiveslstreq;
    }

    public static class Subjectiveslstreq {

        private String Request_Number;

        private String Patient_ID;

        private String Perform_Date;

        private String InOut;

        private String Department_Code;

        private String Insurance_Combination_Number;

        private String Perform_Day;

        private String Subjectives_Detail_Record;

        private String Subjectives_Number;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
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

        public String getPerform_Day() {
            return Perform_Day;
        }

        public void setPerform_Day(String Perform_Day) {
            this.Perform_Day = Perform_Day;
        }

        public String getSubjectives_Detail_Record() {
            return Subjectives_Detail_Record;
        }

        public void setSubjectives_Detail_Record(String Subjectives_Detail_Record) {
            this.Subjectives_Detail_Record = Subjectives_Detail_Record;
        }

        public String getSubjectives_Number() {
            return Subjectives_Number;
        }

        public void setSubjectives_Number(String Subjectives_Number) {
            this.Subjectives_Number = Subjectives_Number;
        }

    }

}
