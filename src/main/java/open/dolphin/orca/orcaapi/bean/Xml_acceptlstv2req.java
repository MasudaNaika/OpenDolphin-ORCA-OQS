package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_acceptlstv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_acceptlstv2req {

    private Acceptlstreq acceptlstreq;

    public Acceptlstreq getAcceptlstreq() {
        return acceptlstreq;
    }

    public void setAcceptlstreq(Acceptlstreq acceptlstreq) {
        this.acceptlstreq = acceptlstreq;
    }

    public static class Acceptlstreq {

        private String Acceptance_Date;

        private String Department_Code;

        private String Physician_Code;

        private String Medical_Information;

        /**
         * 画面受付順ソート
         */
        private String Display_Order_Sort;

        /**
         * オフセット件数
         */
        private String Sel_Offset;

        public String getAcceptance_Date() {
            return Acceptance_Date;
        }

        public void setAcceptance_Date(String Acceptance_Date) {
            this.Acceptance_Date = Acceptance_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getDisplay_Order_Sort() {
            return Display_Order_Sort;
        }

        public void setDisplay_Order_Sort(String Display_Order_Sort) {
            this.Display_Order_Sort = Display_Order_Sort;
        }

        public String getSel_Offset() {
            return Sel_Offset;
        }

        public void setSel_Offset(String Sel_Offset) {
            this.Sel_Offset = Sel_Offset;
        }

    }

}
