package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req3 {

    private Patientmodv3req3 patientmodv3req3;

    public Patientmodv3req3 getPatientmodv3req3() {
        return patientmodv3req3;
    }

    public void setPatientmodv3req3(Patientmodv3req3 patientmodv3req3) {
        this.patientmodv3req3 = patientmodv3req3;
    }

    public static class Patientmodv3req3 {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Base_Date;

        private String Select_Answer;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 労災情報
         */
        private Accident_Insurance_Information Accident_Insurance_Information;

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

        public Accident_Insurance_Information getAccident_Insurance_Information() {
            return Accident_Insurance_Information;
        }

        public void setAccident_Insurance_Information(Accident_Insurance_Information Accident_Insurance_Information) {
            this.Accident_Insurance_Information = Accident_Insurance_Information;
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

    public static class Accident_Insurance_Information {

        private Accident_Insurance_Info[] Accident_Insurance_Info;

        public Accident_Insurance_Info[] getAccident_Insurance_Info() {
            return Accident_Insurance_Info;
        }

        public void setAccident_Insurance_Info(Accident_Insurance_Info[] Accident_Insurance_Info) {
            this.Accident_Insurance_Info = Accident_Insurance_Info;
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

        private String InsuranceProvider_WholeName;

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
         * 災害区分
         */
        private String Accident_Class;

        /**
         * 労働基準監督署コード
         */
        private String Labor_Station_Code;

        /**
         * 新規継続区分
         */
        private String Accident_Continuous;

        /**
         * 転帰事由
         */
        private String Outcome_Reason;

        /**
         * 四肢特例区分
         */
        private String Limbs_Exception;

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

        /**
         * 自賠責保険会社名
         */
        private String Liability_Insurance_Office_Name;

        /**
         * 自賠責担当医
         */
        private String Liability_Physician_Code;

        /**
         * 自賠責点数算定区分
         */
        private String Liability_Class;

        /**
         * アフターケア 健康管理手帳番号
         */
        private String PersonalHealthRecord_Number;

        private Damage_Class Damage_Class;

        /**
         * 第三者行為 現物支給区分
         */
        private String Third_Party_Supply;

        /**
         * 第三者行為 特記事項区分
         */
        private String Third_Party_Report;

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

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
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

        public String getLabor_Station_Code() {
            return Labor_Station_Code;
        }

        public void setLabor_Station_Code(String Labor_Station_Code) {
            this.Labor_Station_Code = Labor_Station_Code;
        }

        public String getAccident_Continuous() {
            return Accident_Continuous;
        }

        public void setAccident_Continuous(String Accident_Continuous) {
            this.Accident_Continuous = Accident_Continuous;
        }

        public String getOutcome_Reason() {
            return Outcome_Reason;
        }

        public void setOutcome_Reason(String Outcome_Reason) {
            this.Outcome_Reason = Outcome_Reason;
        }

        public String getLimbs_Exception() {
            return Limbs_Exception;
        }

        public void setLimbs_Exception(String Limbs_Exception) {
            this.Limbs_Exception = Limbs_Exception;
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

        public String getLiability_Class() {
            return Liability_Class;
        }

        public void setLiability_Class(String Liability_Class) {
            this.Liability_Class = Liability_Class;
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

        public String getThird_Party_Report() {
            return Third_Party_Report;
        }

        public void setThird_Party_Report(String Third_Party_Report) {
            this.Third_Party_Report = Third_Party_Report;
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

        public String getD_Code() {
            return D_Code;
        }

        public void setD_Code(String D_Code) {
            this.D_Code = D_Code;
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
