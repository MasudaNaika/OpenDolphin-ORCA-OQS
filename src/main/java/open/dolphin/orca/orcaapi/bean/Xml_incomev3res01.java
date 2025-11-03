package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomev3res01.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomev3res01 {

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

        private String Income_Information_Overflow;

        private Income_Information[] Income_Information;

        private Unpaid_Money_Total_Information Unpaid_Money_Total_Information;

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

        public String getIncome_Information_Overflow() {
            return Income_Information_Overflow;
        }

        public void setIncome_Information_Overflow(String Income_Information_Overflow) {
            this.Income_Information_Overflow = Income_Information_Overflow;
        }

        public Income_Information[] getIncome_Information() {
            return Income_Information;
        }

        public void setIncome_Information(Income_Information[] Income_Information) {
            this.Income_Information = Income_Information;
        }

        public Unpaid_Money_Total_Information getUnpaid_Money_Total_Information() {
            return Unpaid_Money_Total_Information;
        }

        public void setUnpaid_Money_Total_Information(Unpaid_Money_Total_Information Unpaid_Money_Total_Information) {
            this.Unpaid_Money_Total_Information = Unpaid_Money_Total_Information;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Income_Information {

        private String Perform_Date;

        private String Perform_End_Date;

        private String IssuedDate;

        private String InOut;

        private String Invoice_Number;

        private String Group_Invoice_Number;

        private String Insurance_Combination_Number;

        private String Rate_Cd;

        private String Department_Code;

        private String Ac_Money;

        private String Ic_Money;

        private String Unpaid_Money;

        private String State;

        private String State_Name;

        private String Type;

        private String Type_Name;

        private String Caution;

        private String Caution_Name;

        private String Error_Code;

        private String Error_Message;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_End_Date() {
            return Perform_End_Date;
        }

        public void setPerform_End_Date(String Perform_End_Date) {
            this.Perform_End_Date = Perform_End_Date;
        }

        public String getIssuedDate() {
            return IssuedDate;
        }

        public void setIssuedDate(String IssuedDate) {
            this.IssuedDate = IssuedDate;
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

        public String getGroup_Invoice_Number() {
            return Group_Invoice_Number;
        }

        public void setGroup_Invoice_Number(String Group_Invoice_Number) {
            this.Group_Invoice_Number = Group_Invoice_Number;
        }

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getRate_Cd() {
            return Rate_Cd;
        }

        public void setRate_Cd(String Rate_Cd) {
            this.Rate_Cd = Rate_Cd;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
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

        public String getType() {
            return Type;
        }

        public void setType(String Type) {
            this.Type = Type;
        }

        public String getType_Name() {
            return Type_Name;
        }

        public void setType_Name(String Type_Name) {
            this.Type_Name = Type_Name;
        }

        public String getCaution() {
            return Caution;
        }

        public void setCaution(String Caution) {
            this.Caution = Caution;
        }

        public String getCaution_Name() {
            return Caution_Name;
        }

        public void setCaution_Name(String Caution_Name) {
            this.Caution_Name = Caution_Name;
        }

        public String getError_Code() {
            return Error_Code;
        }

        public void setError_Code(String Error_Code) {
            this.Error_Code = Error_Code;
        }

        public String getError_Message() {
            return Error_Message;
        }

        public void setError_Message(String Error_Message) {
            this.Error_Message = Error_Message;
        }

    }

    public static class Unpaid_Money_Total_Information {

        private String Unpaid_Money_Total_Admission;

        private String Overpaid_Money_Total_Admission;

        private String Unpaid_Money_Total_Outpatient;

        private String Overpaid_Money_Total_Outpatient;

        public String getUnpaid_Money_Total_Admission() {
            return Unpaid_Money_Total_Admission;
        }

        public void setUnpaid_Money_Total_Admission(String Unpaid_Money_Total_Admission) {
            this.Unpaid_Money_Total_Admission = Unpaid_Money_Total_Admission;
        }

        public String getOverpaid_Money_Total_Admission() {
            return Overpaid_Money_Total_Admission;
        }

        public void setOverpaid_Money_Total_Admission(String Overpaid_Money_Total_Admission) {
            this.Overpaid_Money_Total_Admission = Overpaid_Money_Total_Admission;
        }

        public String getUnpaid_Money_Total_Outpatient() {
            return Unpaid_Money_Total_Outpatient;
        }

        public void setUnpaid_Money_Total_Outpatient(String Unpaid_Money_Total_Outpatient) {
            this.Unpaid_Money_Total_Outpatient = Unpaid_Money_Total_Outpatient;
        }

        public String getOverpaid_Money_Total_Outpatient() {
            return Overpaid_Money_Total_Outpatient;
        }

        public void setOverpaid_Money_Total_Outpatient(String Overpaid_Money_Total_Outpatient) {
            this.Overpaid_Money_Total_Outpatient = Overpaid_Money_Total_Outpatient;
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
