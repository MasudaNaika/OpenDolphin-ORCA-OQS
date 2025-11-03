package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_insprogetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_insprogetv2res {

    private Insprogetres insprogetres;

    public Insprogetres getInsprogetres() {
        return insprogetres;
    }

    public void setInsprogetres(Insprogetres insprogetres) {
        this.insprogetres = insprogetres;
    }

    public static class Insprogetres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private TInsuranceProvider_Information[] TInsuranceProvider_Information;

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

        public TInsuranceProvider_Information[] getTInsuranceProvider_Information() {
            return TInsuranceProvider_Information;
        }

        public void setTInsuranceProvider_Information(TInsuranceProvider_Information[] TInsuranceProvider_Information) {
            this.TInsuranceProvider_Information = TInsuranceProvider_Information;
        }

    }

    public static class TInsuranceProvider_Information {

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String InsuranceProvider_Name1;

        private String InsuranceProvider_Name2;

        private String InsuranceProvider_Name3;

        private String Insurance_Number;

        private String Insurance_Number_Name;

        private String InsuranceProvider_Address_ZipCode;

        private String InsuranceProvider_WholeAddress1;

        private String InsuranceProvider_WholeAddress2;

        private String InsuranceProvider_PhoneNumber;

        private String InsuranceProvider_Symbol;

        private String Rate_Outpatient;

        private String Rate_Inpatient;

        private String Rate_Outpatient_F;

        private String Rate_Inpatient_F;

        private String Change_Memo;

        private String Change_Date;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
        }

        public String getInsuranceProvider_Name1() {
            return InsuranceProvider_Name1;
        }

        public void setInsuranceProvider_Name1(String InsuranceProvider_Name1) {
            this.InsuranceProvider_Name1 = InsuranceProvider_Name1;
        }

        public String getInsuranceProvider_Name2() {
            return InsuranceProvider_Name2;
        }

        public void setInsuranceProvider_Name2(String InsuranceProvider_Name2) {
            this.InsuranceProvider_Name2 = InsuranceProvider_Name2;
        }

        public String getInsuranceProvider_Name3() {
            return InsuranceProvider_Name3;
        }

        public void setInsuranceProvider_Name3(String InsuranceProvider_Name3) {
            this.InsuranceProvider_Name3 = InsuranceProvider_Name3;
        }

        public String getInsurance_Number() {
            return Insurance_Number;
        }

        public void setInsurance_Number(String Insurance_Number) {
            this.Insurance_Number = Insurance_Number;
        }

        public String getInsurance_Number_Name() {
            return Insurance_Number_Name;
        }

        public void setInsurance_Number_Name(String Insurance_Number_Name) {
            this.Insurance_Number_Name = Insurance_Number_Name;
        }

        public String getInsuranceProvider_Address_ZipCode() {
            return InsuranceProvider_Address_ZipCode;
        }

        public void setInsuranceProvider_Address_ZipCode(String InsuranceProvider_Address_ZipCode) {
            this.InsuranceProvider_Address_ZipCode = InsuranceProvider_Address_ZipCode;
        }

        public String getInsuranceProvider_WholeAddress1() {
            return InsuranceProvider_WholeAddress1;
        }

        public void setInsuranceProvider_WholeAddress1(String InsuranceProvider_WholeAddress1) {
            this.InsuranceProvider_WholeAddress1 = InsuranceProvider_WholeAddress1;
        }

        public String getInsuranceProvider_WholeAddress2() {
            return InsuranceProvider_WholeAddress2;
        }

        public void setInsuranceProvider_WholeAddress2(String InsuranceProvider_WholeAddress2) {
            this.InsuranceProvider_WholeAddress2 = InsuranceProvider_WholeAddress2;
        }

        public String getInsuranceProvider_PhoneNumber() {
            return InsuranceProvider_PhoneNumber;
        }

        public void setInsuranceProvider_PhoneNumber(String InsuranceProvider_PhoneNumber) {
            this.InsuranceProvider_PhoneNumber = InsuranceProvider_PhoneNumber;
        }

        public String getInsuranceProvider_Symbol() {
            return InsuranceProvider_Symbol;
        }

        public void setInsuranceProvider_Symbol(String InsuranceProvider_Symbol) {
            this.InsuranceProvider_Symbol = InsuranceProvider_Symbol;
        }

        public String getRate_Outpatient() {
            return Rate_Outpatient;
        }

        public void setRate_Outpatient(String Rate_Outpatient) {
            this.Rate_Outpatient = Rate_Outpatient;
        }

        public String getRate_Inpatient() {
            return Rate_Inpatient;
        }

        public void setRate_Inpatient(String Rate_Inpatient) {
            this.Rate_Inpatient = Rate_Inpatient;
        }

        public String getRate_Outpatient_F() {
            return Rate_Outpatient_F;
        }

        public void setRate_Outpatient_F(String Rate_Outpatient_F) {
            this.Rate_Outpatient_F = Rate_Outpatient_F;
        }

        public String getRate_Inpatient_F() {
            return Rate_Inpatient_F;
        }

        public void setRate_Inpatient_F(String Rate_Inpatient_F) {
            this.Rate_Inpatient_F = Rate_Inpatient_F;
        }

        public String getChange_Memo() {
            return Change_Memo;
        }

        public void setChange_Memo(String Change_Memo) {
            this.Change_Memo = Change_Memo;
        }

        public String getChange_Date() {
            return Change_Date;
        }

        public void setChange_Date(String Change_Date) {
            this.Change_Date = Change_Date;
        }

    }

}
