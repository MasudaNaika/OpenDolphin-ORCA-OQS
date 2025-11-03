package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_diseasev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_diseasev3res {

    private Diseaseres diseaseres;

    public Diseaseres getDiseaseres() {
        return diseaseres;
    }

    public void setDiseaseres(Diseaseres diseaseres) {
        this.diseaseres = diseaseres;
    }

    public static class Diseaseres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Perform_Date;

        private String Perform_Time;

        private String Department_Code;

        private String Department_Name;

        private String Patient_ID;

        private String Death_Flag;

        private String Base_Month;

        private Disease_Message_Information[] Disease_Message_Information;

        private Disease_Unmatch_Information Disease_Unmatch_Information;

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

        public String getPerform_Time() {
            return Perform_Time;
        }

        public void setPerform_Time(String Perform_Time) {
            this.Perform_Time = Perform_Time;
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

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getDeath_Flag() {
            return Death_Flag;
        }

        public void setDeath_Flag(String Death_Flag) {
            this.Death_Flag = Death_Flag;
        }

        public String getBase_Month() {
            return Base_Month;
        }

        public void setBase_Month(String Base_Month) {
            this.Base_Month = Base_Month;
        }

        public Disease_Message_Information[] getDisease_Message_Information() {
            return Disease_Message_Information;
        }

        public void setDisease_Message_Information(Disease_Message_Information[] Disease_Message_Information) {
            this.Disease_Message_Information = Disease_Message_Information;
        }

        public Disease_Unmatch_Information getDisease_Unmatch_Information() {
            return Disease_Unmatch_Information;
        }

        public void setDisease_Unmatch_Information(Disease_Unmatch_Information Disease_Unmatch_Information) {
            this.Disease_Unmatch_Information = Disease_Unmatch_Information;
        }

    }

    public static class Disease_Message_Information {

        private String Disease_Result;

        private String Disease_Result_Message;

        private Disease_Warning_Info Disease_Warning_Info;

        public String getDisease_Result() {
            return Disease_Result;
        }

        public void setDisease_Result(String Disease_Result) {
            this.Disease_Result = Disease_Result;
        }

        public String getDisease_Result_Message() {
            return Disease_Result_Message;
        }

        public void setDisease_Result_Message(String Disease_Result_Message) {
            this.Disease_Result_Message = Disease_Result_Message;
        }

        public Disease_Warning_Info getDisease_Warning_Info() {
            return Disease_Warning_Info;
        }

        public void setDisease_Warning_Info(Disease_Warning_Info Disease_Warning_Info) {
            this.Disease_Warning_Info = Disease_Warning_Info;
        }

    }

    public static class Disease_Unmatch_Information {

        private String Disease_Unmatch_Information_Overflow;

        private Disease_Unmatch_Info[] Disease_Unmatch_Info;

        public String getDisease_Unmatch_Information_Overflow() {
            return Disease_Unmatch_Information_Overflow;
        }

        public void setDisease_Unmatch_Information_Overflow(String Disease_Unmatch_Information_Overflow) {
            this.Disease_Unmatch_Information_Overflow = Disease_Unmatch_Information_Overflow;
        }

        public Disease_Unmatch_Info[] getDisease_Unmatch_Info() {
            return Disease_Unmatch_Info;
        }

        public void setDisease_Unmatch_Info(Disease_Unmatch_Info[] Disease_Unmatch_Info) {
            this.Disease_Unmatch_Info = Disease_Unmatch_Info;
        }

    }

    public static class Disease_Warning_Info {

        private String Disease_Warning;

        private String Disease_Warning_Message;

        private String Disease_Warning_Item_Position;

        private String Disease_Warning_StartDate;

        private String Disease_Warning_Name;

        private String Disease_Warning_Code;

        private String Disease_Warning_Change;

        public String getDisease_Warning() {
            return Disease_Warning;
        }

        public void setDisease_Warning(String Disease_Warning) {
            this.Disease_Warning = Disease_Warning;
        }

        public String getDisease_Warning_Message() {
            return Disease_Warning_Message;
        }

        public void setDisease_Warning_Message(String Disease_Warning_Message) {
            this.Disease_Warning_Message = Disease_Warning_Message;
        }

        public String getDisease_Warning_Item_Position() {
            return Disease_Warning_Item_Position;
        }

        public void setDisease_Warning_Item_Position(String Disease_Warning_Item_Position) {
            this.Disease_Warning_Item_Position = Disease_Warning_Item_Position;
        }

        public String getDisease_Warning_StartDate() {
            return Disease_Warning_StartDate;
        }

        public void setDisease_Warning_StartDate(String Disease_Warning_StartDate) {
            this.Disease_Warning_StartDate = Disease_Warning_StartDate;
        }

        public String getDisease_Warning_Name() {
            return Disease_Warning_Name;
        }

        public void setDisease_Warning_Name(String Disease_Warning_Name) {
            this.Disease_Warning_Name = Disease_Warning_Name;
        }

        public String getDisease_Warning_Code() {
            return Disease_Warning_Code;
        }

        public void setDisease_Warning_Code(String Disease_Warning_Code) {
            this.Disease_Warning_Code = Disease_Warning_Code;
        }

        public String getDisease_Warning_Change() {
            return Disease_Warning_Change;
        }

        public void setDisease_Warning_Change(String Disease_Warning_Change) {
            this.Disease_Warning_Change = Disease_Warning_Change;
        }

    }

    public static class Disease_Unmatch_Info {

        private String Disease_Code;

        private String Disease_Name;

        private String Disease_Supplement_Name;

        private Disease_Supplement_Single[] Disease_Supplement_Single;

        private String Disease_InOut;

        private String Disease_Category;

        private String Disease_SuspectedFlag;

        private String Disease_AcuteFlag;

        private String Disease_StartDate;

        private String Disease_EndDate;

        private String Disease_OutCome;

        private String Disease_Karte_Name;

        private String Disease_Class;

        private String Insurance_Combination_Number;

        private String Disease_Receipt_Print;

        private String Disease_Receipt_Print_Period;

        private String Insurance_Disease;

        private String Discharge_Certificate;

        private String Main_Disease_Class;

        private String Sub_Disease_Class;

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
