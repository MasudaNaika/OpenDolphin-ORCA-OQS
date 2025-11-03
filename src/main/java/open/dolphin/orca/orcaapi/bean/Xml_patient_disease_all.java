package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_disease_all.
 *
 * @author masuda, Masudana Ika
 */
public class Xml_patient_disease_all {

    private Patient_Disease_All[] Patient_Disease_All;

    public Patient_Disease_All[] getPatient_Disease_All() {
        return Patient_Disease_All;
    }

    public void setPatient_Disease_All(Patient_Disease_All[] Patient_Disease_All) {
        this.Patient_Disease_All = Patient_Disease_All;
    }

    public static class Patient_Disease_All {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private Patient_Message_Information Patient_Message_Information;

        private String Disease_Base_Month;

        private String Disease_Information_Overflow;

        private Disease_Information[] Disease_Information;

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

        public Patient_Message_Information getPatient_Message_Information() {
            return Patient_Message_Information;
        }

        public void setPatient_Message_Information(Patient_Message_Information Patient_Message_Information) {
            this.Patient_Message_Information = Patient_Message_Information;
        }

        public String getDisease_Base_Month() {
            return Disease_Base_Month;
        }

        public void setDisease_Base_Month(String Disease_Base_Month) {
            this.Disease_Base_Month = Disease_Base_Month;
        }

        public String getDisease_Information_Overflow() {
            return Disease_Information_Overflow;
        }

        public void setDisease_Information_Overflow(String Disease_Information_Overflow) {
            this.Disease_Information_Overflow = Disease_Information_Overflow;
        }

        public Disease_Information[] getDisease_Information() {
            return Disease_Information;
        }

        public void setDisease_Information(Disease_Information[] Disease_Information) {
            this.Disease_Information = Disease_Information;
        }

    }

    public static class Patient_Message_Information {

        private String Patient_Result;

        public String getPatient_Result() {
            return Patient_Result;
        }

        public void setPatient_Result(String Patient_Result) {
            this.Patient_Result = Patient_Result;
        }

    }

    public static class Disease_Information {

        private Disease_Message_Information Disease_Message_Information;

        private String Disease_InOut;

        private String Department_Code;

        private String Insurance_Combination_Number;

        private String Disease_Name;

        private Disease_Single[] Disease_Single;

        private String Disease_Category;

        private String Disease_SuspectedFlag;

        private String Disease_StartDate;

        private String Disease_EndDate;

        private String Disease_OutCome;

        private String Disease_Supplement_Name;

        private Disease_Supplement_Single[] Disease_Supplement_Single;

        private String Disease_Karte_Name;

        private String Disease_Class;

        private String Disease_Receipt_Print;

        private String Disease_Receipt_Print_Period;

        private String Insurance_Disease;

        private String Classification_Number_Mater;

        private String Classification_Number_Servant;

        private String Discharge_Certificate;

        public Disease_Message_Information getDisease_Message_Information() {
            return Disease_Message_Information;
        }

        public void setDisease_Message_Information(Disease_Message_Information Disease_Message_Information) {
            this.Disease_Message_Information = Disease_Message_Information;
        }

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

    }

    public static class Disease_Message_Information {

        private String Disease_Result;

        public String getDisease_Result() {
            return Disease_Result;
        }

        public void setDisease_Result(String Disease_Result) {
            this.Disease_Result = Disease_Result;
        }

    }

    public static class Disease_Single {

        private String Disease_Single_Code;

        private String Disease_Single_Name;

        private String Disease_Single_Condition;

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

    }

    public static class Disease_Supplement_Single {

        private String Disease_Supplement_Single_Code;

        public String getDisease_Supplement_Single_Code() {
            return Disease_Supplement_Single_Code;
        }

        public void setDisease_Supplement_Single_Code(String Disease_Supplement_Single_Code) {
            this.Disease_Supplement_Single_Code = Disease_Supplement_Single_Code;
        }

    }

}
