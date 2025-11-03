package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicationgetv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_medicationgetv2req {

    private Medicationgetreq medicationgetreq;

    public Medicationgetreq getMedicationgetreq() {
        return medicationgetreq;
    }

    public void setMedicationgetreq(Medicationgetreq medicationgetreq) {
        this.medicationgetreq = medicationgetreq;
    }

    public static class Medicationgetreq {

        /**
         * リクエスト番号
         */
        private String Request_Number;

        /**
         * リクエストコード
         */
        private String Request_Code;

        /**
         * 基準日
         */
        private String Base_Date;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getRequest_Code() {
            return Request_Code;
        }

        public void setRequest_Code(String Request_Code) {
            this.Request_Code = Request_Code;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

    }

}
