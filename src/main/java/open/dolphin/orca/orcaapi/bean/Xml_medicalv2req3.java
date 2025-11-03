package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv2req3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv2req3 {

    private Medicalv2req3 medicalv2req3;

    public Medicalv2req3 getMedicalv2req3() {
        return medicalv2req3;
    }

    public void setMedicalv2req3(Medicalv2req3 medicalv2req3) {
        this.medicalv2req3 = medicalv2req3;
    }

    public static class Medicalv2req3 {

        private String Request_Number;

        /**
         * 患者番号
         */
        private String Patient_ID;

        /**
         * 初診算定日
         */
        private String First_Calculation_Date;

        /**
         * 最終来院日
         */
        private String LastVisit_Date;

        /**
         * 診療科
         */
        private String Department_Code;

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

        public String getFirst_Calculation_Date() {
            return First_Calculation_Date;
        }

        public void setFirst_Calculation_Date(String First_Calculation_Date) {
            this.First_Calculation_Date = First_Calculation_Date;
        }

        public String getLastVisit_Date() {
            return LastVisit_Date;
        }

        public void setLastVisit_Date(String LastVisit_Date) {
            this.LastVisit_Date = LastVisit_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

    }

}
