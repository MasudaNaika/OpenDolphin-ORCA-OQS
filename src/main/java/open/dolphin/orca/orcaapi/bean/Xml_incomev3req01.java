package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomev3req01.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomev3req01 {

    private Incomev3req incomev3req;

    public Incomev3req getIncomev3req() {
        return incomev3req;
    }

    public void setIncomev3req(Incomev3req incomev3req) {
        this.incomev3req = incomev3req;
    }

    public static class Incomev3req {

        private String Request_Number;

        private String Request_Mode;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Patient_ID;

        private String Information_Class;

        private String Perform_Month;

        private String Start_Day;

        private String End_Day;

        private String Start_Date;

        private String End_Date;

        private String Start_Month;

        private String End_Month;

        private Sort_Key Sort_Key;

        private Selection Selection;

        private Income_Information[] Income_Information;

        private String InOut;

        private String Invoice_Number;

        private String Ic_Class;

        private String History_Number;

        private String Processing_Date;

        private String Processing_Time;

        private String Ad_Money1;

        private String Ad_Money2;

        private String Ic_Money;

        private String Ic_Code;

        private String Force_Ic;

        private String Print_Mode;

        private Print_Information Print_Information;

        private Print_Order_Information Print_Order_Information;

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

        public String getInformation_Class() {
            return Information_Class;
        }

        public void setInformation_Class(String Information_Class) {
            this.Information_Class = Information_Class;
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

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getEnd_Date() {
            return End_Date;
        }

        public void setEnd_Date(String End_Date) {
            this.End_Date = End_Date;
        }

        public String getStart_Month() {
            return Start_Month;
        }

        public void setStart_Month(String Start_Month) {
            this.Start_Month = Start_Month;
        }

        public String getEnd_Month() {
            return End_Month;
        }

        public void setEnd_Month(String End_Month) {
            this.End_Month = End_Month;
        }

        public Sort_Key getSort_Key() {
            return Sort_Key;
        }

        public void setSort_Key(Sort_Key Sort_Key) {
            this.Sort_Key = Sort_Key;
        }

        public Selection getSelection() {
            return Selection;
        }

        public void setSelection(Selection Selection) {
            this.Selection = Selection;
        }

        public Income_Information[] getIncome_Information() {
            return Income_Information;
        }

        public void setIncome_Information(Income_Information[] Income_Information) {
            this.Income_Information = Income_Information;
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

        public String getIc_Class() {
            return Ic_Class;
        }

        public void setIc_Class(String Ic_Class) {
            this.Ic_Class = Ic_Class;
        }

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

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
        }

        public String getIc_Code() {
            return Ic_Code;
        }

        public void setIc_Code(String Ic_Code) {
            this.Ic_Code = Ic_Code;
        }

        public String getForce_Ic() {
            return Force_Ic;
        }

        public void setForce_Ic(String Force_Ic) {
            this.Force_Ic = Force_Ic;
        }

        public String getPrint_Mode() {
            return Print_Mode;
        }

        public void setPrint_Mode(String Print_Mode) {
            this.Print_Mode = Print_Mode;
        }

        public Print_Information getPrint_Information() {
            return Print_Information;
        }

        public void setPrint_Information(Print_Information Print_Information) {
            this.Print_Information = Print_Information;
        }

        public Print_Order_Information getPrint_Order_Information() {
            return Print_Order_Information;
        }

        public void setPrint_Order_Information(Print_Order_Information Print_Order_Information) {
            this.Print_Order_Information = Print_Order_Information;
        }

    }

    public static class Sort_Key {

        private String Key_Class;

        private String Order_Class;

        public String getKey_Class() {
            return Key_Class;
        }

        public void setKey_Class(String Key_Class) {
            this.Key_Class = Key_Class;
        }

        public String getOrder_Class() {
            return Order_Class;
        }

        public void setOrder_Class(String Order_Class) {
            this.Order_Class = Order_Class;
        }

    }

    public static class Selection {

        private String First;

        private String Last;

        public String getFirst() {
            return First;
        }

        public void setFirst(String First) {
            this.First = First;
        }

        public String getLast() {
            return Last;
        }

        public void setLast(String Last) {
            this.Last = Last;
        }

    }

    public static class Income_Information {

        private String InOut;

        private String Invoice_Number;

        private String Ic_Class;

        private String Processing_Date;

        private String Processing_Time;

        private String Ic_Code;

        private String Ic_Money;

        private String Force_Ic;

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

        public String getIc_Class() {
            return Ic_Class;
        }

        public void setIc_Class(String Ic_Class) {
            this.Ic_Class = Ic_Class;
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

        public String getIc_Code() {
            return Ic_Code;
        }

        public void setIc_Code(String Ic_Code) {
            this.Ic_Code = Ic_Code;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
        }

        public String getForce_Ic() {
            return Force_Ic;
        }

        public void setForce_Ic(String Force_Ic) {
            this.Force_Ic = Force_Ic;
        }

    }

    public static class Print_Information {

        private String Print_Invoice_Receipt_Class;

        private String Print_Statement_Class;

        public String getPrint_Invoice_Receipt_Class() {
            return Print_Invoice_Receipt_Class;
        }

        public void setPrint_Invoice_Receipt_Class(String Print_Invoice_Receipt_Class) {
            this.Print_Invoice_Receipt_Class = Print_Invoice_Receipt_Class;
        }

        public String getPrint_Statement_Class() {
            return Print_Statement_Class;
        }

        public void setPrint_Statement_Class(String Print_Statement_Class) {
            this.Print_Statement_Class = Print_Statement_Class;
        }

    }

    public static class Print_Order_Information {

        private String Order_Invoice_Receipt_Class;

        public String getOrder_Invoice_Receipt_Class() {
            return Order_Invoice_Receipt_Class;
        }

        public void setOrder_Invoice_Receipt_Class(String Order_Invoice_Receipt_Class) {
            this.Order_Invoice_Receipt_Class = Order_Invoice_Receipt_Class;
        }

    }

}
