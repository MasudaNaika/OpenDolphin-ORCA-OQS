package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst1v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst1v2req {

    private Patientlst1req patientlst1req;

    public Patientlst1req getPatientlst1req() {
        return patientlst1req;
    }

    public void setPatientlst1req(Patientlst1req patientlst1req) {
        this.patientlst1req = patientlst1req;
    }

    public static class Patientlst1req {

        private String Base_StartDate;

        private String Base_StartTime;

        private String Base_EndDate;

        private String Contain_TestPatient_Flag;

        public String getBase_StartDate() {
            return Base_StartDate;
        }

        public void setBase_StartDate(String Base_StartDate) {
            this.Base_StartDate = Base_StartDate;
        }

        public String getBase_StartTime() {
            return Base_StartTime;
        }

        public void setBase_StartTime(String Base_StartTime) {
            this.Base_StartTime = Base_StartTime;
        }

        public String getBase_EndDate() {
            return Base_EndDate;
        }

        public void setBase_EndDate(String Base_EndDate) {
            this.Base_EndDate = Base_EndDate;
        }

        public String getContain_TestPatient_Flag() {
            return Contain_TestPatient_Flag;
        }

        public void setContain_TestPatient_Flag(String Contain_TestPatient_Flag) {
            this.Contain_TestPatient_Flag = Contain_TestPatient_Flag;
        }

    }

}
