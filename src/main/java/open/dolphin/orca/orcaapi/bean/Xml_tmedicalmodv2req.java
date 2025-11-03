package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_tmedicalmodv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_tmedicalmodv2req {

    private Tmedicalmodreq tmedicalmodreq;

    public Tmedicalmodreq getTmedicalmodreq() {
        return tmedicalmodreq;
    }

    public void setTmedicalmodreq(Tmedicalmodreq tmedicalmodreq) {
        this.tmedicalmodreq = tmedicalmodreq;
    }

    public static class Tmedicalmodreq {

        private String Request_Number;

        private String Patient_ID;

        private String Perform_Date;

        private String InOut;

        private String Department_Code;

        private String Insurance_Combination_Number;

        /**
         * 同日再入院区分
         */
        private String Readmission_Day_In;

        private String Medical_Uid;

        /**
         * 展開更新区分
         */
        private String Lock_Mode;

        private String Karte_Uid;

        private String Orca_Uid;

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

        public String getReadmission_Day_In() {
            return Readmission_Day_In;
        }

        public void setReadmission_Day_In(String Readmission_Day_In) {
            this.Readmission_Day_In = Readmission_Day_In;
        }

        public String getMedical_Uid() {
            return Medical_Uid;
        }

        public void setMedical_Uid(String Medical_Uid) {
            this.Medical_Uid = Medical_Uid;
        }

        public String getLock_Mode() {
            return Lock_Mode;
        }

        public void setLock_Mode(String Lock_Mode) {
            this.Lock_Mode = Lock_Mode;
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

    }

}
