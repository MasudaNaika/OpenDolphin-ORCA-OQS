package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_tmedicalgetv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_tmedicalgetv2req {

    private Tmedicalgetreq tmedicalgetreq;

    public Tmedicalgetreq getTmedicalgetreq() {
        return tmedicalgetreq;
    }

    public void setTmedicalgetreq(Tmedicalgetreq tmedicalgetreq) {
        this.tmedicalgetreq = tmedicalgetreq;
    }

    public static class Tmedicalgetreq {

        private String Perform_Date;

        private String InOut;

        private String Department_Code;

        private String Patient_ID;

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

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

    }

}
