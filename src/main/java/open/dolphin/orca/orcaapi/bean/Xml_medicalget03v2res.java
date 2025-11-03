package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalget03v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalget03v2res {

    private Medicalget03res medicalget03res;

    public Medicalget03res getMedicalget03res() {
        return medicalget03res;
    }

    public void setMedicalget03res(Medicalget03res medicalget03res) {
        this.medicalget03res = medicalget03res;
    }

    public static class Medicalget03res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Patient_Information Patient_Information;

        private String Perform_Date;

        private Medical_List_Information[] Medical_List_Information;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public Medical_List_Information[] getMedical_List_Information() {
            return Medical_List_Information;
        }

        public void setMedical_List_Information(Medical_List_Information[] Medical_List_Information) {
            this.Medical_List_Information = Medical_List_Information;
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

    public static class Medical_List_Information {

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medication_Code;

        private String Medication_Name;

        private String Unit_Code;

        private String Unit_Code_Name;

        private String Medical_Class_code;

        private String Medical_Inclusion_Class;

        private String Perform_Total_Number;

        private String Perform_Calendar;

        private Perform_Day_Information[] Perform_Day_Information;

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

        public String getPerform_Total_Number() {
            return Perform_Total_Number;
        }

        public void setPerform_Total_Number(String Perform_Total_Number) {
            this.Perform_Total_Number = Perform_Total_Number;
        }

        public String getPerform_Calendar() {
            return Perform_Calendar;
        }

        public void setPerform_Calendar(String Perform_Calendar) {
            this.Perform_Calendar = Perform_Calendar;
        }

        public Perform_Day_Information[] getPerform_Day_Information() {
            return Perform_Day_Information;
        }

        public void setPerform_Day_Information(Perform_Day_Information[] Perform_Day_Information) {
            this.Perform_Day_Information = Perform_Day_Information;
        }

    }

    public static class Perform_Day_Information {

        private String Perform_Day;

        private String Perform_Day_Number;

        public String getPerform_Day() {
            return Perform_Day;
        }

        public void setPerform_Day(String Perform_Day) {
            this.Perform_Day = Perform_Day;
        }

        public String getPerform_Day_Number() {
            return Perform_Day_Number;
        }

        public void setPerform_Day_Number(String Perform_Day_Number) {
            this.Perform_Day_Number = Perform_Day_Number;
        }

    }

}
