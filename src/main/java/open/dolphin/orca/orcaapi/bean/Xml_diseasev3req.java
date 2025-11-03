package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_diseasev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_diseasev3req {

    private Diseasereq diseasereq;

    public Diseasereq getDiseasereq() {
        return diseasereq;
    }

    public void setDiseasereq(Diseasereq diseasereq) {
        this.diseasereq = diseasereq;
    }

    public static class Diseasereq {

        private String Patient_ID;

        private String Base_Month;

        private String Perform_Date;

        private String Perform_Time;

        private Diagnosis_Information Diagnosis_Information;

        private Disease_Information[] Disease_Information;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getBase_Month() {
            return Base_Month;
        }

        public void setBase_Month(String Base_Month) {
            this.Base_Month = Base_Month;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Time() {
            return Perform_Time;
        }

        public void setPerform_Time(String Perform_Time) {
            this.Perform_Time = Perform_Time;
        }

        public Diagnosis_Information getDiagnosis_Information() {
            return Diagnosis_Information;
        }

        public void setDiagnosis_Information(Diagnosis_Information Diagnosis_Information) {
            this.Diagnosis_Information = Diagnosis_Information;
        }

        public Disease_Information[] getDisease_Information() {
            return Disease_Information;
        }

        public void setDisease_Information(Disease_Information[] Disease_Information) {
            this.Disease_Information = Disease_Information;
        }

    }

    public static class Diagnosis_Information {

        private String Department_Code;

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

    }

    public static class Disease_Information {

        private String Disease_Insurance_Class;

        private String Disease_Code;

        private String Disease_Name;

        private Disease_Single[] Disease_Single;

        private String Disease_Supplement_Name;

        private Disease_Supplement_Single[] Disease_Supplement_Single;

        /**
         * 入外区分
         */
        private String Disease_InOut;

        /**
         * 主病
         */
        private String Disease_Category;

        /**
         * 疑いフラグ
         */
        private String Disease_SuspectedFlag;

        private String Disease_AcuteFlag;

        private String Disease_StartDate;

        private String Disease_EndDate;

        /**
         * 転帰区分
         */
        private String Disease_OutCome;

        /**
         * これ以降「None」対応項目 カルテ病名
         */
        private String Disease_Karte_Name;

        /**
         * 疾患区分
         */
        private String Disease_Class;

        /**
         * 保険適用
         */
        private String Insurance_Combination_Number;

        /**
         * レセプト表示
         */
        private String Disease_Receipt_Print;

        /**
         * 表示期間
         */
        private String Disease_Receipt_Print_Period;

        /**
         * 保険病名
         */
        private String Insurance_Disease;

        /**
         * 退院証明書
         */
        private String Discharge_Certificate;

        /**
         * 原疾患区分
         */
        private String Main_Disease_Class;

        /**
         * 合併症区分
         */
        private String Sub_Disease_Class;

        public String getDisease_Insurance_Class() {
            return Disease_Insurance_Class;
        }

        public void setDisease_Insurance_Class(String Disease_Insurance_Class) {
            this.Disease_Insurance_Class = Disease_Insurance_Class;
        }

        public String getDisease_Code() {
            return Disease_Code;
        }

        public void setDisease_Code(String Disease_Code) {
            this.Disease_Code = Disease_Code;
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

        public String getDisease_InOut() {
            return Disease_InOut;
        }

        public void setDisease_InOut(String Disease_InOut) {
            this.Disease_InOut = Disease_InOut;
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

        public String getDisease_AcuteFlag() {
            return Disease_AcuteFlag;
        }

        public void setDisease_AcuteFlag(String Disease_AcuteFlag) {
            this.Disease_AcuteFlag = Disease_AcuteFlag;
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

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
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

        public String getDischarge_Certificate() {
            return Discharge_Certificate;
        }

        public void setDischarge_Certificate(String Discharge_Certificate) {
            this.Discharge_Certificate = Discharge_Certificate;
        }

        public String getMain_Disease_Class() {
            return Main_Disease_Class;
        }

        public void setMain_Disease_Class(String Main_Disease_Class) {
            this.Main_Disease_Class = Main_Disease_Class;
        }

        public String getSub_Disease_Class() {
            return Sub_Disease_Class;
        }

        public void setSub_Disease_Class(String Sub_Disease_Class) {
            this.Sub_Disease_Class = Sub_Disease_Class;
        }

    }

    public static class Disease_Single {

        private String Disease_Single_Code;

        private String Disease_Single_Name;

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
