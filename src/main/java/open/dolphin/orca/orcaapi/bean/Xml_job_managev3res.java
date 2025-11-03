package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_job_managev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_job_managev3res {

    private Job_managev3res job_managev3res;

    public Job_managev3res getJob_managev3res() {
        return job_managev3res;
    }

    public void setJob_managev3res(Job_managev3res job_managev3res) {
        this.job_managev3res = job_managev3res;
    }

    public static class Job_managev3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Api_Result_Warning;

        private String Api_Result_Warning_Message;

        private String Reskey;

        private String Job_Manage_Select;

        private String Job_Manage_Select_Name;

        private String Job_Manage_StartDate;

        private String Job_Manage_StartTime;

        private Job_Manage_Information[] Job_Manage_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getResponse_Number() {
            return Response_Number;
        }

        public void setResponse_Number(String Response_Number) {
            this.Response_Number = Response_Number;
        }

        public String getKarte_Uid() {
            return Karte_Uid;
        }

        public void setKarte_Uid(String Karte_Uid) {
            this.Karte_Uid = Karte_Uid;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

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

        public String getApi_Result_Warning() {
            return Api_Result_Warning;
        }

        public void setApi_Result_Warning(String Api_Result_Warning) {
            this.Api_Result_Warning = Api_Result_Warning;
        }

        public String getApi_Result_Warning_Message() {
            return Api_Result_Warning_Message;
        }

        public void setApi_Result_Warning_Message(String Api_Result_Warning_Message) {
            this.Api_Result_Warning_Message = Api_Result_Warning_Message;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public String getJob_Manage_Select() {
            return Job_Manage_Select;
        }

        public void setJob_Manage_Select(String Job_Manage_Select) {
            this.Job_Manage_Select = Job_Manage_Select;
        }

        public String getJob_Manage_Select_Name() {
            return Job_Manage_Select_Name;
        }

        public void setJob_Manage_Select_Name(String Job_Manage_Select_Name) {
            this.Job_Manage_Select_Name = Job_Manage_Select_Name;
        }

        public String getJob_Manage_StartDate() {
            return Job_Manage_StartDate;
        }

        public void setJob_Manage_StartDate(String Job_Manage_StartDate) {
            this.Job_Manage_StartDate = Job_Manage_StartDate;
        }

        public String getJob_Manage_StartTime() {
            return Job_Manage_StartTime;
        }

        public void setJob_Manage_StartTime(String Job_Manage_StartTime) {
            this.Job_Manage_StartTime = Job_Manage_StartTime;
        }

        public Job_Manage_Information[] getJob_Manage_Information() {
            return Job_Manage_Information;
        }

        public void setJob_Manage_Information(Job_Manage_Information[] Job_Manage_Information) {
            this.Job_Manage_Information = Job_Manage_Information;
        }

    }

    public static class Job_Manage_Information {

        private String Job_Manage_No;

        private String Job_Manage_Program_Label;

        private String Job_Manage_Job_Id;

        private String Job_Manage_StartDate;

        private String Job_Manage_StartTime;

        private String Job_Manage_EndDate;

        private String Job_Manage_EndTime;

        private String Job_Manage_Step_StartTime;

        private String Job_Manage_Step_EndTime;

        private String Job_Manage_Error_Code;

        private String Job_Manage_Error_Message;

        private String Job_Processing;

        public String getJob_Manage_No() {
            return Job_Manage_No;
        }

        public void setJob_Manage_No(String Job_Manage_No) {
            this.Job_Manage_No = Job_Manage_No;
        }

        public String getJob_Manage_Program_Label() {
            return Job_Manage_Program_Label;
        }

        public void setJob_Manage_Program_Label(String Job_Manage_Program_Label) {
            this.Job_Manage_Program_Label = Job_Manage_Program_Label;
        }

        public String getJob_Manage_Job_Id() {
            return Job_Manage_Job_Id;
        }

        public void setJob_Manage_Job_Id(String Job_Manage_Job_Id) {
            this.Job_Manage_Job_Id = Job_Manage_Job_Id;
        }

        public String getJob_Manage_StartDate() {
            return Job_Manage_StartDate;
        }

        public void setJob_Manage_StartDate(String Job_Manage_StartDate) {
            this.Job_Manage_StartDate = Job_Manage_StartDate;
        }

        public String getJob_Manage_StartTime() {
            return Job_Manage_StartTime;
        }

        public void setJob_Manage_StartTime(String Job_Manage_StartTime) {
            this.Job_Manage_StartTime = Job_Manage_StartTime;
        }

        public String getJob_Manage_EndDate() {
            return Job_Manage_EndDate;
        }

        public void setJob_Manage_EndDate(String Job_Manage_EndDate) {
            this.Job_Manage_EndDate = Job_Manage_EndDate;
        }

        public String getJob_Manage_EndTime() {
            return Job_Manage_EndTime;
        }

        public void setJob_Manage_EndTime(String Job_Manage_EndTime) {
            this.Job_Manage_EndTime = Job_Manage_EndTime;
        }

        public String getJob_Manage_Step_StartTime() {
            return Job_Manage_Step_StartTime;
        }

        public void setJob_Manage_Step_StartTime(String Job_Manage_Step_StartTime) {
            this.Job_Manage_Step_StartTime = Job_Manage_Step_StartTime;
        }

        public String getJob_Manage_Step_EndTime() {
            return Job_Manage_Step_EndTime;
        }

        public void setJob_Manage_Step_EndTime(String Job_Manage_Step_EndTime) {
            this.Job_Manage_Step_EndTime = Job_Manage_Step_EndTime;
        }

        public String getJob_Manage_Error_Code() {
            return Job_Manage_Error_Code;
        }

        public void setJob_Manage_Error_Code(String Job_Manage_Error_Code) {
            this.Job_Manage_Error_Code = Job_Manage_Error_Code;
        }

        public String getJob_Manage_Error_Message() {
            return Job_Manage_Error_Message;
        }

        public void setJob_Manage_Error_Message(String Job_Manage_Error_Message) {
            this.Job_Manage_Error_Message = Job_Manage_Error_Message;
        }

        public String getJob_Processing() {
            return Job_Processing;
        }

        public void setJob_Processing(String Job_Processing) {
            this.Job_Processing = Job_Processing;
        }

    }

}
