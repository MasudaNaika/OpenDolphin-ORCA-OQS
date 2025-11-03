package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res4.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res4 {

    private Patientmodv3res4 patientmodv3res4;

    public Patientmodv3res4 getPatientmodv3res4() {
        return patientmodv3res4;
    }

    public void setPatientmodv3res4(Patientmodv3res4 patientmodv3res4) {
        this.patientmodv3res4 = patientmodv3res4;
    }

    public static class Patientmodv3res4 {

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
         * 低所得者２情報（低所得者履歴）
         */
        private Income_Information Income_Information;

        /**
         * 低所得者１情報（年金履歴）
         */
        private Pension_Information Pension_Information;

        /**
         * 旧姓履歴
         */
        private Maiden_Information Maiden_Information;

        /**
         * 特記事項
         */
        private Special_Notes_Information Special_Notes_Information;

        /**
         * 患者個別情報
         */
        private Personally_Information Personally_Information;

        /**
         * エラーメッセージ
         */
        private Patient_Message_Information Patient_Message_Information;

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

        public Income_Information getIncome_Information() {
            return Income_Information;
        }

        public void setIncome_Information(Income_Information Income_Information) {
            this.Income_Information = Income_Information;
        }

        public Pension_Information getPension_Information() {
            return Pension_Information;
        }

        public void setPension_Information(Pension_Information Pension_Information) {
            this.Pension_Information = Pension_Information;
        }

        public Maiden_Information getMaiden_Information() {
            return Maiden_Information;
        }

        public void setMaiden_Information(Maiden_Information Maiden_Information) {
            this.Maiden_Information = Maiden_Information;
        }

        public Special_Notes_Information getSpecial_Notes_Information() {
            return Special_Notes_Information;
        }

        public void setSpecial_Notes_Information(Special_Notes_Information Special_Notes_Information) {
            this.Special_Notes_Information = Special_Notes_Information;
        }

        public Personally_Information getPersonally_Information() {
            return Personally_Information;
        }

        public void setPersonally_Information(Personally_Information Personally_Information) {
            this.Personally_Information = Personally_Information;
        }

        public Patient_Message_Information getPatient_Message_Information() {
            return Patient_Message_Information;
        }

        public void setPatient_Message_Information(Patient_Message_Information Patient_Message_Information) {
            this.Patient_Message_Information = Patient_Message_Information;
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

    public static class Income_Information {

        private Income_Info[] Income_Info;

        public Income_Info[] getIncome_Info() {
            return Income_Info;
        }

        public void setIncome_Info(Income_Info[] Income_Info) {
            this.Income_Info = Income_Info;
        }

    }

    public static class Pension_Information {

        private Pension_Info[] Pension_Info;

        public Pension_Info[] getPension_Info() {
            return Pension_Info;
        }

        public void setPension_Info(Pension_Info[] Pension_Info) {
            this.Pension_Info = Pension_Info;
        }

    }

    public static class Maiden_Information {

        private Maiden_Info[] Maiden_Info;

        public Maiden_Info[] getMaiden_Info() {
            return Maiden_Info;
        }

        public void setMaiden_Info(Maiden_Info[] Maiden_Info) {
            this.Maiden_Info = Maiden_Info;
        }

    }

    public static class Special_Notes_Information {

        private Special_Notes_Info[] Special_Notes_Info;

        public Special_Notes_Info[] getSpecial_Notes_Info() {
            return Special_Notes_Info;
        }

        public void setSpecial_Notes_Info(Special_Notes_Info[] Special_Notes_Info) {
            this.Special_Notes_Info = Special_Notes_Info;
        }

    }

    public static class Personally_Information {

        private Personally_Info Personally_Info;

        public Personally_Info getPersonally_Info() {
            return Personally_Info;
        }

        public void setPersonally_Info(Personally_Info Personally_Info) {
            this.Personally_Info = Personally_Info;
        }

    }

    public static class Patient_Message_Information {

        private Patient_Message_Info[] Patient_Message_Info;

        public Patient_Message_Info[] getPatient_Message_Info() {
            return Patient_Message_Info;
        }

        public void setPatient_Message_Info(Patient_Message_Info[] Patient_Message_Info) {
            this.Patient_Message_Info = Patient_Message_Info;
        }

    }

    public static class Income_Info {

        /**
         * 認定開始日
         */
        private String Income_StartDate;

        private String Income_ExpiredDate;

        /**
         * 標準負担額減額開始日
         */
        private String Income_Reduction_Date;

        /**
         * 長期入院該当年月日
         */
        private String Income_Long_Period_Date;

        /**
         * 認定範囲区分
         */
        private String Income_Certificate_Code;

        private String Income_Certificate_Code_Name;

        /**
         * 境界層該当区分
         */
        private String Income_Boundary_Code;

        private String Income_Boundary_Code_Name;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getIncome_StartDate() {
            return Income_StartDate;
        }

        public void setIncome_StartDate(String Income_StartDate) {
            this.Income_StartDate = Income_StartDate;
        }

        public String getIncome_ExpiredDate() {
            return Income_ExpiredDate;
        }

        public void setIncome_ExpiredDate(String Income_ExpiredDate) {
            this.Income_ExpiredDate = Income_ExpiredDate;
        }

        public String getIncome_Reduction_Date() {
            return Income_Reduction_Date;
        }

        public void setIncome_Reduction_Date(String Income_Reduction_Date) {
            this.Income_Reduction_Date = Income_Reduction_Date;
        }

        public String getIncome_Long_Period_Date() {
            return Income_Long_Period_Date;
        }

        public void setIncome_Long_Period_Date(String Income_Long_Period_Date) {
            this.Income_Long_Period_Date = Income_Long_Period_Date;
        }

        public String getIncome_Certificate_Code() {
            return Income_Certificate_Code;
        }

        public void setIncome_Certificate_Code(String Income_Certificate_Code) {
            this.Income_Certificate_Code = Income_Certificate_Code;
        }

        public String getIncome_Certificate_Code_Name() {
            return Income_Certificate_Code_Name;
        }

        public void setIncome_Certificate_Code_Name(String Income_Certificate_Code_Name) {
            this.Income_Certificate_Code_Name = Income_Certificate_Code_Name;
        }

        public String getIncome_Boundary_Code() {
            return Income_Boundary_Code;
        }

        public void setIncome_Boundary_Code(String Income_Boundary_Code) {
            this.Income_Boundary_Code = Income_Boundary_Code;
        }

        public String getIncome_Boundary_Code_Name() {
            return Income_Boundary_Code_Name;
        }

        public void setIncome_Boundary_Code_Name(String Income_Boundary_Code_Name) {
            this.Income_Boundary_Code_Name = Income_Boundary_Code_Name;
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

    public static class Pension_Info {

        /**
         * 認定開始日
         */
        private String Pension_StartDate;

        private String Pension_ExpiredDate;

        /**
         * 標準負担額減額開始日
         */
        private String Pension_Reduction_Date;

        /**
         * 老齢福祉年金受給者証区分
         */
        private String Pension_Welfare_Code;

        /**
         * 認定範囲区分
         */
        private String Pension_Certificate_Code;

        private String Pension_Certificate_Code_Name;

        /**
         * 境界層該当区分
         */
        private String Pension_Boundary_Code;

        private String Pension_Boundary_Code_Name;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getPension_StartDate() {
            return Pension_StartDate;
        }

        public void setPension_StartDate(String Pension_StartDate) {
            this.Pension_StartDate = Pension_StartDate;
        }

        public String getPension_ExpiredDate() {
            return Pension_ExpiredDate;
        }

        public void setPension_ExpiredDate(String Pension_ExpiredDate) {
            this.Pension_ExpiredDate = Pension_ExpiredDate;
        }

        public String getPension_Reduction_Date() {
            return Pension_Reduction_Date;
        }

        public void setPension_Reduction_Date(String Pension_Reduction_Date) {
            this.Pension_Reduction_Date = Pension_Reduction_Date;
        }

        public String getPension_Welfare_Code() {
            return Pension_Welfare_Code;
        }

        public void setPension_Welfare_Code(String Pension_Welfare_Code) {
            this.Pension_Welfare_Code = Pension_Welfare_Code;
        }

        public String getPension_Certificate_Code() {
            return Pension_Certificate_Code;
        }

        public void setPension_Certificate_Code(String Pension_Certificate_Code) {
            this.Pension_Certificate_Code = Pension_Certificate_Code;
        }

        public String getPension_Certificate_Code_Name() {
            return Pension_Certificate_Code_Name;
        }

        public void setPension_Certificate_Code_Name(String Pension_Certificate_Code_Name) {
            this.Pension_Certificate_Code_Name = Pension_Certificate_Code_Name;
        }

        public String getPension_Boundary_Code() {
            return Pension_Boundary_Code;
        }

        public void setPension_Boundary_Code(String Pension_Boundary_Code) {
            this.Pension_Boundary_Code = Pension_Boundary_Code;
        }

        public String getPension_Boundary_Code_Name() {
            return Pension_Boundary_Code_Name;
        }

        public void setPension_Boundary_Code_Name(String Pension_Boundary_Code_Name) {
            this.Pension_Boundary_Code_Name = Pension_Boundary_Code_Name;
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

    public static class Maiden_Info {

        /**
         * 変更日付
         */
        private String Maiden_Change_Date;

        /**
         * 旧姓カナ氏名
         */
        private String WholeName_inKana;

        /**
         * 旧姓氏名
         */
        private String WholeName;

        /**
         * 旧姓通称名
         */
        private String NickName;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getMaiden_Change_Date() {
            return Maiden_Change_Date;
        }

        public void setMaiden_Change_Date(String Maiden_Change_Date) {
            this.Maiden_Change_Date = Maiden_Change_Date;
        }

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getNickName() {
            return NickName;
        }

        public void setNickName(String NickName) {
            this.NickName = NickName;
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

    public static class Special_Notes_Info {

        /**
         * 入外区分
         */
        private String Special_Notes_InOut;

        private String Special_Notes_InOut_Name;

        /**
         * レセ電区分
         */
        private String Special_Notes_Receipt_Code;

        /**
         * レセ電区分名称
         */
        private String Special_Notes_Receipt_Code_Name;

        /**
         * 開始年月
         */
        private String Special_Notes_StartDate;

        private String Special_Notes_ExpiredDate;

        /**
         * エラーコード
         */
        private String Patient_Result;

        private String Patient_Result_Message;

        public String getSpecial_Notes_InOut() {
            return Special_Notes_InOut;
        }

        public void setSpecial_Notes_InOut(String Special_Notes_InOut) {
            this.Special_Notes_InOut = Special_Notes_InOut;
        }

        public String getSpecial_Notes_InOut_Name() {
            return Special_Notes_InOut_Name;
        }

        public void setSpecial_Notes_InOut_Name(String Special_Notes_InOut_Name) {
            this.Special_Notes_InOut_Name = Special_Notes_InOut_Name;
        }

        public String getSpecial_Notes_Receipt_Code() {
            return Special_Notes_Receipt_Code;
        }

        public void setSpecial_Notes_Receipt_Code(String Special_Notes_Receipt_Code) {
            this.Special_Notes_Receipt_Code = Special_Notes_Receipt_Code;
        }

        public String getSpecial_Notes_Receipt_Code_Name() {
            return Special_Notes_Receipt_Code_Name;
        }

        public void setSpecial_Notes_Receipt_Code_Name(String Special_Notes_Receipt_Code_Name) {
            this.Special_Notes_Receipt_Code_Name = Special_Notes_Receipt_Code_Name;
        }

        public String getSpecial_Notes_StartDate() {
            return Special_Notes_StartDate;
        }

        public void setSpecial_Notes_StartDate(String Special_Notes_StartDate) {
            this.Special_Notes_StartDate = Special_Notes_StartDate;
        }

        public String getSpecial_Notes_ExpiredDate() {
            return Special_Notes_ExpiredDate;
        }

        public void setSpecial_Notes_ExpiredDate(String Special_Notes_ExpiredDate) {
            this.Special_Notes_ExpiredDate = Special_Notes_ExpiredDate;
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

    public static class Personally_Info {

        /**
         * 出生時体重
         */
        private String Birth_Weight;

        /**
         * 地域包括診療対象疾病
         */
        private Community_Disease[] Community_Disease;

        /**
         * 認知症地域包括診療
         */
        private String Community_Disease2;

        /**
         * 小児かかりつけ診療
         */
        private String Community_Disease3;

        /**
         * 妊婦設定
         */
        private String Pregnant_Class;

        public String getBirth_Weight() {
            return Birth_Weight;
        }

        public void setBirth_Weight(String Birth_Weight) {
            this.Birth_Weight = Birth_Weight;
        }

        public Community_Disease[] getCommunity_Disease() {
            return Community_Disease;
        }

        public void setCommunity_Disease(Community_Disease[] Community_Disease) {
            this.Community_Disease = Community_Disease;
        }

        public String getCommunity_Disease2() {
            return Community_Disease2;
        }

        public void setCommunity_Disease2(String Community_Disease2) {
            this.Community_Disease2 = Community_Disease2;
        }

        public String getCommunity_Disease3() {
            return Community_Disease3;
        }

        public void setCommunity_Disease3(String Community_Disease3) {
            this.Community_Disease3 = Community_Disease3;
        }

        public String getPregnant_Class() {
            return Pregnant_Class;
        }

        public void setPregnant_Class(String Pregnant_Class) {
            this.Pregnant_Class = Pregnant_Class;
        }

    }

    public static class Community_Disease {

        private String Target_Disease;

        public String getTarget_Disease() {
            return Target_Disease;
        }

        public void setTarget_Disease(String Target_Disease) {
            this.Target_Disease = Target_Disease;
        }

    }

    public static class Patient_Message_Info {

        private String Patient_Result;

        private String Patient_Result_Message;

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
