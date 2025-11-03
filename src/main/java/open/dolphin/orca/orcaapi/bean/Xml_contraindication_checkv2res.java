package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_contraindication_checkv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_contraindication_checkv2res {

    private Contraindication_checkres contraindication_checkres;

    public Contraindication_checkres getContraindication_checkres() {
        return contraindication_checkres;
    }

    public void setContraindication_checkres(Contraindication_checkres contraindication_checkres) {
        this.contraindication_checkres = contraindication_checkres;
    }

    public static class Contraindication_checkres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Perform_Month;

        private Patient_Information Patient_Information;

        private Medical_Information[] Medical_Information;

        /**
         * 症状詳記内容
         */
        private Symptom_Information[] Symptom_Information;

        public String getInformation_Date() {
            return Information_Date;
        }

        public void setInformation_Date(String Information_Date) {
            this.Information_Date = Information_Date;
        }

        public String getInformation_Time() {
            return Information_Time;
        }

        public void setInformation_Time(String Information_Time) {
            this.Information_Time = Information_Time;
        }

        public String getApi_Result() {
            return Api_Result;
        }

        public void setApi_Result(String Api_Result) {
            this.Api_Result = Api_Result;
        }

        public String getApi_Result_Message() {
            return Api_Result_Message;
        }

        public void setApi_Result_Message(String Api_Result_Message) {
            this.Api_Result_Message = Api_Result_Message;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Medical_Information[] getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information[] Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Symptom_Information[] getSymptom_Information() {
            return Symptom_Information;
        }

        public void setSymptom_Information(Symptom_Information[] Symptom_Information) {
            this.Symptom_Information = Symptom_Information;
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

    public static class Medical_Information {

        /**
         * 薬剤コード
         */
        private String Medication_Code;

        private String Medication_Name;

        private String Medical_Result;

        private String Medical_Result_Message;

        private Medical_Info[] Medical_Info;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedical_Result() {
            return Medical_Result;
        }

        public void setMedical_Result(String Medical_Result) {
            this.Medical_Result = Medical_Result;
        }

        public String getMedical_Result_Message() {
            return Medical_Result_Message;
        }

        public void setMedical_Result_Message(String Medical_Result_Message) {
            this.Medical_Result_Message = Medical_Result_Message;
        }

        public Medical_Info[] getMedical_Info() {
            return Medical_Info;
        }

        public void setMedical_Info(Medical_Info[] Medical_Info) {
            this.Medical_Info = Medical_Info;
        }

    }

    public static class Symptom_Information {

        /**
         * 症状詳記区分
         */
        private String Symptom_Code;

        /**
         * 症状
         */
        private String Symptom_Content;

        /**
         * 作用機与
         */
        private String Symptom_Detail;

        public String getSymptom_Code() {
            return Symptom_Code;
        }

        public void setSymptom_Code(String Symptom_Code) {
            this.Symptom_Code = Symptom_Code;
        }

        public String getSymptom_Content() {
            return Symptom_Content;
        }

        public void setSymptom_Content(String Symptom_Content) {
            this.Symptom_Content = Symptom_Content;
        }

        public String getSymptom_Detail() {
            return Symptom_Detail;
        }

        public void setSymptom_Detail(String Symptom_Detail) {
            this.Symptom_Detail = Symptom_Detail;
        }

    }

    public static class Medical_Info {

        /**
         * 禁忌薬剤コード
         */
        private String Contra_Code;

        private String Contra_Name;

        /**
         * 症状詳記区分
         */
        private String Interact_Code;

        /**
         * 投与日
         */
        private String Administer_Date;

        /**
         * 今回投与区分
         */
        private String Administer_Class;

        /**
         * 方向性(-> : before . <-:after)
         */
        private String Context_Class;

        public String getContra_Code() {
            return Contra_Code;
        }

        public void setContra_Code(String Contra_Code) {
            this.Contra_Code = Contra_Code;
        }

        public String getContra_Name() {
            return Contra_Name;
        }

        public void setContra_Name(String Contra_Name) {
            this.Contra_Name = Contra_Name;
        }

        public String getInteract_Code() {
            return Interact_Code;
        }

        public void setInteract_Code(String Interact_Code) {
            this.Interact_Code = Interact_Code;
        }

        public String getAdminister_Date() {
            return Administer_Date;
        }

        public void setAdminister_Date(String Administer_Date) {
            this.Administer_Date = Administer_Date;
        }

        public String getAdminister_Class() {
            return Administer_Class;
        }

        public void setAdminister_Class(String Administer_Class) {
            this.Administer_Class = Administer_Class;
        }

        public String getContext_Class() {
            return Context_Class;
        }

        public void setContext_Class(String Context_Class) {
            this.Context_Class = Context_Class;
        }

    }

}
