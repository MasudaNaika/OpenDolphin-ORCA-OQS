package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3res3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3res3 {

    private Patientmodv3res3 patientmodv3res3;

    public Patientmodv3res3 getPatientmodv3res3() {
        return patientmodv3res3;
    }

    public void setPatientmodv3res3(Patientmodv3res3 patientmodv3res3) {
        this.patientmodv3res3 = patientmodv3res3;
    }

    public static class Patientmodv3res3 {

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

        private String Base_Date;

        private Patient_Information Patient_Information;

        /**
         * 労災情報
         */
        private Accident_Insurance_Information Accident_Insurance_Information;

        /**
         * 保険組合せ情報
         */
        private HealthInsurance_Combination_Information HealthInsurance_Combination_Information;

        /**
         * エラーメッセージ
         */
        private Patient_Message_Information Patient_Message_Information;

        /**
         * ワーニングメッセージ
         */
        private Patient_Warning_Information Patient_Warning_Information;

        /**
         * 確認メッセージ
         */
        private Patient_Select_Information Patient_Select_Information;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Accident_Insurance_Information getAccident_Insurance_Information() {
            return Accident_Insurance_Information;
        }

        public void setAccident_Insurance_Information(Accident_Insurance_Information Accident_Insurance_Information) {
            this.Accident_Insurance_Information = Accident_Insurance_Information;
        }

        public HealthInsurance_Combination_Information getHealthInsurance_Combination_Information() {
            return HealthInsurance_Combination_Information;
        }

        public void setHealthInsurance_Combination_Information(HealthInsurance_Combination_Information HealthInsurance_Combination_Information) {
            this.HealthInsurance_Combination_Information = HealthInsurance_Combination_Information;
        }

        public Patient_Message_Information getPatient_Message_Information() {
            return Patient_Message_Information;
        }

        public void setPatient_Message_Information(Patient_Message_Information Patient_Message_Information) {
            this.Patient_Message_Information = Patient_Message_Information;
        }

        public Patient_Warning_Information getPatient_Warning_Information() {
            return Patient_Warning_Information;
        }

        public void setPatient_Warning_Information(Patient_Warning_Information Patient_Warning_Information) {
            this.Patient_Warning_Information = Patient_Warning_Information;
        }

        public Patient_Select_Information getPatient_Select_Information() {
            return Patient_Select_Information;
        }

        public void setPatient_Select_Information(Patient_Select_Information Patient_Select_Information) {
            this.Patient_Select_Information = Patient_Select_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private Home_Address_Information Home_Address_Information;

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

        public Home_Address_Information getHome_Address_Information() {
            return Home_Address_Information;
        }

        public void setHome_Address_Information(Home_Address_Information Home_Address_Information) {
            this.Home_Address_Information = Home_Address_Information;
        }

    }

    public static class Accident_Insurance_Information {

        private Accident_Insurance_Info[] Accident_Insurance_Info;

        public Accident_Insurance_Info[] getAccident_Insurance_Info() {
            return Accident_Insurance_Info;
        }

        public void setAccident_Insurance_Info(Accident_Insurance_Info[] Accident_Insurance_Info) {
            this.Accident_Insurance_Info = Accident_Insurance_Info;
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

    public static class Patient_Message_Information {

        private Patient_Message_Info[] Patient_Message_Info;

        public Patient_Message_Info[] getPatient_Message_Info() {
            return Patient_Message_Info;
        }

        public void setPatient_Message_Info(Patient_Message_Info[] Patient_Message_Info) {
            this.Patient_Message_Info = Patient_Message_Info;
        }

    }

    public static class Patient_Warning_Information {

        private Patient_Warning_Info[] Patient_Warning_Info;

        public Patient_Warning_Info[] getPatient_Warning_Info() {
            return Patient_Warning_Info;
        }

        public void setPatient_Warning_Info(Patient_Warning_Info[] Patient_Warning_Info) {
            this.Patient_Warning_Info = Patient_Warning_Info;
        }

    }

    public static class Patient_Select_Information {

        private String Patient_Select;

        private String Patient_Select_Message;

        public String getPatient_Select() {
            return Patient_Select;
        }

        public void setPatient_Select(String Patient_Select) {
            this.Patient_Select = Patient_Select;
        }

        public String getPatient_Select_Message() {
            return Patient_Select_Message;
        }

        public void setPatient_Select_Message(String Patient_Select_Message) {
            this.Patient_Select_Message = Patient_Select_Message;
        }

    }

    public static class Home_Address_Information {

        private String WholeAddress1;

        private String WholeAddress2;

        public String getWholeAddress1() {
            return WholeAddress1;
        }

        public void setWholeAddress1(String WholeAddress1) {
            this.WholeAddress1 = WholeAddress1;
        }

        public String getWholeAddress2() {
            return WholeAddress2;
        }

        public void setWholeAddress2(String WholeAddress2) {
            this.WholeAddress2 = WholeAddress2;
        }

    }

    public static class Accident_Insurance_Info {

        /**
         * 処理区分
         */
        private String Accident_Mode;

        /**
         * 労災保険ＩＤ
         */
        private String InsuranceProvider_Id;

        /**
         * 労災公費ＩＤ
         */
        private String PublicInsurance_Id;

        /**
         * 労災保険の種類
         */
        private String InsuranceProvider_Class;

        private String InsuranceProvider_Name;

        /**
         * 労災保険区分
         */
        private String Accident_Insurance;

        /**
         * 労災保険名称
         */
        private String Accident_Insurance_WholeName;

        /**
         * 傷病の部位
         */
        private String Disease_Location;

        /**
         * 傷病年月日
         */
        private String Disease_Date;

        /**
         * 療養開始日
         */
        private String Accident_StartDate;

        /**
         * 療養終了日
         */
        private String Accident_ExpiredDate;

        /**
         * 労働保険番号
         */
        private String Accident_Insurance_Number;

        /**
         * 年金証書番号
         */
        private String PensionCertificate_Number;

        /**
         * 災害区分名称
         */
        private String Accident_Class;

        private String Accident_Class_Name;

        /**
         * 労働基準監督署コード
         */
        private String Labor_Station_Code;

        private String Labor_Station_Code_Name;

        /**
         * 新規継続区分
         */
        private String Accident_Continuous;

        private String Accident_Continuous_Name;

        /**
         * 転帰事由
         */
        private String Outcome_Reason;

        private String Outcome_Reason_Name;

        /**
         * 四肢特例区分
         */
        private String Limbs_Exception;

        private String Limbs_Exception_Name;

        private Liability_Office_Information Liability_Office_Information;

        /**
         * 労災レセ回数記載 基準年月
         */
        private String Accident_Base_Month;

        /**
         * 労災レセ回数記載 回数
         */
        private String Accident_Receipt_Count;

        /**
         * 自賠責請求区分
         */
        private String Liability_Insurance;

        private String Liability_Insurance_Name;

        /**
         * 自賠責保険会社名
         */
        private String Liability_Insurance_Office_Name;

        /**
         * 自賠責担当医
         */
        private String Liability_Physician_Code;

        private String Liability_Physician_Code_Name;

        /**
         * 自賠責点数算定区分
         */
        private String Liability_Class;

        private String Liability_Class_Name;

        /**
         * アフターケア 健康管理手帳番号
         */
        private String PersonalHealthRecord_Number;

        private Damage_Class Damage_Class;

        /**
         * 第三者行為 現物支給区分
         */
        private String Third_Party_Supply;

        private String Third_Party_Supply_Name;

        /**
         * 第三者行為 特記事項区分
         */
        private String Third_Party_Report;

        private String Third_Party_Report_Name;

        public String getAccident_Mode() {
            return Accident_Mode;
        }

        public void setAccident_Mode(String Accident_Mode) {
            this.Accident_Mode = Accident_Mode;
        }

        public String getInsuranceProvider_Id() {
            return InsuranceProvider_Id;
        }

        public void setInsuranceProvider_Id(String InsuranceProvider_Id) {
            this.InsuranceProvider_Id = InsuranceProvider_Id;
        }

        public String getPublicInsurance_Id() {
            return PublicInsurance_Id;
        }

        public void setPublicInsurance_Id(String PublicInsurance_Id) {
            this.PublicInsurance_Id = PublicInsurance_Id;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_Name() {
            return InsuranceProvider_Name;
        }

        public void setInsuranceProvider_Name(String InsuranceProvider_Name) {
            this.InsuranceProvider_Name = InsuranceProvider_Name;
        }

        public String getAccident_Insurance() {
            return Accident_Insurance;
        }

        public void setAccident_Insurance(String Accident_Insurance) {
            this.Accident_Insurance = Accident_Insurance;
        }

        public String getAccident_Insurance_WholeName() {
            return Accident_Insurance_WholeName;
        }

        public void setAccident_Insurance_WholeName(String Accident_Insurance_WholeName) {
            this.Accident_Insurance_WholeName = Accident_Insurance_WholeName;
        }

        public String getDisease_Location() {
            return Disease_Location;
        }

        public void setDisease_Location(String Disease_Location) {
            this.Disease_Location = Disease_Location;
        }

        public String getDisease_Date() {
            return Disease_Date;
        }

        public void setDisease_Date(String Disease_Date) {
            this.Disease_Date = Disease_Date;
        }

        public String getAccident_StartDate() {
            return Accident_StartDate;
        }

        public void setAccident_StartDate(String Accident_StartDate) {
            this.Accident_StartDate = Accident_StartDate;
        }

        public String getAccident_ExpiredDate() {
            return Accident_ExpiredDate;
        }

        public void setAccident_ExpiredDate(String Accident_ExpiredDate) {
            this.Accident_ExpiredDate = Accident_ExpiredDate;
        }

        public String getAccident_Insurance_Number() {
            return Accident_Insurance_Number;
        }

        public void setAccident_Insurance_Number(String Accident_Insurance_Number) {
            this.Accident_Insurance_Number = Accident_Insurance_Number;
        }

        public String getPensionCertificate_Number() {
            return PensionCertificate_Number;
        }

        public void setPensionCertificate_Number(String PensionCertificate_Number) {
            this.PensionCertificate_Number = PensionCertificate_Number;
        }

        public String getAccident_Class() {
            return Accident_Class;
        }

        public void setAccident_Class(String Accident_Class) {
            this.Accident_Class = Accident_Class;
        }

        public String getAccident_Class_Name() {
            return Accident_Class_Name;
        }

        public void setAccident_Class_Name(String Accident_Class_Name) {
            this.Accident_Class_Name = Accident_Class_Name;
        }

        public String getLabor_Station_Code() {
            return Labor_Station_Code;
        }

        public void setLabor_Station_Code(String Labor_Station_Code) {
            this.Labor_Station_Code = Labor_Station_Code;
        }

        public String getLabor_Station_Code_Name() {
            return Labor_Station_Code_Name;
        }

        public void setLabor_Station_Code_Name(String Labor_Station_Code_Name) {
            this.Labor_Station_Code_Name = Labor_Station_Code_Name;
        }

        public String getAccident_Continuous() {
            return Accident_Continuous;
        }

        public void setAccident_Continuous(String Accident_Continuous) {
            this.Accident_Continuous = Accident_Continuous;
        }

        public String getAccident_Continuous_Name() {
            return Accident_Continuous_Name;
        }

        public void setAccident_Continuous_Name(String Accident_Continuous_Name) {
            this.Accident_Continuous_Name = Accident_Continuous_Name;
        }

        public String getOutcome_Reason() {
            return Outcome_Reason;
        }

        public void setOutcome_Reason(String Outcome_Reason) {
            this.Outcome_Reason = Outcome_Reason;
        }

        public String getOutcome_Reason_Name() {
            return Outcome_Reason_Name;
        }

        public void setOutcome_Reason_Name(String Outcome_Reason_Name) {
            this.Outcome_Reason_Name = Outcome_Reason_Name;
        }

        public String getLimbs_Exception() {
            return Limbs_Exception;
        }

        public void setLimbs_Exception(String Limbs_Exception) {
            this.Limbs_Exception = Limbs_Exception;
        }

        public String getLimbs_Exception_Name() {
            return Limbs_Exception_Name;
        }

        public void setLimbs_Exception_Name(String Limbs_Exception_Name) {
            this.Limbs_Exception_Name = Limbs_Exception_Name;
        }

        public Liability_Office_Information getLiability_Office_Information() {
            return Liability_Office_Information;
        }

        public void setLiability_Office_Information(Liability_Office_Information Liability_Office_Information) {
            this.Liability_Office_Information = Liability_Office_Information;
        }

        public String getAccident_Base_Month() {
            return Accident_Base_Month;
        }

        public void setAccident_Base_Month(String Accident_Base_Month) {
            this.Accident_Base_Month = Accident_Base_Month;
        }

        public String getAccident_Receipt_Count() {
            return Accident_Receipt_Count;
        }

        public void setAccident_Receipt_Count(String Accident_Receipt_Count) {
            this.Accident_Receipt_Count = Accident_Receipt_Count;
        }

        public String getLiability_Insurance() {
            return Liability_Insurance;
        }

        public void setLiability_Insurance(String Liability_Insurance) {
            this.Liability_Insurance = Liability_Insurance;
        }

        public String getLiability_Insurance_Name() {
            return Liability_Insurance_Name;
        }

        public void setLiability_Insurance_Name(String Liability_Insurance_Name) {
            this.Liability_Insurance_Name = Liability_Insurance_Name;
        }

        public String getLiability_Insurance_Office_Name() {
            return Liability_Insurance_Office_Name;
        }

        public void setLiability_Insurance_Office_Name(String Liability_Insurance_Office_Name) {
            this.Liability_Insurance_Office_Name = Liability_Insurance_Office_Name;
        }

        public String getLiability_Physician_Code() {
            return Liability_Physician_Code;
        }

        public void setLiability_Physician_Code(String Liability_Physician_Code) {
            this.Liability_Physician_Code = Liability_Physician_Code;
        }

        public String getLiability_Physician_Code_Name() {
            return Liability_Physician_Code_Name;
        }

        public void setLiability_Physician_Code_Name(String Liability_Physician_Code_Name) {
            this.Liability_Physician_Code_Name = Liability_Physician_Code_Name;
        }

        public String getLiability_Class() {
            return Liability_Class;
        }

        public void setLiability_Class(String Liability_Class) {
            this.Liability_Class = Liability_Class;
        }

        public String getLiability_Class_Name() {
            return Liability_Class_Name;
        }

        public void setLiability_Class_Name(String Liability_Class_Name) {
            this.Liability_Class_Name = Liability_Class_Name;
        }

        public String getPersonalHealthRecord_Number() {
            return PersonalHealthRecord_Number;
        }

        public void setPersonalHealthRecord_Number(String PersonalHealthRecord_Number) {
            this.PersonalHealthRecord_Number = PersonalHealthRecord_Number;
        }

        public Damage_Class getDamage_Class() {
            return Damage_Class;
        }

        public void setDamage_Class(Damage_Class Damage_Class) {
            this.Damage_Class = Damage_Class;
        }

        public String getThird_Party_Supply() {
            return Third_Party_Supply;
        }

        public void setThird_Party_Supply(String Third_Party_Supply) {
            this.Third_Party_Supply = Third_Party_Supply;
        }

        public String getThird_Party_Supply_Name() {
            return Third_Party_Supply_Name;
        }

        public void setThird_Party_Supply_Name(String Third_Party_Supply_Name) {
            this.Third_Party_Supply_Name = Third_Party_Supply_Name;
        }

        public String getThird_Party_Report() {
            return Third_Party_Report;
        }

        public void setThird_Party_Report(String Third_Party_Report) {
            this.Third_Party_Report = Third_Party_Report;
        }

        public String getThird_Party_Report_Name() {
            return Third_Party_Report_Name;
        }

        public void setThird_Party_Report_Name(String Third_Party_Report_Name) {
            this.Third_Party_Report_Name = Third_Party_Report_Name;
        }

    }

    public static class Liability_Office_Information {

        /**
         * 事業所名称
         */
        private String L_WholeName;

        /**
         * 所在地都道府県
         */
        private Prefecture_Information Prefecture_Information;

        /**
         * 所在地郡市
         */
        private City_Information City_Information;

        public String getL_WholeName() {
            return L_WholeName;
        }

        public void setL_WholeName(String L_WholeName) {
            this.L_WholeName = L_WholeName;
        }

        public Prefecture_Information getPrefecture_Information() {
            return Prefecture_Information;
        }

        public void setPrefecture_Information(Prefecture_Information Prefecture_Information) {
            this.Prefecture_Information = Prefecture_Information;
        }

        public City_Information getCity_Information() {
            return City_Information;
        }

        public void setCity_Information(City_Information City_Information) {
            this.City_Information = City_Information;
        }

    }

    public static class Damage_Class {

        /**
         * 損傷区分
         */
        private String D_Code;

        private String D_WholeName;

        public String getD_Code() {
            return D_Code;
        }

        public void setD_Code(String D_Code) {
            this.D_Code = D_Code;
        }

        public String getD_WholeName() {
            return D_WholeName;
        }

        public void setD_WholeName(String D_WholeName) {
            this.D_WholeName = D_WholeName;
        }

    }

    public static class Prefecture_Information {

        private String P_WholeName;

        private String P_Class;

        private String P_Class_Name;

        public String getP_WholeName() {
            return P_WholeName;
        }

        public void setP_WholeName(String P_WholeName) {
            this.P_WholeName = P_WholeName;
        }

        public String getP_Class() {
            return P_Class;
        }

        public void setP_Class(String P_Class) {
            this.P_Class = P_Class;
        }

        public String getP_Class_Name() {
            return P_Class_Name;
        }

        public void setP_Class_Name(String P_Class_Name) {
            this.P_Class_Name = P_Class_Name;
        }

    }

    public static class City_Information {

        private String C_WholeName;

        private String C_Class;

        private String C_Class_Name;

        public String getC_WholeName() {
            return C_WholeName;
        }

        public void setC_WholeName(String C_WholeName) {
            this.C_WholeName = C_WholeName;
        }

        public String getC_Class() {
            return C_Class;
        }

        public void setC_Class(String C_Class) {
            this.C_Class = C_Class;
        }

        public String getC_Class_Name() {
            return C_Class_Name;
        }

        public void setC_Class_Name(String C_Class_Name) {
            this.C_Class_Name = C_Class_Name;
        }

    }

    public static class HealthInsurance_Combination_Info {

        private String Insurance_Combination_Mode;

        private String Insurance_Combination_Number;

        private String Insurance_Combination_Rate_Admission;

        private String Insurance_Combination_Rate_Outpatient;

        private String Insurance_Combination_StartDate;

        private String Insurance_Combination_ExpiredDate;

        /**
         * 保険組合せ保険公費情報
         */
        private String InsuranceProvider_Id;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private PublicInsurance_Info[] PublicInsurance_Info;

        public String getInsurance_Combination_Mode() {
            return Insurance_Combination_Mode;
        }

        public void setInsurance_Combination_Mode(String Insurance_Combination_Mode) {
            this.Insurance_Combination_Mode = Insurance_Combination_Mode;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_Rate_Admission() {
            return Insurance_Combination_Rate_Admission;
        }

        public void setInsurance_Combination_Rate_Admission(String Insurance_Combination_Rate_Admission) {
            this.Insurance_Combination_Rate_Admission = Insurance_Combination_Rate_Admission;
        }

        public String getInsurance_Combination_Rate_Outpatient() {
            return Insurance_Combination_Rate_Outpatient;
        }

        public void setInsurance_Combination_Rate_Outpatient(String Insurance_Combination_Rate_Outpatient) {
            this.Insurance_Combination_Rate_Outpatient = Insurance_Combination_Rate_Outpatient;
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

        public String getInsuranceProvider_Id() {
            return InsuranceProvider_Id;
        }

        public void setInsuranceProvider_Id(String InsuranceProvider_Id) {
            this.InsuranceProvider_Id = InsuranceProvider_Id;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public PublicInsurance_Info[] getPublicInsurance_Info() {
            return PublicInsurance_Info;
        }

        public void setPublicInsurance_Info(PublicInsurance_Info[] PublicInsurance_Info) {
            this.PublicInsurance_Info = PublicInsurance_Info;
        }

    }

    public static class PublicInsurance_Info {

        private String PublicInsurance_Id;

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Rate_Admission;

        private String Money_Admission;

        private String Rate_Outpatient;

        private String Money_Outpatient;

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

        public String getRate_Admission() {
            return Rate_Admission;
        }

        public void setRate_Admission(String Rate_Admission) {
            this.Rate_Admission = Rate_Admission;
        }

        public String getMoney_Admission() {
            return Money_Admission;
        }

        public void setMoney_Admission(String Money_Admission) {
            this.Money_Admission = Money_Admission;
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

    public static class Patient_Warning_Info {

        private String Patient_Warning;

        private String Patient_Warning_Message;

        public String getPatient_Warning() {
            return Patient_Warning;
        }

        public void setPatient_Warning(String Patient_Warning) {
            this.Patient_Warning = Patient_Warning;
        }

        public String getPatient_Warning_Message() {
            return Patient_Warning_Message;
        }

        public void setPatient_Warning_Message(String Patient_Warning_Message) {
            this.Patient_Warning_Message = Patient_Warning_Message;
        }

    }

}
