package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_disease_infov2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_disease_infov2res {

    private Disease_infores disease_infores;

    public Disease_infores getDisease_infores() {
        return disease_infores;
    }

    public void setDisease_infores(Disease_infores disease_infores) {
        this.disease_infores = disease_infores;
    }

    public static class Disease_infores {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Information_Overflow;

        // renamed from Disease_Infores to Patient_Info
        private Patient_Info Disease_Infores;

        private String Base_Date;

        private Disease_Information[] Disease_Information;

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

        public String getInformation_Overflow() {
            return Information_Overflow;
        }

        public void setInformation_Overflow(String Information_Overflow) {
            this.Information_Overflow = Information_Overflow;
        }

        public Patient_Info getDisease_Infores() {
            return Disease_Infores;
        }

        public void setDisease_Infores(Patient_Info Disease_Infores) {
            this.Disease_Infores = Disease_Infores;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Disease_Information[] getDisease_Information() {
            return Disease_Information;
        }

        public void setDisease_Information(Disease_Information[] Disease_Information) {
            this.Disease_Information = Disease_Information;
        }

    }

    public static class Patient_Info {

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

    public static class Disease_Information {

        private String Disease_InOut;

        private String Department_Code;

        private String Insurance_Combination_Number;

        private String Third_Party_Mark;

        private String Disease_Name;

        private Disease_Single[] Disease_Single;

        private String Disease_Category;

        private String Disease_SuspectedFlag;

        private String Disease_StartDate;

        private String Disease_EndDate;

        private String Disease_OutCome;

        /**
         * 補足コメント
         */
        private String Disease_Supplement_Name;

        private Disease_Supplement_Single[] Disease_Supplement_Single;

        /**
         * カルテ病名
         */
        private String Disease_Karte_Name;

        /**
         * 疾患区分
         */
        private String Disease_Class;

        /**
         * レセプト表示と期間
         */
        private String Disease_Receipt_Print;

        private String Disease_Receipt_Print_Period;

        private String Insurance_Disease;

        private String Classification_Number_Mater;

        private String Classification_Number_Servant;

        private String Discharge_Certificate;

        private String UpdateDate;

        private String UpdateTime;

        public String getDisease_InOut() {
            return Disease_InOut;
        }

        public void setDisease_InOut(String Disease_InOut) {
            this.Disease_InOut = Disease_InOut;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getThird_Party_Mark() {
            return Third_Party_Mark;
        }

        public void setThird_Party_Mark(String Third_Party_Mark) {
            this.Third_Party_Mark = Third_Party_Mark;
        }

        public String getDisease_Name() {
            return Disease_Name;
        }

        public void setDisease_Name(String Disease_Name) {
            this.Disease_Name = Disease_Name;
        }

        public Disease_Single[] getDisease_Single() {
            return Disease_Single;
        }

        public void setDisease_Single(Disease_Single[] Disease_Single) {
            this.Disease_Single = Disease_Single;
        }

        public String getDisease_Category() {
            return Disease_Category;
        }

        public void setDisease_Category(String Disease_Category) {
            this.Disease_Category = Disease_Category;
        }

        public String getDisease_SuspectedFlag() {
            return Disease_SuspectedFlag;
        }

        public void setDisease_SuspectedFlag(String Disease_SuspectedFlag) {
            this.Disease_SuspectedFlag = Disease_SuspectedFlag;
        }

        public String getDisease_StartDate() {
            return Disease_StartDate;
        }

        public void setDisease_StartDate(String Disease_StartDate) {
            this.Disease_StartDate = Disease_StartDate;
        }

        public String getDisease_EndDate() {
            return Disease_EndDate;
        }

        public void setDisease_EndDate(String Disease_EndDate) {
            this.Disease_EndDate = Disease_EndDate;
        }

        public String getDisease_OutCome() {
            return Disease_OutCome;
        }

        public void setDisease_OutCome(String Disease_OutCome) {
            this.Disease_OutCome = Disease_OutCome;
        }

        public String getDisease_Supplement_Name() {
            return Disease_Supplement_Name;
        }

        public void setDisease_Supplement_Name(String Disease_Supplement_Name) {
            this.Disease_Supplement_Name = Disease_Supplement_Name;
        }

        public Disease_Supplement_Single[] getDisease_Supplement_Single() {
            return Disease_Supplement_Single;
        }

        public void setDisease_Supplement_Single(Disease_Supplement_Single[] Disease_Supplement_Single) {
            this.Disease_Supplement_Single = Disease_Supplement_Single;
        }

        public String getDisease_Karte_Name() {
            return Disease_Karte_Name;
        }

        public void setDisease_Karte_Name(String Disease_Karte_Name) {
            this.Disease_Karte_Name = Disease_Karte_Name;
        }

        public String getDisease_Class() {
            return Disease_Class;
        }

        public void setDisease_Class(String Disease_Class) {
            this.Disease_Class = Disease_Class;
        }

        public String getDisease_Receipt_Print() {
            return Disease_Receipt_Print;
        }

        public void setDisease_Receipt_Print(String Disease_Receipt_Print) {
            this.Disease_Receipt_Print = Disease_Receipt_Print;
        }

        public String getDisease_Receipt_Print_Period() {
            return Disease_Receipt_Print_Period;
        }

        public void setDisease_Receipt_Print_Period(String Disease_Receipt_Print_Period) {
            this.Disease_Receipt_Print_Period = Disease_Receipt_Print_Period;
        }

        public String getInsurance_Disease() {
            return Insurance_Disease;
        }

        public void setInsurance_Disease(String Insurance_Disease) {
            this.Insurance_Disease = Insurance_Disease;
        }

        public String getClassification_Number_Mater() {
            return Classification_Number_Mater;
        }

        public void setClassification_Number_Mater(String Classification_Number_Mater) {
            this.Classification_Number_Mater = Classification_Number_Mater;
        }

        public String getClassification_Number_Servant() {
            return Classification_Number_Servant;
        }

        public void setClassification_Number_Servant(String Classification_Number_Servant) {
            this.Classification_Number_Servant = Classification_Number_Servant;
        }

        public String getDischarge_Certificate() {
            return Discharge_Certificate;
        }

        public void setDischarge_Certificate(String Discharge_Certificate) {
            this.Discharge_Certificate = Discharge_Certificate;
        }

        public String getUpdateDate() {
            return UpdateDate;
        }

        public void setUpdateDate(String UpdateDate) {
            this.UpdateDate = UpdateDate;
        }

        public String getUpdateTime() {
            return UpdateTime;
        }

        public void setUpdateTime(String UpdateTime) {
            this.UpdateTime = UpdateTime;
        }

    }

    public static class Disease_Single {

        private String Disease_Single_Code;

        private String Disease_Single_Name;

        /**
         * 状態(空白:通常 1:削除 2:廃止)
         */
        private String Disease_Single_Condition;

        /**
         * ＩＣＤ１０
         */
        private String Icd10_1_2;

        private String Icd10_2_2;

        public String getDisease_Single_Code() {
            return Disease_Single_Code;
        }

        public void setDisease_Single_Code(String Disease_Single_Code) {
            this.Disease_Single_Code = Disease_Single_Code;
        }

        public String getDisease_Single_Name() {
            return Disease_Single_Name;
        }

        public void setDisease_Single_Name(String Disease_Single_Name) {
            this.Disease_Single_Name = Disease_Single_Name;
        }

        public String getDisease_Single_Condition() {
            return Disease_Single_Condition;
        }

        public void setDisease_Single_Condition(String Disease_Single_Condition) {
            this.Disease_Single_Condition = Disease_Single_Condition;
        }

        public String getIcd10_1_2() {
            return Icd10_1_2;
        }

        public void setIcd10_1_2(String Icd10_1_2) {
            this.Icd10_1_2 = Icd10_1_2;
        }

        public String getIcd10_2_2() {
            return Icd10_2_2;
        }

        public void setIcd10_2_2(String Icd10_2_2) {
            this.Icd10_2_2 = Icd10_2_2;
        }

    }

    public static class Disease_Supplement_Single {

        private String Disease_Supplement_Single_Code;

        private String Disease_Supplement_Single_Name;

        public String getDisease_Supplement_Single_Code() {
            return Disease_Supplement_Single_Code;
        }

        public void setDisease_Supplement_Single_Code(String Disease_Supplement_Single_Code) {
            this.Disease_Supplement_Single_Code = Disease_Supplement_Single_Code;
        }

        public String getDisease_Supplement_Single_Name() {
            return Disease_Supplement_Single_Name;
        }

        public void setDisease_Supplement_Single_Name(String Disease_Supplement_Single_Name) {
            this.Disease_Supplement_Single_Name = Disease_Supplement_Single_Name;
        }

    }

}
