package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_memomodv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patient_memomodv2req {

    private Patient_memomodreq patient_memomodreq;

    public Patient_memomodreq getPatient_memomodreq() {
        return patient_memomodreq;
    }

    public void setPatient_memomodreq(Patient_memomodreq patient_memomodreq) {
        this.patient_memomodreq = patient_memomodreq;
    }

    public static class Patient_memomodreq {

        private String Request_Number;

        private String Patient_ID;

        /**
         * 登録日
         */
        private String Perform_Date;

        /**
         * 診療科
         */
        private String Department_Code;

        /**
         * メモ区分
         */
        private String Memo_Class;

        /**
         * メモ内容
         */
        private String Patient_Memo;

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

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getMemo_Class() {
            return Memo_Class;
        }

        public void setMemo_Class(String Memo_Class) {
            this.Memo_Class = Memo_Class;
        }

        public String getPatient_Memo() {
            return Patient_Memo;
        }

        public void setPatient_Memo(String Patient_Memo) {
            this.Patient_Memo = Patient_Memo;
        }

    }

}
