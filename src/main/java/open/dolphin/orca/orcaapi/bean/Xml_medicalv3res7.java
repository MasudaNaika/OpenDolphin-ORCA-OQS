package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res7.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res7 {

    private Medicalv3res7 medicalv3res7;

    public Medicalv3res7 getMedicalv3res7() {
        return medicalv3res7;
    }

    public void setMedicalv3res7(Medicalv3res7 medicalv3res7) {
        this.medicalv3res7 = medicalv3res7;
    }

    public static class Medicalv3res7 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Delete_Information Delete_Information;

        /**
         * 排他制御一覧
         */
        private Lock_Information[] Lock_Information;

        /**
         * 確認メッセージ
         */
        private Delete_Select_Information Delete_Select_Information;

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

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public Delete_Information getDelete_Information() {
            return Delete_Information;
        }

        public void setDelete_Information(Delete_Information Delete_Information) {
            this.Delete_Information = Delete_Information;
        }

        public Lock_Information[] getLock_Information() {
            return Lock_Information;
        }

        public void setLock_Information(Lock_Information[] Lock_Information) {
            this.Lock_Information = Lock_Information;
        }

        public Delete_Select_Information getDelete_Select_Information() {
            return Delete_Select_Information;
        }

        public void setDelete_Select_Information(Delete_Select_Information Delete_Select_Information) {
            this.Delete_Select_Information = Delete_Select_Information;
        }

    }

    public static class Delete_Information {

        /**
         * 一括解除
         */
        private String Delete_Class;

        /**
         * 削除　カルテＵＩＤ
         */
        private String Delete_Karte_Uid;

        /**
         * 削除　オルカＵＩＤ
         */
        private String Delete_Orca_Uid;

        public String getDelete_Class() {
            return Delete_Class;
        }

        public void setDelete_Class(String Delete_Class) {
            this.Delete_Class = Delete_Class;
        }

        public String getDelete_Karte_Uid() {
            return Delete_Karte_Uid;
        }

        public void setDelete_Karte_Uid(String Delete_Karte_Uid) {
            this.Delete_Karte_Uid = Delete_Karte_Uid;
        }

        public String getDelete_Orca_Uid() {
            return Delete_Orca_Uid;
        }

        public void setDelete_Orca_Uid(String Delete_Orca_Uid) {
            this.Delete_Orca_Uid = Delete_Orca_Uid;
        }

    }

    public static class Lock_Information {

        private String Lock_Karte_Uid;

        private String Lock_Orca_Uid;

        private String Lock_Opid;

        private String Lock_Ld_Name;

        private String Lock_Patient_ID;

        private String Lock_WholeName;

        private String Lock_Date;

        private String Lock_Time;

        public String getLock_Karte_Uid() {
            return Lock_Karte_Uid;
        }

        public void setLock_Karte_Uid(String Lock_Karte_Uid) {
            this.Lock_Karte_Uid = Lock_Karte_Uid;
        }

        public String getLock_Orca_Uid() {
            return Lock_Orca_Uid;
        }

        public void setLock_Orca_Uid(String Lock_Orca_Uid) {
            this.Lock_Orca_Uid = Lock_Orca_Uid;
        }

        public String getLock_Opid() {
            return Lock_Opid;
        }

        public void setLock_Opid(String Lock_Opid) {
            this.Lock_Opid = Lock_Opid;
        }

        public String getLock_Ld_Name() {
            return Lock_Ld_Name;
        }

        public void setLock_Ld_Name(String Lock_Ld_Name) {
            this.Lock_Ld_Name = Lock_Ld_Name;
        }

        public String getLock_Patient_ID() {
            return Lock_Patient_ID;
        }

        public void setLock_Patient_ID(String Lock_Patient_ID) {
            this.Lock_Patient_ID = Lock_Patient_ID;
        }

        public String getLock_WholeName() {
            return Lock_WholeName;
        }

        public void setLock_WholeName(String Lock_WholeName) {
            this.Lock_WholeName = Lock_WholeName;
        }

        public String getLock_Date() {
            return Lock_Date;
        }

        public void setLock_Date(String Lock_Date) {
            this.Lock_Date = Lock_Date;
        }

        public String getLock_Time() {
            return Lock_Time;
        }

        public void setLock_Time(String Lock_Time) {
            this.Lock_Time = Lock_Time;
        }

    }

    public static class Delete_Select_Information {

        private String Delete_Select;

        private String Delete_Select_Message;

        public String getDelete_Select() {
            return Delete_Select;
        }

        public void setDelete_Select(String Delete_Select) {
            this.Delete_Select = Delete_Select;
        }

        public String getDelete_Select_Message() {
            return Delete_Select_Message;
        }

        public void setDelete_Select_Message(String Delete_Select_Message) {
            this.Delete_Select_Message = Delete_Select_Message;
        }

    }

}
