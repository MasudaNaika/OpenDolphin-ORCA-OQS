package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_job_managev3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_job_managev3req {

    private Job_managev3req job_managev3req;

    public Job_managev3req getJob_managev3req() {
        return job_managev3req;
    }

    public void setJob_managev3req(Job_managev3req job_managev3req) {
        this.job_managev3req = job_managev3req;
    }

    public static class Job_managev3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Job_Manage_Select;

        private String Job_Manage_StartDate;

        private String Job_Manage_StartTime;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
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

        public String getJob_Manage_Select() {
            return Job_Manage_Select;
        }

        public void setJob_Manage_Select(String Job_Manage_Select) {
            this.Job_Manage_Select = Job_Manage_Select;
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

    }

}
