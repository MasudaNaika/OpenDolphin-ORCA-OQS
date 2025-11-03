package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv2res3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv2res3 {

    private Medicalv2res3 medicalv2res3;

    public Medicalv2res3 getMedicalv2res3() {
        return medicalv2res3;
    }

    public void setMedicalv2res3(Medicalv2res3 medicalv2res3) {
        this.medicalv2res3 = medicalv2res3;
    }

    public static class Medicalv2res3 {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 初診算定日
         */
        private String First_Calculation_Date;

        /**
         * 最終来院日
         */
        private String LastVisit_Date;

        /**
         * 診療科
         */
        private String Department_Code;

        private String Department_Name;

        /**
         * 初回来院日
         */
        private String FirstVisit_Date;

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

        public String getFirst_Calculation_Date() {
            return First_Calculation_Date;
        }

        public void setFirst_Calculation_Date(String First_Calculation_Date) {
            this.First_Calculation_Date = First_Calculation_Date;
        }

        public String getLastVisit_Date() {
            return LastVisit_Date;
        }

        public void setLastVisit_Date(String LastVisit_Date) {
            this.LastVisit_Date = LastVisit_Date;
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

        public String getFirstVisit_Date() {
            return FirstVisit_Date;
        }

        public void setFirstVisit_Date(String FirstVisit_Date) {
            this.FirstVisit_Date = FirstVisit_Date;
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

}
