package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_masterlastupdatev3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_masterlastupdatev3res {

    private Masterlastupdatev3res masterlastupdatev3res;

    public Masterlastupdatev3res getMasterlastupdatev3res() {
        return masterlastupdatev3res;
    }

    public void setMasterlastupdatev3res(Masterlastupdatev3res masterlastupdatev3res) {
        this.masterlastupdatev3res = masterlastupdatev3res;
    }

    public static class Masterlastupdatev3res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Master_Last_Update_Information[] Master_Last_Update_Information;

        private String Master_Id;

        private String Last_Update_Date;

        private Update_Information[] Update_Information;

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

        public Master_Last_Update_Information[] getMaster_Last_Update_Information() {
            return Master_Last_Update_Information;
        }

        public void setMaster_Last_Update_Information(Master_Last_Update_Information[] Master_Last_Update_Information) {
            this.Master_Last_Update_Information = Master_Last_Update_Information;
        }

        public String getMaster_Id() {
            return Master_Id;
        }

        public void setMaster_Id(String Master_Id) {
            this.Master_Id = Master_Id;
        }

        public String getLast_Update_Date() {
            return Last_Update_Date;
        }

        public void setLast_Update_Date(String Last_Update_Date) {
            this.Last_Update_Date = Last_Update_Date;
        }

        public Update_Information[] getUpdate_Information() {
            return Update_Information;
        }

        public void setUpdate_Information(Update_Information[] Update_Information) {
            this.Update_Information = Update_Information;
        }

    }

    public static class Master_Last_Update_Information {

        private String Master_Id;

        private String Last_Update_Date;

        public String getMaster_Id() {
            return Master_Id;
        }

        public void setMaster_Id(String Master_Id) {
            this.Master_Id = Master_Id;
        }

        public String getLast_Update_Date() {
            return Last_Update_Date;
        }

        public void setLast_Update_Date(String Last_Update_Date) {
            this.Last_Update_Date = Last_Update_Date;
        }

    }

    public static class Update_Information {

        private String Update_Date;

        private String Count;

        public String getUpdate_Date() {
            return Update_Date;
        }

        public void setUpdate_Date(String Update_Date) {
            this.Update_Date = Update_Date;
        }

        public String getCount() {
            return Count;
        }

        public void setCount(String Count) {
            this.Count = Count;
        }

    }

}
