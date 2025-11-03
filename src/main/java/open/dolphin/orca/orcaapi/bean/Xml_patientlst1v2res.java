package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientlst1v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientlst1v2res {

    private Patientlst1res patientlst1res;

    public Patientlst1res getPatientlst1res() {
        return patientlst1res;
    }

    public void setPatientlst1res(Patientlst1res patientlst1res) {
        this.patientlst1res = patientlst1res;
    }

    public static class Patientlst1res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Target_Patient_Count;

        private Patient_Information[] Patient_Information;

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

        public String getTarget_Patient_Count() {
            return Target_Patient_Count;
        }

        public void setTarget_Patient_Count(String Target_Patient_Count) {
            this.Target_Patient_Count = Target_Patient_Count;
        }

        public Patient_Information[] getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information[] Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private String CreateDate;

        private String UpdateDate;

        private String UpdateTime;

        private String TestPatient_Flag;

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

        public String getCreateDate() {
            return CreateDate;
        }

        public void setCreateDate(String CreateDate) {
            this.CreateDate = CreateDate;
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

        public String getTestPatient_Flag() {
            return TestPatient_Flag;
        }

        public void setTestPatient_Flag(String TestPatient_Flag) {
            this.TestPatient_Flag = TestPatient_Flag;
        }

    }

}
