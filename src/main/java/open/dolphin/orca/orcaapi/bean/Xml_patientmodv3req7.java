package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req7.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req7 {

    private Patientmodv3req7 patientmodv3req7;

    public Patientmodv3req7 getPatientmodv3req7() {
        return patientmodv3req7;
    }

    public void setPatientmodv3req7(Patientmodv3req7 patientmodv3req7) {
        this.patientmodv3req7 = patientmodv3req7;
    }

    public static class Patientmodv3req7 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 患者禁忌薬剤情報
         */
        private Patient_Contra_Information Patient_Contra_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getKarte_Uid() {
            return Karte_Uid;
        }

        public void setKarte_Uid(String Karte_Uid) {
            this.Karte_Uid = Karte_Uid;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public String getContinue_Mode() {
            return Continue_Mode;
        }

        public void setContinue_Mode(String Continue_Mode) {
            this.Continue_Mode = Continue_Mode;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Patient_Contra_Information getPatient_Contra_Information() {
            return Patient_Contra_Information;
        }

        public void setPatient_Contra_Information(Patient_Contra_Information Patient_Contra_Information) {
            this.Patient_Contra_Information = Patient_Contra_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(String BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

    }

    public static class Patient_Contra_Information {

        private String Contra_Mode;

        private Patient_Contra_Info[] Patient_Contra_Info;

        public String getContra_Mode() {
            return Contra_Mode;
        }

        public void setContra_Mode(String Contra_Mode) {
            this.Contra_Mode = Contra_Mode;
        }

        public Patient_Contra_Info[] getPatient_Contra_Info() {
            return Patient_Contra_Info;
        }

        public void setPatient_Contra_Info(Patient_Contra_Info[] Patient_Contra_Info) {
            this.Patient_Contra_Info = Patient_Contra_Info;
        }

    }

    public static class Patient_Contra_Info {

        /**
         * 薬剤コード
         */
        private String Medication_Code;

        /**
         * 禁忌開始日付
         */
        private String Contra_StartDate;

        /**
         * 投薬開始日付
         */
        private String Medication_StartDate;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getContra_StartDate() {
            return Contra_StartDate;
        }

        public void setContra_StartDate(String Contra_StartDate) {
            this.Contra_StartDate = Contra_StartDate;
        }

        public String getMedication_StartDate() {
            return Medication_StartDate;
        }

        public void setMedication_StartDate(String Medication_StartDate) {
            this.Medication_StartDate = Medication_StartDate;
        }

    }

}
