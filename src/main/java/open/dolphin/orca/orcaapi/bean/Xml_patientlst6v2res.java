package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst6v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientlst6v2res {

    private Patientlst2res patientlst2res;

    public Patientlst2res getPatientlst2res() {
        return patientlst2res;
    }

    public void setPatientlst2res(Patientlst2res patientlst2res) {
        this.patientlst2res = patientlst2res;
    }

    public static class Patientlst2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Patient_Information Patient_Information;

        private HealthInsurance_Information[] HealthInsurance_Information;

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

        public HealthInsurance_Information[] getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information[] HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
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

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        /**
         * 保険組合せ負担割合
         */
        private String InsuranceCombination_Rate_Admission;

        private String InsuranceCombination_Rate_Outpatient;

        private String InsuranceCombination_StartDate;

        private String InsuranceCombination_ExpiredDate;

        /**
         * 保険組合せ非表示区分
         */
        private String Insurance_Nondisplay;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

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

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private String Certificate_GetDate;

        /**
         * 最終確認日
         */
        private String Insurance_CheckDate;

        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 労災情報
         */
        private Accident_Insurance_Information Accident_Insurance_Information;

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

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsuranceCombination_Rate_Admission() {
            return InsuranceCombination_Rate_Admission;
        }

        public void setInsuranceCombination_Rate_Admission(String InsuranceCombination_Rate_Admission) {
            this.InsuranceCombination_Rate_Admission = InsuranceCombination_Rate_Admission;
        }

        public String getInsuranceCombination_Rate_Outpatient() {
            return InsuranceCombination_Rate_Outpatient;
        }

        public void setInsuranceCombination_Rate_Outpatient(String InsuranceCombination_Rate_Outpatient) {
            this.InsuranceCombination_Rate_Outpatient = InsuranceCombination_Rate_Outpatient;
        }

        public String getInsuranceCombination_StartDate() {
            return InsuranceCombination_StartDate;
        }

        public void setInsuranceCombination_StartDate(String InsuranceCombination_StartDate) {
            this.InsuranceCombination_StartDate = InsuranceCombination_StartDate;
        }

        public String getInsuranceCombination_ExpiredDate() {
            return InsuranceCombination_ExpiredDate;
        }

        public void setInsuranceCombination_ExpiredDate(String InsuranceCombination_ExpiredDate) {
            this.InsuranceCombination_ExpiredDate = InsuranceCombination_ExpiredDate;
        }

        public String getInsurance_Nondisplay() {
            return Insurance_Nondisplay;
        }

        public void setInsurance_Nondisplay(String Insurance_Nondisplay) {
            this.Insurance_Nondisplay = Insurance_Nondisplay;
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

        public String getHealthInsuredPerson_WholeName() {
            return HealthInsuredPerson_WholeName;
        }

        public void setHealthInsuredPerson_WholeName(String HealthInsuredPerson_WholeName) {
            this.HealthInsuredPerson_WholeName = HealthInsuredPerson_WholeName;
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

        public String getCertificate_GetDate() {
            return Certificate_GetDate;
        }

        public void setCertificate_GetDate(String Certificate_GetDate) {
            this.Certificate_GetDate = Certificate_GetDate;
        }

        public String getInsurance_CheckDate() {
            return Insurance_CheckDate;
        }

        public void setInsurance_CheckDate(String Insurance_CheckDate) {
            this.Insurance_CheckDate = Insurance_CheckDate;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public Accident_Insurance_Information getAccident_Insurance_Information() {
            return Accident_Insurance_Information;
        }

        public void setAccident_Insurance_Information(Accident_Insurance_Information Accident_Insurance_Information) {
            this.Accident_Insurance_Information = Accident_Insurance_Information;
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

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Rate_Admission;

        private String Money_Admission;

        private String Rate_Outpatient;

        private String Money_Outpatient;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

        /**
         * 最終確認日
         */
        private String Certificate_CheckDate;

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

        public String getCertificate_CheckDate() {
            return Certificate_CheckDate;
        }

        public void setCertificate_CheckDate(String Certificate_CheckDate) {
            this.Certificate_CheckDate = Certificate_CheckDate;
        }

    }

    public static class Accident_Insurance_Information {

        private String Accident_Insurance_WholeName;

        private String Disease_Location;

        private String Disease_Date;

        /**
         * 労働保険番号
         */
        private String Accident_Insurance_Number;

        /**
         * 年金証書番号
         */
        private String PensionCertificate_Number;

        /**
         * 災害区分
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
         * アフターケア 健康管理手帳番号
         */
        private String PersonalHealthRecord_Number;

        private Damage_Class Damage_Class;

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

}
