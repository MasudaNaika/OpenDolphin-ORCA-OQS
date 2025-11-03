package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req6.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req6 {

    private Patientmodv3req6 patientmodv3req6;

    public Patientmodv3req6 getPatientmodv3req6() {
        return patientmodv3req6;
    }

    public void setPatientmodv3req6(Patientmodv3req6 patientmodv3req6) {
        this.patientmodv3req6 = patientmodv3req6;
    }

    public static class Patientmodv3req6 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String Select_Answer;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 介護保険者情報
         */
        private Care_Insurance_Information Care_Insurance_Information;

        /**
         * 要介護認定情報
         */
        private Care_Certification_Information Care_Certification_Information;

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

        public String getSelect_Answer() {
            return Select_Answer;
        }

        public void setSelect_Answer(String Select_Answer) {
            this.Select_Answer = Select_Answer;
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

        public Care_Insurance_Information getCare_Insurance_Information() {
            return Care_Insurance_Information;
        }

        public void setCare_Insurance_Information(Care_Insurance_Information Care_Insurance_Information) {
            this.Care_Insurance_Information = Care_Insurance_Information;
        }

        public Care_Certification_Information getCare_Certification_Information() {
            return Care_Certification_Information;
        }

        public void setCare_Certification_Information(Care_Certification_Information Care_Certification_Information) {
            this.Care_Certification_Information = Care_Certification_Information;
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

    public static class Care_Insurance_Information {

        private String Insurance_Mode;

        private Care_Insurance_Info[] Care_Insurance_Info;

        public String getInsurance_Mode() {
            return Insurance_Mode;
        }

        public void setInsurance_Mode(String Insurance_Mode) {
            this.Insurance_Mode = Insurance_Mode;
        }

        public Care_Insurance_Info[] getCare_Insurance_Info() {
            return Care_Insurance_Info;
        }

        public void setCare_Insurance_Info(Care_Insurance_Info[] Care_Insurance_Info) {
            this.Care_Insurance_Info = Care_Insurance_Info;
        }

    }

    public static class Care_Certification_Information {

        private String Certification_Mode;

        private Certification_Info[] Certification_Info;

        public String getCertification_Mode() {
            return Certification_Mode;
        }

        public void setCertification_Mode(String Certification_Mode) {
            this.Certification_Mode = Certification_Mode;
        }

        public Certification_Info[] getCertification_Info() {
            return Certification_Info;
        }

        public void setCertification_Info(Certification_Info[] Certification_Info) {
            this.Certification_Info = Certification_Info;
        }

    }

    public static class Care_Insurance_Info {

        /**
         * 保険者番号
         */
        private String InsuranceProvider_Number;

        /**
         * 被保険者番号
         */
        private String HealthInsuredPerson_Number;

        /**
         * 開始日
         */
        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

    }

    public static class Certification_Info {

        /**
         * 要介護状態区分
         */
        private String Need_Care_State_Code;

        /**
         * 認定日付
         */
        private String Certification_Date;

        /**
         * 有効開始日
         */
        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        public String getNeed_Care_State_Code() {
            return Need_Care_State_Code;
        }

        public void setNeed_Care_State_Code(String Need_Care_State_Code) {
            this.Need_Care_State_Code = Need_Care_State_Code;
        }

        public String getCertification_Date() {
            return Certification_Date;
        }

        public void setCertification_Date(String Certification_Date) {
            this.Certification_Date = Certification_Date;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

    }

}
