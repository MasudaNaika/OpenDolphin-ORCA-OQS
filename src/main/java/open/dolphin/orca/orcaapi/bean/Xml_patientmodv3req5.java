package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req5 {

    private Patientmodv3req5 patientmodv3req5;

    public Patientmodv3req5 getPatientmodv3req5() {
        return patientmodv3req5;
    }

    public void setPatientmodv3req5(Patientmodv3req5 patientmodv3req5) {
        this.patientmodv3req5 = patientmodv3req5;
    }

    public static class Patientmodv3req5 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 公費選択情報
         */
        private PublicInsurance_Information PublicInsurance_Information;

        /**
         * 公費負担額情報（リクエスト＝３）
         */
        private Pi_Money_Information Pi_Money_Information;

        /**
         * 負担額選択情報
         */
        private Pi_Money_Sel_Information Pi_Money_Sel_Information;

        /**
         * 他一部負担額情報
         */
        private Pi_Etc_Money_Information Pi_Etc_Money_Information;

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

        public PublicInsurance_Information getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public Pi_Money_Information getPi_Money_Information() {
            return Pi_Money_Information;
        }

        public void setPi_Money_Information(Pi_Money_Information Pi_Money_Information) {
            this.Pi_Money_Information = Pi_Money_Information;
        }

        public Pi_Money_Sel_Information getPi_Money_Sel_Information() {
            return Pi_Money_Sel_Information;
        }

        public void setPi_Money_Sel_Information(Pi_Money_Sel_Information Pi_Money_Sel_Information) {
            this.Pi_Money_Sel_Information = Pi_Money_Sel_Information;
        }

        public Pi_Etc_Money_Information getPi_Etc_Money_Information() {
            return Pi_Etc_Money_Information;
        }

        public void setPi_Etc_Money_Information(Pi_Etc_Money_Information Pi_Etc_Money_Information) {
            this.Pi_Etc_Money_Information = Pi_Etc_Money_Information;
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

    public static class PublicInsurance_Information {

        /**
         * 公費ＩＤ
         */
        private String PublicInsurance_Id;

        private String PublicInsurance_Class;

        /**
         * 受給者番号
         */
        private String PublicInsuredPerson_Number;

        /**
         * 開始日
         */
        private String Certificate_IssuedDate;

        public String getPublicInsurance_Id() {
            return PublicInsurance_Id;
        }

        public void setPublicInsurance_Id(String PublicInsurance_Id) {
            this.PublicInsurance_Id = PublicInsurance_Id;
        }

        public String getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String getPublicInsuredPerson_Number() {
            return PublicInsuredPerson_Number;
        }

        public void setPublicInsuredPerson_Number(String PublicInsuredPerson_Number) {
            this.PublicInsuredPerson_Number = PublicInsuredPerson_Number;
        }

        public String getCertificate_IssuedDate() {
            return Certificate_IssuedDate;
        }

        public void setCertificate_IssuedDate(String Certificate_IssuedDate) {
            this.Certificate_IssuedDate = Certificate_IssuedDate;
        }

    }

    public static class Pi_Money_Information {

        private String Pi_Money_Mode;

        private Pi_Money_Info[] Pi_Money_Info;

        public String getPi_Money_Mode() {
            return Pi_Money_Mode;
        }

        public void setPi_Money_Mode(String Pi_Money_Mode) {
            this.Pi_Money_Mode = Pi_Money_Mode;
        }

        public Pi_Money_Info[] getPi_Money_Info() {
            return Pi_Money_Info;
        }

        public void setPi_Money_Info(Pi_Money_Info[] Pi_Money_Info) {
            this.Pi_Money_Info = Pi_Money_Info;
        }

    }

    public static class Pi_Money_Sel_Information {

        /**
         * 選択番号
         */
        private String Pi_Money_Sel_Number;

        /**
         * 開始日
         */
        private String Pi_Money_Sel_StartDate;

        public String getPi_Money_Sel_Number() {
            return Pi_Money_Sel_Number;
        }

        public void setPi_Money_Sel_Number(String Pi_Money_Sel_Number) {
            this.Pi_Money_Sel_Number = Pi_Money_Sel_Number;
        }

        public String getPi_Money_Sel_StartDate() {
            return Pi_Money_Sel_StartDate;
        }

        public void setPi_Money_Sel_StartDate(String Pi_Money_Sel_StartDate) {
            this.Pi_Money_Sel_StartDate = Pi_Money_Sel_StartDate;
        }

    }

    public static class Pi_Etc_Money_Information {

        private String Pi_Etc_Money_Mode;

        private Pi_Etc_Money_Info[] Pi_Etc_Money_Info;

        public String getPi_Etc_Money_Mode() {
            return Pi_Etc_Money_Mode;
        }

        public void setPi_Etc_Money_Mode(String Pi_Etc_Money_Mode) {
            this.Pi_Etc_Money_Mode = Pi_Etc_Money_Mode;
        }

        public Pi_Etc_Money_Info[] getPi_Etc_Money_Info() {
            return Pi_Etc_Money_Info;
        }

        public void setPi_Etc_Money_Info(Pi_Etc_Money_Info[] Pi_Etc_Money_Info) {
            this.Pi_Etc_Money_Info = Pi_Etc_Money_Info;
        }

    }

    public static class Pi_Money_Info {

        /**
         * 処理区分
         */
        private String Pi_Money_Line_Mode;

        /**
         * 連番
         */
        private String Pi_Money_Number;

        /**
         * 開始日
         */
        private String Pi_Money_StartDate;

        /**
         * 終了日
         */
        private String Pi_Money_ExpiredDate;

        /**
         * 上限額１
         */
        private String Pi_Money_Money1;

        /**
         * 上限額２
         */
        private String Pi_Money_Money2;

        public String getPi_Money_Line_Mode() {
            return Pi_Money_Line_Mode;
        }

        public void setPi_Money_Line_Mode(String Pi_Money_Line_Mode) {
            this.Pi_Money_Line_Mode = Pi_Money_Line_Mode;
        }

        public String getPi_Money_Number() {
            return Pi_Money_Number;
        }

        public void setPi_Money_Number(String Pi_Money_Number) {
            this.Pi_Money_Number = Pi_Money_Number;
        }

        public String getPi_Money_StartDate() {
            return Pi_Money_StartDate;
        }

        public void setPi_Money_StartDate(String Pi_Money_StartDate) {
            this.Pi_Money_StartDate = Pi_Money_StartDate;
        }

        public String getPi_Money_ExpiredDate() {
            return Pi_Money_ExpiredDate;
        }

        public void setPi_Money_ExpiredDate(String Pi_Money_ExpiredDate) {
            this.Pi_Money_ExpiredDate = Pi_Money_ExpiredDate;
        }

        public String getPi_Money_Money1() {
            return Pi_Money_Money1;
        }

        public void setPi_Money_Money1(String Pi_Money_Money1) {
            this.Pi_Money_Money1 = Pi_Money_Money1;
        }

        public String getPi_Money_Money2() {
            return Pi_Money_Money2;
        }

        public void setPi_Money_Money2(String Pi_Money_Money2) {
            this.Pi_Money_Money2 = Pi_Money_Money2;
        }

    }

    public static class Pi_Etc_Money_Info {

        /**
         * 年月日
         */
        private String Pi_Etc_Money_Date;

        /**
         * 入外区分
         */
        private String Pi_Etc_Money_InOut;

        /**
         * 負担金額
         */
        private String Pi_Etc_Money_Money;

        public String getPi_Etc_Money_Date() {
            return Pi_Etc_Money_Date;
        }

        public void setPi_Etc_Money_Date(String Pi_Etc_Money_Date) {
            this.Pi_Etc_Money_Date = Pi_Etc_Money_Date;
        }

        public String getPi_Etc_Money_InOut() {
            return Pi_Etc_Money_InOut;
        }

        public void setPi_Etc_Money_InOut(String Pi_Etc_Money_InOut) {
            this.Pi_Etc_Money_InOut = Pi_Etc_Money_InOut;
        }

        public String getPi_Etc_Money_Money() {
            return Pi_Etc_Money_Money;
        }

        public void setPi_Etc_Money_Money(String Pi_Etc_Money_Money) {
            this.Pi_Etc_Money_Money = Pi_Etc_Money_Money;
        }

    }

}
