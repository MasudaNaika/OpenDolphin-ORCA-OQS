package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst6v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst6v2req {

    private Patientlst6req patientlst6req;

    public Patientlst6req getPatientlst6req() {
        return patientlst6req;
    }

    public void setPatientlst6req(Patientlst6req patientlst6req) {
        this.patientlst6req = patientlst6req;
    }

    public static class Patientlst6req {

        private String Reqest_Number;

        private String Patient_ID;

        private String Base_Date;

        private String Start_Date;

        private String End_Date;

        public String getReqest_Number() {
            return Reqest_Number;
        }

        public void setReqest_Number(String Reqest_Number) {
            this.Reqest_Number = Reqest_Number;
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

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getEnd_Date() {
            return End_Date;
        }

        public void setEnd_Date(String End_Date) {
            this.End_Date = End_Date;
        }

    }

}
