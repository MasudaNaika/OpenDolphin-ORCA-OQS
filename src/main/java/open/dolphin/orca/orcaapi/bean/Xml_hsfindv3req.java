package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsfindv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsfindv3req {

    private Hsfindv3req hsfindv3req;

    public Hsfindv3req getHsfindv3req() {
        return hsfindv3req;
    }

    public void setHsfindv3req(Hsfindv3req hsfindv3req) {
        this.hsfindv3req = hsfindv3req;
    }

    public static class Hsfindv3req {

        private String Request_Number;

        private String Base_Date;

        private Selection Selection;

        private Patient_Information Patient_Information;

        private Sort_Key[] Sort_Key;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Selection getSelection() {
            return Selection;
        }

        public void setSelection(Selection Selection) {
            this.Selection = Selection;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Sort_Key[] getSort_Key() {
            return Sort_Key;
        }

        public void setSort_Key(Sort_Key[] Sort_Key) {
            this.Sort_Key = Sort_Key;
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

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private BirthDate BirthDate;

        private String WholeAddress;

        private Admission_Date Admission_Date;

        private Discharge_Date Discharge_Date;

        private String Department_Code;

        private String Ward_Number;

        private String State;

        private String Billing_State;

        private String Reccurning_Billing_Month;

        private String Reccurning_Billing_Period;

        private String Discharge_Reason;

        private String Death_Class;

        private String TestPatient_Class;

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

        public BirthDate getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(BirthDate BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getWholeAddress() {
            return WholeAddress;
        }

        public void setWholeAddress(String WholeAddress) {
            this.WholeAddress = WholeAddress;
        }

        public Admission_Date getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(Admission_Date Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public Discharge_Date getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(Discharge_Date Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getWard_Number() {
            return Ward_Number;
        }

        public void setWard_Number(String Ward_Number) {
            this.Ward_Number = Ward_Number;
        }

        public String getState() {
            return State;
        }

        public void setState(String State) {
            this.State = State;
        }

        public String getBilling_State() {
            return Billing_State;
        }

        public void setBilling_State(String Billing_State) {
            this.Billing_State = Billing_State;
        }

        public String getReccurning_Billing_Month() {
            return Reccurning_Billing_Month;
        }

        public void setReccurning_Billing_Month(String Reccurning_Billing_Month) {
            this.Reccurning_Billing_Month = Reccurning_Billing_Month;
        }

        public String getReccurning_Billing_Period() {
            return Reccurning_Billing_Period;
        }

        public void setReccurning_Billing_Period(String Reccurning_Billing_Period) {
            this.Reccurning_Billing_Period = Reccurning_Billing_Period;
        }

        public String getDischarge_Reason() {
            return Discharge_Reason;
        }

        public void setDischarge_Reason(String Discharge_Reason) {
            this.Discharge_Reason = Discharge_Reason;
        }

        public String getDeath_Class() {
            return Death_Class;
        }

        public void setDeath_Class(String Death_Class) {
            this.Death_Class = Death_Class;
        }

        public String getTestPatient_Class() {
            return TestPatient_Class;
        }

        public void setTestPatient_Class(String TestPatient_Class) {
            this.TestPatient_Class = TestPatient_Class;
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

    public static class BirthDate {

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

    public static class Admission_Date {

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

    public static class Discharge_Date {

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

}
