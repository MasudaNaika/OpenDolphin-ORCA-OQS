package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patient_medical_all.
 *
 * @author masuda, Masudana Ika
 */
public class Xml_patient_medical_all {

    private Patient_Medical_All[] Patient_Medical_All;

    public Patient_Medical_All[] getPatient_Medical_All() {
        return Patient_Medical_All;
    }

    public void setPatient_Medical_All(Patient_Medical_All[] Patient_Medical_All) {
        this.Patient_Medical_All = Patient_Medical_All;
    }

    public static class Patient_Medical_All {

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 診療日付
         */
        private String Perform_Date;

        private String Department_Code;

        private String Department_Name;

        private String Sequential_Number;

        /**
         * 伝票番号
         */
        private String Invoice_Number;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * ドクター
         */
        private String Physician_Code;

        private String Physician_WholeName;

        /**
         * 更新日
         */
        private String Update_Date;

        private String Update_Time;

        private String Medical_Information_Overflow;

        /**
         * 診療内容
         */
        private Medical_Information[] Medical_Information;

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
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

        public String getSequential_Number() {
            return Sequential_Number;
        }

        public void setSequential_Number(String Sequential_Number) {
            this.Sequential_Number = Sequential_Number;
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

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getPhysician_WholeName() {
            return Physician_WholeName;
        }

        public void setPhysician_WholeName(String Physician_WholeName) {
            this.Physician_WholeName = Physician_WholeName;
        }

        public String getUpdate_Date() {
            return Update_Date;
        }

        public void setUpdate_Date(String Update_Date) {
            this.Update_Date = Update_Date;
        }

        public String getUpdate_Time() {
            return Update_Time;
        }

        public void setUpdate_Time(String Update_Time) {
            this.Update_Time = Update_Time;
        }

        public String getMedical_Information_Overflow() {
            return Medical_Information_Overflow;
        }

        public void setMedical_Information_Overflow(String Medical_Information_Overflow) {
            this.Medical_Information_Overflow = Medical_Information_Overflow;
        }

        public Medical_Information[] getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information[] Medical_Information) {
            this.Medical_Information = Medical_Information;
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

    public static class Medical_Information {

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private String Medical_Class_Point;

        private String Medical_Class_Money;

        private String Medical_Class_code;

        private String Medical_Inclusion_Class;

        /**
         * 包括検査の検査数
         */
        private String Medical_Examination_Count;

        private Medication_info[] Medication_info;

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class_Name() {
            return Medical_Class_Name;
        }

        public void setMedical_Class_Name(String Medical_Class_Name) {
            this.Medical_Class_Name = Medical_Class_Name;
        }

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

        public String getMedical_Class_Point() {
            return Medical_Class_Point;
        }

        public void setMedical_Class_Point(String Medical_Class_Point) {
            this.Medical_Class_Point = Medical_Class_Point;
        }

        public String getMedical_Class_Money() {
            return Medical_Class_Money;
        }

        public void setMedical_Class_Money(String Medical_Class_Money) {
            this.Medical_Class_Money = Medical_Class_Money;
        }

        public String getMedical_Class_code() {
            return Medical_Class_code;
        }

        public void setMedical_Class_code(String Medical_Class_code) {
            this.Medical_Class_code = Medical_Class_code;
        }

        public String getMedical_Inclusion_Class() {
            return Medical_Inclusion_Class;
        }

        public void setMedical_Inclusion_Class(String Medical_Inclusion_Class) {
            this.Medical_Inclusion_Class = Medical_Inclusion_Class;
        }

        public String getMedical_Examination_Count() {
            return Medical_Examination_Count;
        }

        public void setMedical_Examination_Count(String Medical_Examination_Count) {
            this.Medical_Examination_Count = Medical_Examination_Count;
        }

        public Medication_info[] getMedication_info() {
            return Medication_info;
        }

        public void setMedication_info(Medication_info[] Medication_info) {
            this.Medication_info = Medication_info;
        }

    }

    public static class Medication_info {

        private String Medication_Code;

        private String Medication_Name;

        /**
         * コメント入力内容
         */
        private String Medication_Name_Input_Value;

        private String Medication_Number;

        private String Unit_Code;

        private String Unit_Code_Name;

        private Medication_Input_Info[] Medication_Input_Info;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_Name_Input_Value() {
            return Medication_Name_Input_Value;
        }

        public void setMedication_Name_Input_Value(String Medication_Name_Input_Value) {
            this.Medication_Name_Input_Value = Medication_Name_Input_Value;
        }

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
        }

        public String getUnit_Code() {
            return Unit_Code;
        }

        public void setUnit_Code(String Unit_Code) {
            this.Unit_Code = Unit_Code;
        }

        public String getUnit_Code_Name() {
            return Unit_Code_Name;
        }

        public void setUnit_Code_Name(String Unit_Code_Name) {
            this.Unit_Code_Name = Unit_Code_Name;
        }

        public Medication_Input_Info[] getMedication_Input_Info() {
            return Medication_Input_Info;
        }

        public void setMedication_Input_Info(Medication_Input_Info[] Medication_Input_Info) {
            this.Medication_Input_Info = Medication_Input_Info;
        }

    }

    public static class Medication_Input_Info {

        private String Medication_Input_Code;

        public String getMedication_Input_Code() {
            return Medication_Input_Code;
        }

        public void setMedication_Input_Code(String Medication_Input_Code) {
            this.Medication_Input_Code = Medication_Input_Code;
        }

    }

}
