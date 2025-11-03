package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res5 {

    private Patientmodv3res5 patientmodv3res5;

    public Patientmodv3res5 getPatientmodv3res5() {
        return patientmodv3res5;
    }

    public void setPatientmodv3res5(Patientmodv3res5 patientmodv3res5) {
        this.patientmodv3res5 = patientmodv3res5;
    }

    public static class Patientmodv3res5 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Continue_Mode;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Patient_Information Patient_Information;

        /**
         * 対象公費情報（リクエスト＝０１）
         */
        private PublicInsurance_Information PublicInsurance_Information;

        /**
         * 公費負担額情報（リクエスト＝２、３）
         */
        private Pi_Money_Information Pi_Money_Information;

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

        public String getResponse_Number() {
            return Response_Number;
        }

        public void setResponse_Number(String Response_Number) {
            this.Response_Number = Response_Number;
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

        private PublicInsurance_Info[] PublicInsurance_Info;

        public PublicInsurance_Info[] getPublicInsurance_Info() {
            return PublicInsurance_Info;
        }

        public void setPublicInsurance_Info(PublicInsurance_Info[] PublicInsurance_Info) {
            this.PublicInsurance_Info = PublicInsurance_Info;
        }

    }

    public static class Pi_Money_Information {

        /**
         * 選択公費ＩＤ
         */
        private String Sel_PublicInsurance_Id;

        /**
         * 選択公費種類
         */
        private String Sel_PublicInsurance_Class;

        private String Sel_PublicInsurance_Name;

        /**
         * 選択受給者番号
         */
        private String Sel_PublicInsuredPerson_Number;

        /**
         * 開始日
         */
        private String Sel_Certificate_IssuedDate;

        private String Sel_Certificate_ExpiredDate;

        /**
         * 負担額１名称
         */
        private String Sel_Pi_Money_Name1;

        private String Sel_Pi_Money_Name2;

        /**
         * 公費負担額状態
         */
        private String Sel_Pi_Money_Class;

        /**
         * 公費負担額一覧
         */
        private Pi_Money_Info[] Pi_Money_Info;

        public String getSel_PublicInsurance_Id() {
            return Sel_PublicInsurance_Id;
        }

        public void setSel_PublicInsurance_Id(String Sel_PublicInsurance_Id) {
            this.Sel_PublicInsurance_Id = Sel_PublicInsurance_Id;
        }

        public String getSel_PublicInsurance_Class() {
            return Sel_PublicInsurance_Class;
        }

        public void setSel_PublicInsurance_Class(String Sel_PublicInsurance_Class) {
            this.Sel_PublicInsurance_Class = Sel_PublicInsurance_Class;
        }

        public String getSel_PublicInsurance_Name() {
            return Sel_PublicInsurance_Name;
        }

        public void setSel_PublicInsurance_Name(String Sel_PublicInsurance_Name) {
            this.Sel_PublicInsurance_Name = Sel_PublicInsurance_Name;
        }

        public String getSel_PublicInsuredPerson_Number() {
            return Sel_PublicInsuredPerson_Number;
        }

        public void setSel_PublicInsuredPerson_Number(String Sel_PublicInsuredPerson_Number) {
            this.Sel_PublicInsuredPerson_Number = Sel_PublicInsuredPerson_Number;
        }

        public String getSel_Certificate_IssuedDate() {
            return Sel_Certificate_IssuedDate;
        }

        public void setSel_Certificate_IssuedDate(String Sel_Certificate_IssuedDate) {
            this.Sel_Certificate_IssuedDate = Sel_Certificate_IssuedDate;
        }

        public String getSel_Certificate_ExpiredDate() {
            return Sel_Certificate_ExpiredDate;
        }

        public void setSel_Certificate_ExpiredDate(String Sel_Certificate_ExpiredDate) {
            this.Sel_Certificate_ExpiredDate = Sel_Certificate_ExpiredDate;
        }

        public String getSel_Pi_Money_Name1() {
            return Sel_Pi_Money_Name1;
        }

        public void setSel_Pi_Money_Name1(String Sel_Pi_Money_Name1) {
            this.Sel_Pi_Money_Name1 = Sel_Pi_Money_Name1;
        }

        public String getSel_Pi_Money_Name2() {
            return Sel_Pi_Money_Name2;
        }

        public void setSel_Pi_Money_Name2(String Sel_Pi_Money_Name2) {
            this.Sel_Pi_Money_Name2 = Sel_Pi_Money_Name2;
        }

        public String getSel_Pi_Money_Class() {
            return Sel_Pi_Money_Class;
        }

        public void setSel_Pi_Money_Class(String Sel_Pi_Money_Class) {
            this.Sel_Pi_Money_Class = Sel_Pi_Money_Class;
        }

        public Pi_Money_Info[] getPi_Money_Info() {
            return Pi_Money_Info;
        }

        public void setPi_Money_Info(Pi_Money_Info[] Pi_Money_Info) {
            this.Pi_Money_Info = Pi_Money_Info;
        }

    }

    public static class Pi_Etc_Money_Information {

        /**
         * 選択連番
         */
        private String Sel_Pi_Etc_Money_Number;

        /**
         * 開始日
         */
        private String Sel_Pi_Etc_Money_StartDate;

        /**
         * 期間開始日
         */
        private String Chk_Pi_Etc_Money_StartDate;

        /**
         * 期間終了日（開始日の月末）
         */
        private String Chk_Pi_Etc_Money_EndDate;

        /**
         * 上限額１
         */
        private String Chk_Pi_Etc_Money_Money1;

        /**
         * 他一部負担額累計
         */
        private String Chk_Total_Money2;

        /**
         * 自院負担額合計
         */
        private String Chk_Total_My_Money;

        private Pi_Etc_Money_Info[] Pi_Etc_Money_Info;

        public String getSel_Pi_Etc_Money_Number() {
            return Sel_Pi_Etc_Money_Number;
        }

        public void setSel_Pi_Etc_Money_Number(String Sel_Pi_Etc_Money_Number) {
            this.Sel_Pi_Etc_Money_Number = Sel_Pi_Etc_Money_Number;
        }

        public String getSel_Pi_Etc_Money_StartDate() {
            return Sel_Pi_Etc_Money_StartDate;
        }

        public void setSel_Pi_Etc_Money_StartDate(String Sel_Pi_Etc_Money_StartDate) {
            this.Sel_Pi_Etc_Money_StartDate = Sel_Pi_Etc_Money_StartDate;
        }

        public String getChk_Pi_Etc_Money_StartDate() {
            return Chk_Pi_Etc_Money_StartDate;
        }

        public void setChk_Pi_Etc_Money_StartDate(String Chk_Pi_Etc_Money_StartDate) {
            this.Chk_Pi_Etc_Money_StartDate = Chk_Pi_Etc_Money_StartDate;
        }

        public String getChk_Pi_Etc_Money_EndDate() {
            return Chk_Pi_Etc_Money_EndDate;
        }

        public void setChk_Pi_Etc_Money_EndDate(String Chk_Pi_Etc_Money_EndDate) {
            this.Chk_Pi_Etc_Money_EndDate = Chk_Pi_Etc_Money_EndDate;
        }

        public String getChk_Pi_Etc_Money_Money1() {
            return Chk_Pi_Etc_Money_Money1;
        }

        public void setChk_Pi_Etc_Money_Money1(String Chk_Pi_Etc_Money_Money1) {
            this.Chk_Pi_Etc_Money_Money1 = Chk_Pi_Etc_Money_Money1;
        }

        public String getChk_Total_Money2() {
            return Chk_Total_Money2;
        }

        public void setChk_Total_Money2(String Chk_Total_Money2) {
            this.Chk_Total_Money2 = Chk_Total_Money2;
        }

        public String getChk_Total_My_Money() {
            return Chk_Total_My_Money;
        }

        public void setChk_Total_My_Money(String Chk_Total_My_Money) {
            this.Chk_Total_My_Money = Chk_Total_My_Money;
        }

        public Pi_Etc_Money_Info[] getPi_Etc_Money_Info() {
            return Pi_Etc_Money_Info;
        }

        public void setPi_Etc_Money_Info(Pi_Etc_Money_Info[] Pi_Etc_Money_Info) {
            this.Pi_Etc_Money_Info = Pi_Etc_Money_Info;
        }

    }

    public static class PublicInsurance_Info {

        private String PublicInsurance_Id;

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsuredPerson_Number;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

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

        public String getPublicInsurance_Name() {
            return PublicInsurance_Name;
        }

        public void setPublicInsurance_Name(String PublicInsurance_Name) {
            this.PublicInsurance_Name = PublicInsurance_Name;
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

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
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

        private String Pi_Money_ExpiredDate;

        /**
         * 上限額１
         */
        private String Pi_Money_Money1;

        /**
         * 上限額２
         */
        private String Pi_Money_Money2;

        /**
         * 公費他一部負担額設定有
         */
        private String Pi_Money_Etc_Class;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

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

        public String getPi_Money_Etc_Class() {
            return Pi_Money_Etc_Class;
        }

        public void setPi_Money_Etc_Class(String Pi_Money_Etc_Class) {
            this.Pi_Money_Etc_Class = Pi_Money_Etc_Class;
        }

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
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

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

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

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

        public String getPatient_Result_Message() {
            return Patient_Result_Message;
        }

        public void setPatient_Result_Message(String Patient_Result_Message) {
            this.Patient_Result_Message = Patient_Result_Message;
        }

    }

}
