package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_appointlst2v2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_appointlst2v2req {

    private Appointlst2req appointlst2req;

    public Appointlst2req getAppointlst2req() {
        return appointlst2req;
    }

    public void setAppointlst2req(Appointlst2req appointlst2req) {
        this.appointlst2req = appointlst2req;
    }

    public static class Appointlst2req {

        private String Patient_ID;

        private String Base_Date;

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

    }

}
