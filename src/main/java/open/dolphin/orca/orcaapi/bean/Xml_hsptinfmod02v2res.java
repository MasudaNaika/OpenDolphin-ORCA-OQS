package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsptinfmod02v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_hsptinfmod02v2res {

    private Hsptinfmod02v2res private_objects;

    public Hsptinfmod02v2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsptinfmod02v2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsptinfmod02v2res {

        private String Information_Date;

        private String Information_Time;

        private Api_Results[] Api_Results;

        private Request_Number Request_Number;

        private String Start_Date;

        private String End_Date;

        private String Unbilled_Period_Start_Date;

        private String Unbilled_Period_End_Date;

        private Patient_Information Patient_Information;

        private String History_Number;

        private String Admission_Date;

        private Acsimulate_Information[] Acsimulate_Information;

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

        public Api_Results[] getApi_Results() {
            return Api_Results;
        }

        public void setApi_Results(Api_Results[] Api_Results) {
            this.Api_Results = Api_Results;
        }

        public Request_Number getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(Request_Number Request_Number) {
            this.Request_Number = Request_Number;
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

        public String getUnbilled_Period_Start_Date() {
            return Unbilled_Period_Start_Date;
        }

        public void setUnbilled_Period_Start_Date(String Unbilled_Period_Start_Date) {
            this.Unbilled_Period_Start_Date = Unbilled_Period_Start_Date;
        }

        public String getUnbilled_Period_End_Date() {
            return Unbilled_Period_End_Date;
        }

        public void setUnbilled_Period_End_Date(String Unbilled_Period_End_Date) {
            this.Unbilled_Period_End_Date = Unbilled_Period_End_Date;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public String getHistory_Number() {
            return History_Number;
        }

        public void setHistory_Number(String History_Number) {
            this.History_Number = History_Number;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public Acsimulate_Information[] getAcsimulate_Information() {
            return Acsimulate_Information;
        }

        public void setAcsimulate_Information(Acsimulate_Information[] Acsimulate_Information) {
            this.Acsimulate_Information = Acsimulate_Information;
        }

    }

    public static class Api_Results {

        private String Api_Result;

        private String Api_Result_Message;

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

    }

    public static class Request_Number {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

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

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(String BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

    }

    public static class Acsimulate_Information {

        private Information_Class Information_Class;

        private String Perform_Month;

        private String Invoice_Number;

        private String Department_Code;

        private String Department_Name;

        private HealthInsurance_Information HealthInsurance_Information;

        private Cd_Information Cd_Information;

        private Ac_Point_Information Ac_Point_Information;

        private String Ml_Cost;

        public Information_Class getInformation_Class() {
            return Information_Class;
        }

        public void setInformation_Class(Information_Class Information_Class) {
            this.Information_Class = Information_Class;
        }

        public String getPerform_Month() {
            return Perform_Month;
        }

        public void setPerform_Month(String Perform_Month) {
            this.Perform_Month = Perform_Month;
        }

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Name() {
            return Department_Name;
        }

        public void setDepartment_Name(String Department_Name) {
            this.Department_Name = Department_Name;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Cd_Information getCd_Information() {
            return Cd_Information;
        }

        public void setCd_Information(Cd_Information Cd_Information) {
            this.Cd_Information = Cd_Information;
        }

        public Ac_Point_Information getAc_Point_Information() {
            return Ac_Point_Information;
        }

        public void setAc_Point_Information(Ac_Point_Information Ac_Point_Information) {
            this.Ac_Point_Information = Ac_Point_Information;
        }

        public String getMl_Cost() {
            return Ml_Cost;
        }

        public void setMl_Cost(String Ml_Cost) {
            this.Ml_Cost = Ml_Cost;
        }

    }

    public static class Information_Class {

        private String Label;

        private String Data;

        private String Name;

        public String getLabel() {
            return Label;
        }

        public void setLabel(String Label) {
            this.Label = Label;
        }

        public String getData() {
            return Data;
        }

        public void setData(String Data) {
            this.Data = Data;
        }

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private PublicInsurance_Information[] PublicInsurance_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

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

        public String getHealthInsuredPerson_Symbol() {
            return HealthInsuredPerson_Symbol;
        }

        public void setHealthInsuredPerson_Symbol(String HealthInsuredPerson_Symbol) {
            this.HealthInsuredPerson_Symbol = HealthInsuredPerson_Symbol;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

        public String getHealthInsuredPerson_Branch_Number() {
            return HealthInsuredPerson_Branch_Number;
        }

        public void setHealthInsuredPerson_Branch_Number(String HealthInsuredPerson_Branch_Number) {
            this.HealthInsuredPerson_Branch_Number = HealthInsuredPerson_Branch_Number;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Cd_Information {

        private String Ac_Money;

        private String Ai_Money;

        private String Oe_Money;

        private String Om_Smoney;

        private String Pi_Smoney;

        private String Ml_Smoney;

        private String Lsi_Total_Money;

        private String Dis_Money;

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getAi_Money() {
            return Ai_Money;
        }

        public void setAi_Money(String Ai_Money) {
            this.Ai_Money = Ai_Money;
        }

        public String getOe_Money() {
            return Oe_Money;
        }

        public void setOe_Money(String Oe_Money) {
            this.Oe_Money = Oe_Money;
        }

        public String getOm_Smoney() {
            return Om_Smoney;
        }

        public void setOm_Smoney(String Om_Smoney) {
            this.Om_Smoney = Om_Smoney;
        }

        public String getPi_Smoney() {
            return Pi_Smoney;
        }

        public void setPi_Smoney(String Pi_Smoney) {
            this.Pi_Smoney = Pi_Smoney;
        }

        public String getMl_Smoney() {
            return Ml_Smoney;
        }

        public void setMl_Smoney(String Ml_Smoney) {
            this.Ml_Smoney = Ml_Smoney;
        }

        public String getLsi_Total_Money() {
            return Lsi_Total_Money;
        }

        public void setLsi_Total_Money(String Lsi_Total_Money) {
            this.Lsi_Total_Money = Lsi_Total_Money;
        }

        public String getDis_Money() {
            return Dis_Money;
        }

        public void setDis_Money(String Dis_Money) {
            this.Dis_Money = Dis_Money;
        }

    }

    public static class Ac_Point_Information {

        private String Ac_Ttl_Point;

        private Ac_Point_Detail[] Ac_Point_Detail;

        public String getAc_Ttl_Point() {
            return Ac_Ttl_Point;
        }

        public void setAc_Ttl_Point(String Ac_Ttl_Point) {
            this.Ac_Ttl_Point = Ac_Ttl_Point;
        }

        public Ac_Point_Detail[] getAc_Point_Detail() {
            return Ac_Point_Detail;
        }

        public void setAc_Point_Detail(Ac_Point_Detail[] Ac_Point_Detail) {
            this.Ac_Point_Detail = Ac_Point_Detail;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        public String getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String getPublicInsurance_Name() {
            return PublicInsurance_Name;
        }

        public void setPublicInsurance_Name(String PublicInsurance_Name) {
            this.PublicInsurance_Name = PublicInsurance_Name;
        }

        public String getPublicInsurer_Number() {
            return PublicInsurer_Number;
        }

        public void setPublicInsurer_Number(String PublicInsurer_Number) {
            this.PublicInsurer_Number = PublicInsurer_Number;
        }

        public String getPublicInsuredPerson_Number() {
            return PublicInsuredPerson_Number;
        }

        public void setPublicInsuredPerson_Number(String PublicInsuredPerson_Number) {
            this.PublicInsuredPerson_Number = PublicInsuredPerson_Number;
        }

    }

    public static class Ac_Point_Detail {

        private String AC_Point_Name;

        private String AC_Point;

        public String getAC_Point_Name() {
            return AC_Point_Name;
        }

        public void setAC_Point_Name(String AC_Point_Name) {
            this.AC_Point_Name = AC_Point_Name;
        }

        public String getAC_Point() {
            return AC_Point;
        }

        public void setAC_Point(String AC_Point) {
            this.AC_Point = AC_Point;
        }

    }

}
