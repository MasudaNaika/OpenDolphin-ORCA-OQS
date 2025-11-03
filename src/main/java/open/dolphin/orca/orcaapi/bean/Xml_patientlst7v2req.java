package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst7v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst7v2req {

    private Patientlst7req patientlst7req;

    public Patientlst7req getPatientlst7req() {
        return patientlst7req;
    }

    public void setPatientlst7req(Patientlst7req patientlst7req) {
        this.patientlst7req = patientlst7req;
    }

    public static class Patientlst7req {

        private String Request_Number;

        private String Patient_ID;

        /**
         * 基準日
         */
        private String Base_Date;

        /**
         * 診療科
         */
        private String Department_Code;

        /**
         * メモ区分
         */
        private String Memo_Class;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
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

    }

}
