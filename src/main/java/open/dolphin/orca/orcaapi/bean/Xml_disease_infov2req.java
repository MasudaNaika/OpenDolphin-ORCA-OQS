package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_disease_infov2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_disease_infov2req {

    private Disease_inforeq disease_inforeq;

    public Disease_inforeq getDisease_inforeq() {
        return disease_inforeq;
    }

    public void setDisease_inforeq(Disease_inforeq disease_inforeq) {
        this.disease_inforeq = disease_inforeq;
    }

    public static class Disease_inforeq {

        private String Patient_ID;

        private String Base_Date;

        private String Base_StartDate;

        private String Base_StartTime;

        private String Select_Mode;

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

        public String getSelect_Mode() {
            return Select_Mode;
        }

        public void setSelect_Mode(String Select_Mode) {
            this.Select_Mode = Select_Mode;
        }

    }

}
