package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_visitptlstv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_visitptlstv2req {

    private Visitptlstreq visitptlstreq;

    public Visitptlstreq getVisitptlstreq() {
        return visitptlstreq;
    }

    public void setVisitptlstreq(Visitptlstreq visitptlstreq) {
        this.visitptlstreq = visitptlstreq;
    }

    public static class Visitptlstreq {

        private String Request_Number;

        private String Visit_Date;

        private String Department_Code;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getVisit_Date() {
            return Visit_Date;
        }

        public void setVisit_Date(String Visit_Date) {
            this.Visit_Date = Visit_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

    }

}
