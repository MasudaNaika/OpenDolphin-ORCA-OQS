package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res6.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res6 {

    private Medicalv3res6 medicalv3res6;

    public Medicalv3res6 getMedicalv3res6() {
        return medicalv3res6;
    }

    public void setMedicalv3res6(Medicalv3res6 medicalv3res6) {
        this.medicalv3res6 = medicalv3res6;
    }

    public static class Medicalv3res6 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * 診療年月
         */
        private String Perform_Date;

        /**
         * 診療科
         */
        private String Department_Code;

        private String Department_Name;

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 受診履歴情報リスト
         */
        private Medical_List_Information[] Medical_List_Information;

        /**
         * 保険組合せ情報
         */
        private HealthInsurance_Combination_Information HealthInsurance_Combination_Information;

        /**
         * 一括変更内容（リクエスト＝０２）
         */
        private Change_Information Change_Information;

        /**
         * 変更後、収納情報（リクエスト＝０２）
         */
        private Update_List_Information Update_List_Information;

        /**
         * ワーニングメッセージ
         */
        private Change_Warning_Information Change_Warning_Information;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Name() {
            return Department_Name;
        }

        public void setDepartment_Name(String Department_Name) {
            this.Department_Name = Department_Name;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Medical_List_Information[] getMedical_List_Information() {
            return Medical_List_Information;
        }

        public void setMedical_List_Information(Medical_List_Information[] Medical_List_Information) {
            this.Medical_List_Information = Medical_List_Information;
        }

        public HealthInsurance_Combination_Information getHealthInsurance_Combination_Information() {
            return HealthInsurance_Combination_Information;
        }

        public void setHealthInsurance_Combination_Information(HealthInsurance_Combination_Information HealthInsurance_Combination_Information) {
            this.HealthInsurance_Combination_Information = HealthInsurance_Combination_Information;
        }

        public Change_Information getChange_Information() {
            return Change_Information;
        }

        public void setChange_Information(Change_Information Change_Information) {
            this.Change_Information = Change_Information;
        }

        public Update_List_Information getUpdate_List_Information() {
            return Update_List_Information;
        }

        public void setUpdate_List_Information(Update_List_Information Update_List_Information) {
            this.Update_List_Information = Update_List_Information;
        }

        public Change_Warning_Information getChange_Warning_Information() {
            return Change_Warning_Information;
        }

        public void setChange_Warning_Information(Change_Warning_Information Change_Warning_Information) {
            this.Change_Warning_Information = Change_Warning_Information;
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

    public static class Medical_List_Information {

        /**
         * 診療日付
         */
        private String Perform_Date;

        /**
         * 伝票番号
         */
        private String Invoice_Number;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 同日連番
         */
        private String Sequential_Number;

        /**
         * 保険組合せ負担割合
         */
        private String Insurance_Combination_Rate;

        private String Insurance_Combination_StartDate;

        private String Insurance_Combination_ExpiredDate;

        /**
         * 保険情報
         */
        private String InsuranceProvider_Class;

        private String InsuranceProvider_WholeName;

        private String InsuranceProvider_Number;

        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 保険組合せ状態
         */
        private String Insurance_Combination_Mode;

        /**
         * 入院調剤料のみ算定した履歴
         */
        private Ad_Dispensing_Information Ad_Dispensing_Information;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getSequential_Number() {
            return Sequential_Number;
        }

        public void setSequential_Number(String Sequential_Number) {
            this.Sequential_Number = Sequential_Number;
        }

        public String getInsurance_Combination_Rate() {
            return Insurance_Combination_Rate;
        }

        public void setInsurance_Combination_Rate(String Insurance_Combination_Rate) {
            this.Insurance_Combination_Rate = Insurance_Combination_Rate;
        }

        public String getInsurance_Combination_StartDate() {
            return Insurance_Combination_StartDate;
        }

        public void setInsurance_Combination_StartDate(String Insurance_Combination_StartDate) {
            this.Insurance_Combination_StartDate = Insurance_Combination_StartDate;
        }

        public String getInsurance_Combination_ExpiredDate() {
            return Insurance_Combination_ExpiredDate;
        }

        public void setInsurance_Combination_ExpiredDate(String Insurance_Combination_ExpiredDate) {
            this.Insurance_Combination_ExpiredDate = Insurance_Combination_ExpiredDate;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public String getInsurance_Combination_Mode() {
            return Insurance_Combination_Mode;
        }

        public void setInsurance_Combination_Mode(String Insurance_Combination_Mode) {
            this.Insurance_Combination_Mode = Insurance_Combination_Mode;
        }

        public Ad_Dispensing_Information getAd_Dispensing_Information() {
            return Ad_Dispensing_Information;
        }

        public void setAd_Dispensing_Information(Ad_Dispensing_Information Ad_Dispensing_Information) {
            this.Ad_Dispensing_Information = Ad_Dispensing_Information;
        }

    }

    public static class HealthInsurance_Combination_Information {

        private HealthInsurance_Combination_Info[] HealthInsurance_Combination_Info;

        public HealthInsurance_Combination_Info[] getHealthInsurance_Combination_Info() {
            return HealthInsurance_Combination_Info;
        }

        public void setHealthInsurance_Combination_Info(HealthInsurance_Combination_Info[] HealthInsurance_Combination_Info) {
            this.HealthInsurance_Combination_Info = HealthInsurance_Combination_Info;
        }

    }

    public static class Change_Information {

        /**
         * 前保険組合せ番号
         */
        private String Bf_Insurance_Combination_Number;

        /**
         * 後保険組合せ番号
         */
        private String Af_Insurance_Combination_Number;

        /**
         * 変更期間
         */
        private String Md_Start_Day;

        private String Md_End_Day;

        /**
         * 収納一括更新区分
         */
        private String Income_Change;

        public String getBf_Insurance_Combination_Number() {
            return Bf_Insurance_Combination_Number;
        }

        public void setBf_Insurance_Combination_Number(String Bf_Insurance_Combination_Number) {
            this.Bf_Insurance_Combination_Number = Bf_Insurance_Combination_Number;
        }

        public String getAf_Insurance_Combination_Number() {
            return Af_Insurance_Combination_Number;
        }

        public void setAf_Insurance_Combination_Number(String Af_Insurance_Combination_Number) {
            this.Af_Insurance_Combination_Number = Af_Insurance_Combination_Number;
        }

        public String getMd_Start_Day() {
            return Md_Start_Day;
        }

        public void setMd_Start_Day(String Md_Start_Day) {
            this.Md_Start_Day = Md_Start_Day;
        }

        public String getMd_End_Day() {
            return Md_End_Day;
        }

        public void setMd_End_Day(String Md_End_Day) {
            this.Md_End_Day = Md_End_Day;
        }

        public String getIncome_Change() {
            return Income_Change;
        }

        public void setIncome_Change(String Income_Change) {
            this.Income_Change = Income_Change;
        }

    }

    public static class Update_List_Information {

        private Update_List_Info[] Update_List_Info;

        public Update_List_Info[] getUpdate_List_Info() {
            return Update_List_Info;
        }

        public void setUpdate_List_Info(Update_List_Info[] Update_List_Info) {
            this.Update_List_Info = Update_List_Info;
        }

    }

    public static class Change_Warning_Information {

        private Change_Warning_Info[] Change_Warning_Info;

        public Change_Warning_Info[] getChange_Warning_Info() {
            return Change_Warning_Info;
        }

        public void setChange_Warning_Info(Change_Warning_Info[] Change_Warning_Info) {
            this.Change_Warning_Info = Change_Warning_Info;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Rate_Outpatient;

        private String Money_Outpatient;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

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

        public String getPublicInsurer_Number() {
            return PublicInsurer_Number;
        }

        public void setPublicInsurer_Number(String PublicInsurer_Number) {
            this.PublicInsurer_Number = PublicInsurer_Number;
        }

        public String getPublicInsuredPerson_Number() {
            return PublicInsuredPerson_Number;
        }

        public void setPublicInsuredPerson_Number(String PublicInsuredPerson_Number) {
            this.PublicInsuredPerson_Number = PublicInsuredPerson_Number;
        }

        public String getRate_Outpatient() {
            return Rate_Outpatient;
        }

        public void setRate_Outpatient(String Rate_Outpatient) {
            this.Rate_Outpatient = Rate_Outpatient;
        }

        public String getMoney_Outpatient() {
            return Money_Outpatient;
        }

        public void setMoney_Outpatient(String Money_Outpatient) {
            this.Money_Outpatient = Money_Outpatient;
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

    public static class Ad_Dispensing_Information {

        private String Ad_Dispensing_Mode;

        public String getAd_Dispensing_Mode() {
            return Ad_Dispensing_Mode;
        }

        public void setAd_Dispensing_Mode(String Ad_Dispensing_Mode) {
            this.Ad_Dispensing_Mode = Ad_Dispensing_Mode;
        }

    }

    public static class HealthInsurance_Combination_Info {

        private String Insurance_Combination_Number;

        private String Insurance_Combination_Rate;

        private String Insurance_Combination_StartDate;

        private String Insurance_Combination_ExpiredDate;

        /**
         * 保険組合せ保険公費情報
         */
        private String InsuranceProvider_Class;

        private String InsuranceProvider_WholeName;

        private String InsuranceProvider_Number;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        /**
         * 枝番
         */
        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private PublicInsurance_Information[] PublicInsurance_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_Rate() {
            return Insurance_Combination_Rate;
        }

        public void setInsurance_Combination_Rate(String Insurance_Combination_Rate) {
            this.Insurance_Combination_Rate = Insurance_Combination_Rate;
        }

        public String getInsurance_Combination_StartDate() {
            return Insurance_Combination_StartDate;
        }

        public void setInsurance_Combination_StartDate(String Insurance_Combination_StartDate) {
            this.Insurance_Combination_StartDate = Insurance_Combination_StartDate;
        }

        public String getInsurance_Combination_ExpiredDate() {
            return Insurance_Combination_ExpiredDate;
        }

        public void setInsurance_Combination_ExpiredDate(String Insurance_Combination_ExpiredDate) {
            this.Insurance_Combination_ExpiredDate = Insurance_Combination_ExpiredDate;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getHealthInsuredPerson_Symbol() {
            return HealthInsuredPerson_Symbol;
        }

        public void setHealthInsuredPerson_Symbol(String HealthInsuredPerson_Symbol) {
            this.HealthInsuredPerson_Symbol = HealthInsuredPerson_Symbol;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

        public String getHealthInsuredPerson_Branch_Number() {
            return HealthInsuredPerson_Branch_Number;
        }

        public void setHealthInsuredPerson_Branch_Number(String HealthInsuredPerson_Branch_Number) {
            this.HealthInsuredPerson_Branch_Number = HealthInsuredPerson_Branch_Number;
        }

        public String getHealthInsuredPerson_Continuation() {
            return HealthInsuredPerson_Continuation;
        }

        public void setHealthInsuredPerson_Continuation(String HealthInsuredPerson_Continuation) {
            this.HealthInsuredPerson_Continuation = HealthInsuredPerson_Continuation;
        }

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getHealthInsuredPerson_Assistance_Name() {
            return HealthInsuredPerson_Assistance_Name;
        }

        public void setHealthInsuredPerson_Assistance_Name(String HealthInsuredPerson_Assistance_Name) {
            this.HealthInsuredPerson_Assistance_Name = HealthInsuredPerson_Assistance_Name;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Update_List_Info {

        /**
         * 診療日付
         */
        private String Perform_Date;

        /**
         * 伝票番号
         */
        private String Invoice_Number;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 収納負担割合
         */
        private String Rate_Cd;

        /**
         * 伝票発行日
         */
        private String Invoice_Date;

        /**
         * 変更前請求額
         */
        private String Bf_Ac_Money;

        /**
         * 変更後請求額
         */
        private String Af_Ac_Money;

        /**
         * 変更メッセージ
         */
        private String Dc_Message;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getRate_Cd() {
            return Rate_Cd;
        }

        public void setRate_Cd(String Rate_Cd) {
            this.Rate_Cd = Rate_Cd;
        }

        public String getInvoice_Date() {
            return Invoice_Date;
        }

        public void setInvoice_Date(String Invoice_Date) {
            this.Invoice_Date = Invoice_Date;
        }

        public String getBf_Ac_Money() {
            return Bf_Ac_Money;
        }

        public void setBf_Ac_Money(String Bf_Ac_Money) {
            this.Bf_Ac_Money = Bf_Ac_Money;
        }

        public String getAf_Ac_Money() {
            return Af_Ac_Money;
        }

        public void setAf_Ac_Money(String Af_Ac_Money) {
            this.Af_Ac_Money = Af_Ac_Money;
        }

        public String getDc_Message() {
            return Dc_Message;
        }

        public void setDc_Message(String Dc_Message) {
            this.Dc_Message = Dc_Message;
        }

    }

    public static class Change_Warning_Info {

        private String Change_Warning;

        private String Change_Warning_Message;

        public String getChange_Warning() {
            return Change_Warning;
        }

        public void setChange_Warning(String Change_Warning) {
            this.Change_Warning = Change_Warning;
        }

        public String getChange_Warning_Message() {
            return Change_Warning_Message;
        }

        public void setChange_Warning_Message(String Change_Warning_Message) {
            this.Change_Warning_Message = Change_Warning_Message;
        }

    }

}
