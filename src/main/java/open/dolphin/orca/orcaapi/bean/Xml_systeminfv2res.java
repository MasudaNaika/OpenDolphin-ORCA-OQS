package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_systeminfv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_systeminfv2res {

    private Systeminfv2res private_objects;

    public Systeminfv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Systeminfv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Systeminfv2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Jma_Receipt_Version;

        private Database_Information Database_Information;

        private Master_Update_Information Master_Update_Information;

        private Program_Update_Information[] Program_Update_Information;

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

        public String getJma_Receipt_Version() {
            return Jma_Receipt_Version;
        }

        public void setJma_Receipt_Version(String Jma_Receipt_Version) {
            this.Jma_Receipt_Version = Jma_Receipt_Version;
        }

        public Database_Information getDatabase_Information() {
            return Database_Information;
        }

        public void setDatabase_Information(Database_Information Database_Information) {
            this.Database_Information = Database_Information;
        }

        public Master_Update_Information getMaster_Update_Information() {
            return Master_Update_Information;
        }

        public void setMaster_Update_Information(Master_Update_Information Master_Update_Information) {
            this.Master_Update_Information = Master_Update_Information;
        }

        public Program_Update_Information[] getProgram_Update_Information() {
            return Program_Update_Information;
        }

        public void setProgram_Update_Information(Program_Update_Information[] Program_Update_Information) {
            this.Program_Update_Information = Program_Update_Information;
        }

    }

    public static class Database_Information {

        private String Local_Version;

        private String New_Version;

        public String getLocal_Version() {
            return Local_Version;
        }

        public void setLocal_Version(String Local_Version) {
            this.Local_Version = Local_Version;
        }

        public String getNew_Version() {
            return New_Version;
        }

        public void setNew_Version(String New_Version) {
            this.New_Version = New_Version;
        }

    }

    public static class Master_Update_Information {

        private String Last_Update_Date;

        private Master_Version_Information[] Master_Version_Information;

        public String getLast_Update_Date() {
            return Last_Update_Date;
        }

        public void setLast_Update_Date(String Last_Update_Date) {
            this.Last_Update_Date = Last_Update_Date;
        }

        public Master_Version_Information[] getMaster_Version_Information() {
            return Master_Version_Information;
        }

        public void setMaster_Version_Information(Master_Version_Information[] Master_Version_Information) {
            this.Master_Version_Information = Master_Version_Information;
        }

    }

    public static class Program_Update_Information {

        private String Date;

        private String State;

        private String Comment;

        public String getDate() {
            return Date;
        }

        public void setDate(String Date) {
            this.Date = Date;
        }

        public String getState() {
            return State;
        }

        public void setState(String State) {
            this.State = State;
        }

        public String getComment() {
            return Comment;
        }

        public void setComment(String Comment) {
            this.Comment = Comment;
        }

    }

    public static class Master_Version_Information {

        private String Name;

        private String Local_Version;

        private String New_Version;

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

        public String getLocal_Version() {
            return Local_Version;
        }

        public void setLocal_Version(String Local_Version) {
            this.Local_Version = Local_Version;
        }

        public String getNew_Version() {
            return New_Version;
        }

        public void setNew_Version(String New_Version) {
            this.New_Version = New_Version;
        }

    }

}
