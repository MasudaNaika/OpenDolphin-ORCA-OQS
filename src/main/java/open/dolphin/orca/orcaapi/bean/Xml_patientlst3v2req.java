package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst3v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_patientlst3v2req {

    private Patientlst3req patientlst3req;

    public Patientlst3req getPatientlst3req() {
        return patientlst3req;
    }

    public void setPatientlst3req(Patientlst3req patientlst3req) {
        this.patientlst3req = patientlst3req;
    }

    public static class Patientlst3req {

        private String WholeName;

        private String Birth_StartDate;

        private String Birth_EndDate;

        private String Sex;

        private String InOut;

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getBirth_StartDate() {
            return Birth_StartDate;
        }

        public void setBirth_StartDate(String Birth_StartDate) {
            this.Birth_StartDate = Birth_StartDate;
        }

        public String getBirth_EndDate() {
            return Birth_EndDate;
        }

        public void setBirth_EndDate(String Birth_EndDate) {
            this.Birth_EndDate = Birth_EndDate;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

    }

}
