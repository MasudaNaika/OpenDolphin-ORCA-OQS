package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_data_checkv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_data_checkv3req {

    private Data_checkv3req data_checkv3req;

    public Data_checkv3req getData_checkv3req() {
        return data_checkv3req;
    }

    public void setData_checkv3req(Data_checkv3req data_checkv3req) {
        this.data_checkv3req = data_checkv3req;
    }

    public static class Data_checkv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Perform_Month;

        private String Start_Day;

        private String End_Day;

        private String InOut;

        private Check_Insurance_Information[] Check_Insurance_Information;

        private Check_Item_Information[] Check_Item_Information;

        private String Outside_Processing_Class;

        private String Print_Order_Class;

        private Patient_Information[] Patient_Information;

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

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getStart_Day() {
            return Start_Day;
        }

        public void setStart_Day(String Start_Day) {
            this.Start_Day = Start_Day;
        }

        public String getEnd_Day() {
            return End_Day;
        }

        public void setEnd_Day(String End_Day) {
            this.End_Day = End_Day;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public Check_Insurance_Information[] getCheck_Insurance_Information() {
            return Check_Insurance_Information;
        }

        public void setCheck_Insurance_Information(Check_Insurance_Information[] Check_Insurance_Information) {
            this.Check_Insurance_Information = Check_Insurance_Information;
        }

        public Check_Item_Information[] getCheck_Item_Information() {
            return Check_Item_Information;
        }

        public void setCheck_Item_Information(Check_Item_Information[] Check_Item_Information) {
            this.Check_Item_Information = Check_Item_Information;
        }

        public String getOutside_Processing_Class() {
            return Outside_Processing_Class;
        }

        public void setOutside_Processing_Class(String Outside_Processing_Class) {
            this.Outside_Processing_Class = Outside_Processing_Class;
        }

        public String getPrint_Order_Class() {
            return Print_Order_Class;
        }

        public void setPrint_Order_Class(String Print_Order_Class) {
            this.Print_Order_Class = Print_Order_Class;
        }

        public Patient_Information[] getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information[] Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

    }

    public static class Check_Insurance_Information {

        private String Id;

        public String getId() {
            return Id;
        }

        public void setId(String Id) {
            this.Id = Id;
        }

    }

    public static class Check_Item_Information {

        private String Id;

        public String getId() {
            return Id;
        }

        public void setId(String Id) {
            this.Id = Id;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

    }

}
