package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_system01_dailyv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_system01_dailyv2res {

    private System01_dailyres system01_dailyres;

    public System01_dailyres getSystem01_dailyres() {
        return system01_dailyres;
    }

    public void setSystem01_dailyres(System01_dailyres system01_dailyres) {
        this.system01_dailyres = system01_dailyres;
    }

    public static class System01_dailyres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * 基準日
         */
        private String Base_Date;

        /**
         * 患者登録関係
         */
        private Patient_Information Patient_Information;

        /**
         * 診療行為登録関係
         */
        private Medical_Information Medical_Information;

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

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

    }

    public static class Patient_Information {

        /**
         * 二重登録疑いチェック区分
         */
        private String Duplication_Class;

        private String Duplication_Class_Name;

        /**
         * 郵便番号自動記載区分
         */
        private String ZipCode_Auto_Class;

        private String ZipCode_Auto_Class_Name;

        /**
         * 都道府県名記載区分
         */
        private String P_WholeName_Auto_Class;

        private String P_WholeName_Auto_Class_Name;

        public String getDuplication_Class() {
            return Duplication_Class;
        }

        public void setDuplication_Class(String Duplication_Class) {
            this.Duplication_Class = Duplication_Class;
        }

        public String getDuplication_Class_Name() {
            return Duplication_Class_Name;
        }

        public void setDuplication_Class_Name(String Duplication_Class_Name) {
            this.Duplication_Class_Name = Duplication_Class_Name;
        }

        public String getZipCode_Auto_Class() {
            return ZipCode_Auto_Class;
        }

        public void setZipCode_Auto_Class(String ZipCode_Auto_Class) {
            this.ZipCode_Auto_Class = ZipCode_Auto_Class;
        }

        public String getZipCode_Auto_Class_Name() {
            return ZipCode_Auto_Class_Name;
        }

        public void setZipCode_Auto_Class_Name(String ZipCode_Auto_Class_Name) {
            this.ZipCode_Auto_Class_Name = ZipCode_Auto_Class_Name;
        }

        public String getP_WholeName_Auto_Class() {
            return P_WholeName_Auto_Class;
        }

        public void setP_WholeName_Auto_Class(String P_WholeName_Auto_Class) {
            this.P_WholeName_Auto_Class = P_WholeName_Auto_Class;
        }

        public String getP_WholeName_Auto_Class_Name() {
            return P_WholeName_Auto_Class_Name;
        }

        public void setP_WholeName_Auto_Class_Name(String P_WholeName_Auto_Class_Name) {
            this.P_WholeName_Auto_Class_Name = P_WholeName_Auto_Class_Name;
        }

    }

    public static class Medical_Information {

        private Medical_Set01_Information Medical_Set01_Information;

        private Medical_Set02_Information Medical_Set02_Information;

        private Medical_Set03_Information Medical_Set03_Information;

        private Medical_Set04_Information Medical_Set04_Information;

        public Medical_Set01_Information getMedical_Set01_Information() {
            return Medical_Set01_Information;
        }

        public void setMedical_Set01_Information(Medical_Set01_Information Medical_Set01_Information) {
            this.Medical_Set01_Information = Medical_Set01_Information;
        }

        public Medical_Set02_Information getMedical_Set02_Information() {
            return Medical_Set02_Information;
        }

        public void setMedical_Set02_Information(Medical_Set02_Information Medical_Set02_Information) {
            this.Medical_Set02_Information = Medical_Set02_Information;
        }

        public Medical_Set03_Information getMedical_Set03_Information() {
            return Medical_Set03_Information;
        }

        public void setMedical_Set03_Information(Medical_Set03_Information Medical_Set03_Information) {
            this.Medical_Set03_Information = Medical_Set03_Information;
        }

        public Medical_Set04_Information getMedical_Set04_Information() {
            return Medical_Set04_Information;
        }

        public void setMedical_Set04_Information(Medical_Set04_Information Medical_Set04_Information) {
            this.Medical_Set04_Information = Medical_Set04_Information;
        }

    }

    public static class Medical_Set01_Information {

        /**
         * 処方区分
         */
        private String Outside_Class;

        private String Outside_Class_Name;

        /**
         * 消費税端数設定区分
         */
        private String Tax_Rounding_Class;

        private String Tax_Rounding_Class_Name;

        /**
         * 自費コード端数設定区分
         */
        private String Oe_Rounding_Class;

        private String Oe_Rounding_Class_Name;

        /**
         * 皮下筋肉注射料変換選択
         */
        private String Medical_Change_Class;

        private String Medical_Change_Class_Name;

        /**
         * 投薬診療区分変換選択
         */
        private String Class_Change_Class;

        private String Class_Change_Class_Name;

        /**
         * セット展開区分
         */
        private String Set_Mode_Class;

        private String Set_Mode_Class_Name;

        public String getOutside_Class() {
            return Outside_Class;
        }

        public void setOutside_Class(String Outside_Class) {
            this.Outside_Class = Outside_Class;
        }

        public String getOutside_Class_Name() {
            return Outside_Class_Name;
        }

        public void setOutside_Class_Name(String Outside_Class_Name) {
            this.Outside_Class_Name = Outside_Class_Name;
        }

        public String getTax_Rounding_Class() {
            return Tax_Rounding_Class;
        }

        public void setTax_Rounding_Class(String Tax_Rounding_Class) {
            this.Tax_Rounding_Class = Tax_Rounding_Class;
        }

        public String getTax_Rounding_Class_Name() {
            return Tax_Rounding_Class_Name;
        }

        public void setTax_Rounding_Class_Name(String Tax_Rounding_Class_Name) {
            this.Tax_Rounding_Class_Name = Tax_Rounding_Class_Name;
        }

        public String getOe_Rounding_Class() {
            return Oe_Rounding_Class;
        }

        public void setOe_Rounding_Class(String Oe_Rounding_Class) {
            this.Oe_Rounding_Class = Oe_Rounding_Class;
        }

        public String getOe_Rounding_Class_Name() {
            return Oe_Rounding_Class_Name;
        }

        public void setOe_Rounding_Class_Name(String Oe_Rounding_Class_Name) {
            this.Oe_Rounding_Class_Name = Oe_Rounding_Class_Name;
        }

        public String getMedical_Change_Class() {
            return Medical_Change_Class;
        }

        public void setMedical_Change_Class(String Medical_Change_Class) {
            this.Medical_Change_Class = Medical_Change_Class;
        }

        public String getMedical_Change_Class_Name() {
            return Medical_Change_Class_Name;
        }

        public void setMedical_Change_Class_Name(String Medical_Change_Class_Name) {
            this.Medical_Change_Class_Name = Medical_Change_Class_Name;
        }

        public String getClass_Change_Class() {
            return Class_Change_Class;
        }

        public void setClass_Change_Class(String Class_Change_Class) {
            this.Class_Change_Class = Class_Change_Class;
        }

        public String getClass_Change_Class_Name() {
            return Class_Change_Class_Name;
        }

        public void setClass_Change_Class_Name(String Class_Change_Class_Name) {
            this.Class_Change_Class_Name = Class_Change_Class_Name;
        }

        public String getSet_Mode_Class() {
            return Set_Mode_Class;
        }

        public void setSet_Mode_Class(String Set_Mode_Class) {
            this.Set_Mode_Class = Set_Mode_Class;
        }

        public String getSet_Mode_Class_Name() {
            return Set_Mode_Class_Name;
        }

        public void setSet_Mode_Class_Name(String Set_Mode_Class_Name) {
            this.Set_Mode_Class_Name = Set_Mode_Class_Name;
        }

    }

    public static class Medical_Set02_Information {

        /**
         * 診察料自動発生
         */
        private String Medical_Auto_Class;

        private String Medical_Auto_Class_Name;

        /**
         * 育児栄養指導料自動算定
         */
        private String Child_Med_Auto_Class;

        private String Child_Med_Auto_Class_Name;

        /**
         * 育児栄養指導料自動算定科
         */
        private String Child_Med_Department_Code;

        private String Child_Med_Department_Code_Name;

        /**
         * 病名疾患区分からの自動発生
         */
        private String Disease_Med_Auto_Class;

        private String Disease_Med_Auto_Class_Name;

        /**
         * 療養担当手当（北海道）
         */
        private String MeTeratment_Auto_Class;

        private String MeTeratment_Auto_Class_Name;

        /**
         * 外来管理加算チェック
         */
        private String Outpatient_Med_Chk_Class;

        private String Outpatient_Med_Chk_Class_Name;

        /**
         * 時間外加算（小児科特例）
         */
        private String Child_Time_Class;

        private String Child_Time_Class_Name;

        /**
         * 最終来院日からの期間
         */
        private String LastVisit_Term;

        /**
         * 前回保険組合せ相違チェック
         */
        private String Combination_Number_Chk_Class;

        private String Combination_Number_Chk_Class_Name;

        public String getMedical_Auto_Class() {
            return Medical_Auto_Class;
        }

        public void setMedical_Auto_Class(String Medical_Auto_Class) {
            this.Medical_Auto_Class = Medical_Auto_Class;
        }

        public String getMedical_Auto_Class_Name() {
            return Medical_Auto_Class_Name;
        }

        public void setMedical_Auto_Class_Name(String Medical_Auto_Class_Name) {
            this.Medical_Auto_Class_Name = Medical_Auto_Class_Name;
        }

        public String getChild_Med_Auto_Class() {
            return Child_Med_Auto_Class;
        }

        public void setChild_Med_Auto_Class(String Child_Med_Auto_Class) {
            this.Child_Med_Auto_Class = Child_Med_Auto_Class;
        }

        public String getChild_Med_Auto_Class_Name() {
            return Child_Med_Auto_Class_Name;
        }

        public void setChild_Med_Auto_Class_Name(String Child_Med_Auto_Class_Name) {
            this.Child_Med_Auto_Class_Name = Child_Med_Auto_Class_Name;
        }

        public String getChild_Med_Department_Code() {
            return Child_Med_Department_Code;
        }

        public void setChild_Med_Department_Code(String Child_Med_Department_Code) {
            this.Child_Med_Department_Code = Child_Med_Department_Code;
        }

        public String getChild_Med_Department_Code_Name() {
            return Child_Med_Department_Code_Name;
        }

        public void setChild_Med_Department_Code_Name(String Child_Med_Department_Code_Name) {
            this.Child_Med_Department_Code_Name = Child_Med_Department_Code_Name;
        }

        public String getDisease_Med_Auto_Class() {
            return Disease_Med_Auto_Class;
        }

        public void setDisease_Med_Auto_Class(String Disease_Med_Auto_Class) {
            this.Disease_Med_Auto_Class = Disease_Med_Auto_Class;
        }

        public String getDisease_Med_Auto_Class_Name() {
            return Disease_Med_Auto_Class_Name;
        }

        public void setDisease_Med_Auto_Class_Name(String Disease_Med_Auto_Class_Name) {
            this.Disease_Med_Auto_Class_Name = Disease_Med_Auto_Class_Name;
        }

        public String getMeTeratment_Auto_Class() {
            return MeTeratment_Auto_Class;
        }

        public void setMeTeratment_Auto_Class(String MeTeratment_Auto_Class) {
            this.MeTeratment_Auto_Class = MeTeratment_Auto_Class;
        }

        public String getMeTeratment_Auto_Class_Name() {
            return MeTeratment_Auto_Class_Name;
        }

        public void setMeTeratment_Auto_Class_Name(String MeTeratment_Auto_Class_Name) {
            this.MeTeratment_Auto_Class_Name = MeTeratment_Auto_Class_Name;
        }

        public String getOutpatient_Med_Chk_Class() {
            return Outpatient_Med_Chk_Class;
        }

        public void setOutpatient_Med_Chk_Class(String Outpatient_Med_Chk_Class) {
            this.Outpatient_Med_Chk_Class = Outpatient_Med_Chk_Class;
        }

        public String getOutpatient_Med_Chk_Class_Name() {
            return Outpatient_Med_Chk_Class_Name;
        }

        public void setOutpatient_Med_Chk_Class_Name(String Outpatient_Med_Chk_Class_Name) {
            this.Outpatient_Med_Chk_Class_Name = Outpatient_Med_Chk_Class_Name;
        }

        public String getChild_Time_Class() {
            return Child_Time_Class;
        }

        public void setChild_Time_Class(String Child_Time_Class) {
            this.Child_Time_Class = Child_Time_Class;
        }

        public String getChild_Time_Class_Name() {
            return Child_Time_Class_Name;
        }

        public void setChild_Time_Class_Name(String Child_Time_Class_Name) {
            this.Child_Time_Class_Name = Child_Time_Class_Name;
        }

        public String getLastVisit_Term() {
            return LastVisit_Term;
        }

        public void setLastVisit_Term(String LastVisit_Term) {
            this.LastVisit_Term = LastVisit_Term;
        }

        public String getCombination_Number_Chk_Class() {
            return Combination_Number_Chk_Class;
        }

        public void setCombination_Number_Chk_Class(String Combination_Number_Chk_Class) {
            this.Combination_Number_Chk_Class = Combination_Number_Chk_Class;
        }

        public String getCombination_Number_Chk_Class_Name() {
            return Combination_Number_Chk_Class_Name;
        }

        public void setCombination_Number_Chk_Class_Name(String Combination_Number_Chk_Class_Name) {
            this.Combination_Number_Chk_Class_Name = Combination_Number_Chk_Class_Name;
        }

    }

    public static class Medical_Set03_Information {

        /**
         * 薬剤投与量チェック
         */
        private String Dosage_Chk_Class;

        private String Dosage_Chk_Class_Name;

        /**
         * 投薬３０日超チェック
         */
        private String Dosage_30Over_Chk_Class;

        private String Dosage_30Over_Chk_Class_Name;

        /**
         * 薬剤情報提供料チェック
         */
        private String DrugInf_Chk_Class;

        private String DrugInf_Chk_Class_Name;

        /**
         * 手帳加算確認チェック
         */
        private String Medication_Notebook_Chk_Class;

        private String Medication_Notebook_Chk_Class_Name;

        /**
         * 時間外緊急院内チェック
         */
        private String Time_Chk_Class;

        private String Time_Chk_Class_Name;

        /**
         * 1038 精神療法２０未満加算区分
         */
        private String Psy20_Addition_Auto_Class;

        private String Psy20_Addition_Auto_Class_Name;

        /**
         * 心身療法２０未満加算区分
         */
        private String Mind20_Addition_Auto_Class;

        private String Mind20_Addition_Auto_Class_Name;

        /**
         * 残量廃棄区分
         */
        private String Rem_Addition_Auto_Class;

        private String Rem_Addition_Auto_Class_Name;

        /**
         * 1007 調剤技術基本料区分
         */
        private String Dispensing_Auto_Class;

        private String Dispensing_Auto_Class_Name;

        /**
         * 薬剤情報提供料（一般）
         */
        private String DrugInf_Auto_Class;

        private String DrugInf_Auto_Class_Name;

        /**
         * 薬剤情報提供料（老人）
         */
        private String Om_DrugInf_Auto_Class;

        private String Om_DrugInf_Auto_Class_Name;

        /**
         * 特定薬剤治療管理料有無
         */
        private String Specific_Drug_Auto_Class;

        private String Specific_Drug_Auto_Class_Name;

        /**
         * 訂正時の自動発生（外来）
         */
        private String Outpatient_Modify_Auto_Class;

        private String Outpatient_Modify_Auto_Class_Name;

        /**
         * 訂正時の自動発生（特定疾患処方管理）
         */
        private String Modify_Disease_Med_Auto_Class;

        private String Modify_Disease_Med_Auto_Class_Name;

        /**
         * 検体検査加算自動発生
         */
        private String Laboratory_text_Med_Auto_Class;

        private String Laboratory_text_Med_Auto_Class_Name;

        /**
         * 画像診断管理加算１（写真診断）自動発生
         */
        private String Image_Addition_Auto_Class;

        private String Image_Addition_Auto_Class_Name;

        public String getDosage_Chk_Class() {
            return Dosage_Chk_Class;
        }

        public void setDosage_Chk_Class(String Dosage_Chk_Class) {
            this.Dosage_Chk_Class = Dosage_Chk_Class;
        }

        public String getDosage_Chk_Class_Name() {
            return Dosage_Chk_Class_Name;
        }

        public void setDosage_Chk_Class_Name(String Dosage_Chk_Class_Name) {
            this.Dosage_Chk_Class_Name = Dosage_Chk_Class_Name;
        }

        public String getDosage_30Over_Chk_Class() {
            return Dosage_30Over_Chk_Class;
        }

        public void setDosage_30Over_Chk_Class(String Dosage_30Over_Chk_Class) {
            this.Dosage_30Over_Chk_Class = Dosage_30Over_Chk_Class;
        }

        public String getDosage_30Over_Chk_Class_Name() {
            return Dosage_30Over_Chk_Class_Name;
        }

        public void setDosage_30Over_Chk_Class_Name(String Dosage_30Over_Chk_Class_Name) {
            this.Dosage_30Over_Chk_Class_Name = Dosage_30Over_Chk_Class_Name;
        }

        public String getDrugInf_Chk_Class() {
            return DrugInf_Chk_Class;
        }

        public void setDrugInf_Chk_Class(String DrugInf_Chk_Class) {
            this.DrugInf_Chk_Class = DrugInf_Chk_Class;
        }

        public String getDrugInf_Chk_Class_Name() {
            return DrugInf_Chk_Class_Name;
        }

        public void setDrugInf_Chk_Class_Name(String DrugInf_Chk_Class_Name) {
            this.DrugInf_Chk_Class_Name = DrugInf_Chk_Class_Name;
        }

        public String getMedication_Notebook_Chk_Class() {
            return Medication_Notebook_Chk_Class;
        }

        public void setMedication_Notebook_Chk_Class(String Medication_Notebook_Chk_Class) {
            this.Medication_Notebook_Chk_Class = Medication_Notebook_Chk_Class;
        }

        public String getMedication_Notebook_Chk_Class_Name() {
            return Medication_Notebook_Chk_Class_Name;
        }

        public void setMedication_Notebook_Chk_Class_Name(String Medication_Notebook_Chk_Class_Name) {
            this.Medication_Notebook_Chk_Class_Name = Medication_Notebook_Chk_Class_Name;
        }

        public String getTime_Chk_Class() {
            return Time_Chk_Class;
        }

        public void setTime_Chk_Class(String Time_Chk_Class) {
            this.Time_Chk_Class = Time_Chk_Class;
        }

        public String getTime_Chk_Class_Name() {
            return Time_Chk_Class_Name;
        }

        public void setTime_Chk_Class_Name(String Time_Chk_Class_Name) {
            this.Time_Chk_Class_Name = Time_Chk_Class_Name;
        }

        public String getPsy20_Addition_Auto_Class() {
            return Psy20_Addition_Auto_Class;
        }

        public void setPsy20_Addition_Auto_Class(String Psy20_Addition_Auto_Class) {
            this.Psy20_Addition_Auto_Class = Psy20_Addition_Auto_Class;
        }

        public String getPsy20_Addition_Auto_Class_Name() {
            return Psy20_Addition_Auto_Class_Name;
        }

        public void setPsy20_Addition_Auto_Class_Name(String Psy20_Addition_Auto_Class_Name) {
            this.Psy20_Addition_Auto_Class_Name = Psy20_Addition_Auto_Class_Name;
        }

        public String getMind20_Addition_Auto_Class() {
            return Mind20_Addition_Auto_Class;
        }

        public void setMind20_Addition_Auto_Class(String Mind20_Addition_Auto_Class) {
            this.Mind20_Addition_Auto_Class = Mind20_Addition_Auto_Class;
        }

        public String getMind20_Addition_Auto_Class_Name() {
            return Mind20_Addition_Auto_Class_Name;
        }

        public void setMind20_Addition_Auto_Class_Name(String Mind20_Addition_Auto_Class_Name) {
            this.Mind20_Addition_Auto_Class_Name = Mind20_Addition_Auto_Class_Name;
        }

        public String getRem_Addition_Auto_Class() {
            return Rem_Addition_Auto_Class;
        }

        public void setRem_Addition_Auto_Class(String Rem_Addition_Auto_Class) {
            this.Rem_Addition_Auto_Class = Rem_Addition_Auto_Class;
        }

        public String getRem_Addition_Auto_Class_Name() {
            return Rem_Addition_Auto_Class_Name;
        }

        public void setRem_Addition_Auto_Class_Name(String Rem_Addition_Auto_Class_Name) {
            this.Rem_Addition_Auto_Class_Name = Rem_Addition_Auto_Class_Name;
        }

        public String getDispensing_Auto_Class() {
            return Dispensing_Auto_Class;
        }

        public void setDispensing_Auto_Class(String Dispensing_Auto_Class) {
            this.Dispensing_Auto_Class = Dispensing_Auto_Class;
        }

        public String getDispensing_Auto_Class_Name() {
            return Dispensing_Auto_Class_Name;
        }

        public void setDispensing_Auto_Class_Name(String Dispensing_Auto_Class_Name) {
            this.Dispensing_Auto_Class_Name = Dispensing_Auto_Class_Name;
        }

        public String getDrugInf_Auto_Class() {
            return DrugInf_Auto_Class;
        }

        public void setDrugInf_Auto_Class(String DrugInf_Auto_Class) {
            this.DrugInf_Auto_Class = DrugInf_Auto_Class;
        }

        public String getDrugInf_Auto_Class_Name() {
            return DrugInf_Auto_Class_Name;
        }

        public void setDrugInf_Auto_Class_Name(String DrugInf_Auto_Class_Name) {
            this.DrugInf_Auto_Class_Name = DrugInf_Auto_Class_Name;
        }

        public String getOm_DrugInf_Auto_Class() {
            return Om_DrugInf_Auto_Class;
        }

        public void setOm_DrugInf_Auto_Class(String Om_DrugInf_Auto_Class) {
            this.Om_DrugInf_Auto_Class = Om_DrugInf_Auto_Class;
        }

        public String getOm_DrugInf_Auto_Class_Name() {
            return Om_DrugInf_Auto_Class_Name;
        }

        public void setOm_DrugInf_Auto_Class_Name(String Om_DrugInf_Auto_Class_Name) {
            this.Om_DrugInf_Auto_Class_Name = Om_DrugInf_Auto_Class_Name;
        }

        public String getSpecific_Drug_Auto_Class() {
            return Specific_Drug_Auto_Class;
        }

        public void setSpecific_Drug_Auto_Class(String Specific_Drug_Auto_Class) {
            this.Specific_Drug_Auto_Class = Specific_Drug_Auto_Class;
        }

        public String getSpecific_Drug_Auto_Class_Name() {
            return Specific_Drug_Auto_Class_Name;
        }

        public void setSpecific_Drug_Auto_Class_Name(String Specific_Drug_Auto_Class_Name) {
            this.Specific_Drug_Auto_Class_Name = Specific_Drug_Auto_Class_Name;
        }

        public String getOutpatient_Modify_Auto_Class() {
            return Outpatient_Modify_Auto_Class;
        }

        public void setOutpatient_Modify_Auto_Class(String Outpatient_Modify_Auto_Class) {
            this.Outpatient_Modify_Auto_Class = Outpatient_Modify_Auto_Class;
        }

        public String getOutpatient_Modify_Auto_Class_Name() {
            return Outpatient_Modify_Auto_Class_Name;
        }

        public void setOutpatient_Modify_Auto_Class_Name(String Outpatient_Modify_Auto_Class_Name) {
            this.Outpatient_Modify_Auto_Class_Name = Outpatient_Modify_Auto_Class_Name;
        }

        public String getModify_Disease_Med_Auto_Class() {
            return Modify_Disease_Med_Auto_Class;
        }

        public void setModify_Disease_Med_Auto_Class(String Modify_Disease_Med_Auto_Class) {
            this.Modify_Disease_Med_Auto_Class = Modify_Disease_Med_Auto_Class;
        }

        public String getModify_Disease_Med_Auto_Class_Name() {
            return Modify_Disease_Med_Auto_Class_Name;
        }

        public void setModify_Disease_Med_Auto_Class_Name(String Modify_Disease_Med_Auto_Class_Name) {
            this.Modify_Disease_Med_Auto_Class_Name = Modify_Disease_Med_Auto_Class_Name;
        }

        public String getLaboratory_text_Med_Auto_Class() {
            return Laboratory_text_Med_Auto_Class;
        }

        public void setLaboratory_text_Med_Auto_Class(String Laboratory_text_Med_Auto_Class) {
            this.Laboratory_text_Med_Auto_Class = Laboratory_text_Med_Auto_Class;
        }

        public String getLaboratory_text_Med_Auto_Class_Name() {
            return Laboratory_text_Med_Auto_Class_Name;
        }

        public void setLaboratory_text_Med_Auto_Class_Name(String Laboratory_text_Med_Auto_Class_Name) {
            this.Laboratory_text_Med_Auto_Class_Name = Laboratory_text_Med_Auto_Class_Name;
        }

        public String getImage_Addition_Auto_Class() {
            return Image_Addition_Auto_Class;
        }

        public void setImage_Addition_Auto_Class(String Image_Addition_Auto_Class) {
            this.Image_Addition_Auto_Class = Image_Addition_Auto_Class;
        }

        public String getImage_Addition_Auto_Class_Name() {
            return Image_Addition_Auto_Class_Name;
        }

        public void setImage_Addition_Auto_Class_Name(String Image_Addition_Auto_Class_Name) {
            this.Image_Addition_Auto_Class_Name = Image_Addition_Auto_Class_Name;
        }

    }

    public static class Medical_Set04_Information {

        /**
         * 入金の取扱い区分
         */
        private String Ic_Request_Code;

        private String Ic_Request_Code_Name;

        /**
         * 入金・返金額設定区分
         */
        private String Ic_Re_Code;

        private String Ic_Re_Code_Name;

        /**
         * 訂正の請求書金額
         */
        private String Modify_Invoice_Receipt_Code;

        private String Modify_Invoice_Receipt_Code_Name;

        public String getIc_Request_Code() {
            return Ic_Request_Code;
        }

        public void setIc_Request_Code(String Ic_Request_Code) {
            this.Ic_Request_Code = Ic_Request_Code;
        }

        public String getIc_Request_Code_Name() {
            return Ic_Request_Code_Name;
        }

        public void setIc_Request_Code_Name(String Ic_Request_Code_Name) {
            this.Ic_Request_Code_Name = Ic_Request_Code_Name;
        }

        public String getIc_Re_Code() {
            return Ic_Re_Code;
        }

        public void setIc_Re_Code(String Ic_Re_Code) {
            this.Ic_Re_Code = Ic_Re_Code;
        }

        public String getIc_Re_Code_Name() {
            return Ic_Re_Code_Name;
        }

        public void setIc_Re_Code_Name(String Ic_Re_Code_Name) {
            this.Ic_Re_Code_Name = Ic_Re_Code_Name;
        }

        public String getModify_Invoice_Receipt_Code() {
            return Modify_Invoice_Receipt_Code;
        }

        public void setModify_Invoice_Receipt_Code(String Modify_Invoice_Receipt_Code) {
            this.Modify_Invoice_Receipt_Code = Modify_Invoice_Receipt_Code;
        }

        public String getModify_Invoice_Receipt_Code_Name() {
            return Modify_Invoice_Receipt_Code_Name;
        }

        public void setModify_Invoice_Receipt_Code_Name(String Modify_Invoice_Receipt_Code_Name) {
            this.Modify_Invoice_Receipt_Code_Name = Modify_Invoice_Receipt_Code_Name;
        }

    }

}
