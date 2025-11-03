package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomev3res03.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomev3res03 {

    private Incomev3res incomev3res;

    public Incomev3res getIncomev3res() {
        return incomev3res;
    }

    public void setIncomev3res(Incomev3res incomev3res) {
        this.incomev3res = incomev3res;
    }

    public static class Incomev3res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Request_Number;

        private String Request_Mode;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        private String InOut;

        private String Invoice_Number;

        private String Ac_Money;

        private String Ic_Money;

        private String Unpaid_Money;

        private String State;

        private String State_Name;

        private Income_History[] Income_History;

        private Data_Id_Information Data_Id_Information;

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

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getRequest_Mode() {
            return Request_Mode;
        }

        public void setRequest_Mode(String Request_Mode) {
            this.Request_Mode = Request_Mode;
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

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
        }

        public String getUnpaid_Money() {
            return Unpaid_Money;
        }

        public void setUnpaid_Money(String Unpaid_Money) {
            this.Unpaid_Money = Unpaid_Money;
        }

        public String getState() {
            return State;
        }

        public void setState(String State) {
            this.State = State;
        }

        public String getState_Name() {
            return State_Name;
        }

        public void setState_Name(String State_Name) {
            this.State_Name = State_Name;
        }

        public Income_History[] getIncome_History() {
            return Income_History;
        }

        public void setIncome_History(Income_History[] Income_History) {
            this.Income_History = Income_History;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Income_History {

        private String History_Number;

        private String Processing_Date;

        private String Processing_Time;

        private String Ad_Money1;

        private String Ad_Money2;

        private String Ac_Money;

        private String Ic_Money;

        private String State;

        private String State_Name;

        private String Ic_Code;

        private String Ic_Code_Name;

        public String getHistory_Number() {
            return History_Number;
        }

        public void setHistory_Number(String History_Number) {
            this.History_Number = History_Number;
        }

        public String getProcessing_Date() {
            return Processing_Date;
        }

        public void setProcessing_Date(String Processing_Date) {
            this.Processing_Date = Processing_Date;
        }

        public String getProcessing_Time() {
            return Processing_Time;
        }

        public void setProcessing_Time(String Processing_Time) {
            this.Processing_Time = Processing_Time;
        }

        public String getAd_Money1() {
            return Ad_Money1;
        }

        public void setAd_Money1(String Ad_Money1) {
            this.Ad_Money1 = Ad_Money1;
        }

        public String getAd_Money2() {
            return Ad_Money2;
        }

        public void setAd_Money2(String Ad_Money2) {
            this.Ad_Money2 = Ad_Money2;
        }

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
        }

        public String getState() {
            return State;
        }

        public void setState(String State) {
            this.State = State;
        }

        public String getState_Name() {
            return State_Name;
        }

        public void setState_Name(String State_Name) {
            this.State_Name = State_Name;
        }

        public String getIc_Code() {
            return Ic_Code;
        }

        public void setIc_Code(String Ic_Code) {
            this.Ic_Code = Ic_Code;
        }

        public String getIc_Code_Name() {
            return Ic_Code_Name;
        }

        public void setIc_Code_Name(String Ic_Code_Name) {
            this.Ic_Code_Name = Ic_Code_Name;
        }

    }

    public static class Data_Id_Information {

        private String Data_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

    }

}
