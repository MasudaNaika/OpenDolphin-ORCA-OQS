package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptevalv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsptevalv2res {

    private Hsptevalv2res private_objects;

    public Hsptevalv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptevalv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptevalv2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Patient_Information Patient_Information;

        private Admission_Discharge_Date[] Admission_Discharge_Date;

        private String Perform_Month;

        private Medical_Condition[] Medical_Condition;

        private ADL_Score[] ADL_Score;

        private String Medical_Condition_Level_Daily;

        private String ADL_Total_Score_Daily;

        private Patient_Condition Patient_Condition;

        private String Designr_Total_Score_Daily;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Admission_Discharge_Date[] getAdmission_Discharge_Date() {
            return Admission_Discharge_Date;
        }

        public void setAdmission_Discharge_Date(Admission_Discharge_Date[] Admission_Discharge_Date) {
            this.Admission_Discharge_Date = Admission_Discharge_Date;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public Medical_Condition[] getMedical_Condition() {
            return Medical_Condition;
        }

        public void setMedical_Condition(Medical_Condition[] Medical_Condition) {
            this.Medical_Condition = Medical_Condition;
        }

        public ADL_Score[] getADL_Score() {
            return ADL_Score;
        }

        public void setADL_Score(ADL_Score[] ADL_Score) {
            this.ADL_Score = ADL_Score;
        }

        public String getMedical_Condition_Level_Daily() {
            return Medical_Condition_Level_Daily;
        }

        public void setMedical_Condition_Level_Daily(String Medical_Condition_Level_Daily) {
            this.Medical_Condition_Level_Daily = Medical_Condition_Level_Daily;
        }

        public String getADL_Total_Score_Daily() {
            return ADL_Total_Score_Daily;
        }

        public void setADL_Total_Score_Daily(String ADL_Total_Score_Daily) {
            this.ADL_Total_Score_Daily = ADL_Total_Score_Daily;
        }

        public Patient_Condition getPatient_Condition() {
            return Patient_Condition;
        }

        public void setPatient_Condition(Patient_Condition Patient_Condition) {
            this.Patient_Condition = Patient_Condition;
        }

        public String getDesignr_Total_Score_Daily() {
            return Designr_Total_Score_Daily;
        }

        public void setDesignr_Total_Score_Daily(String Designr_Total_Score_Daily) {
            this.Designr_Total_Score_Daily = Designr_Total_Score_Daily;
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

    public static class Admission_Discharge_Date {

        private String Admission_Date;

        private String Discharge_Date;

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(String Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

    }

    public static class Medical_Condition {

        private String Level;

        private String Level_Identification;

        private String ID;

        private String Name;

        private String Evaluation_Month;

        private String Evaluation_Daily;

        public String getLevel() {
            return Level;
        }

        public void setLevel(String Level) {
            this.Level = Level;
        }

        public String getLevel_Identification() {
            return Level_Identification;
        }

        public void setLevel_Identification(String Level_Identification) {
            this.Level_Identification = Level_Identification;
        }

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

        public String getEvaluation_Month() {
            return Evaluation_Month;
        }

        public void setEvaluation_Month(String Evaluation_Month) {
            this.Evaluation_Month = Evaluation_Month;
        }

        public String getEvaluation_Daily() {
            return Evaluation_Daily;
        }

        public void setEvaluation_Daily(String Evaluation_Daily) {
            this.Evaluation_Daily = Evaluation_Daily;
        }

    }

    public static class ADL_Score {

        private String ID;

        private String Name;

        private String Evaluation_Daily;

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

        public String getEvaluation_Daily() {
            return Evaluation_Daily;
        }

        public void setEvaluation_Daily(String Evaluation_Daily) {
            this.Evaluation_Daily = Evaluation_Daily;
        }

    }

    public static class Patient_Condition {

        private String Evaluation_Daily;

        private String Evaluation_Difference;

        private String Evaluation_Class;

        public String getEvaluation_Daily() {
            return Evaluation_Daily;
        }

        public void setEvaluation_Daily(String Evaluation_Daily) {
            this.Evaluation_Daily = Evaluation_Daily;
        }

        public String getEvaluation_Difference() {
            return Evaluation_Difference;
        }

        public void setEvaluation_Difference(String Evaluation_Difference) {
            this.Evaluation_Difference = Evaluation_Difference;
        }

        public String getEvaluation_Class() {
            return Evaluation_Class;
        }

        public void setEvaluation_Class(String Evaluation_Class) {
            this.Evaluation_Class = Evaluation_Class;
        }

    }

}
