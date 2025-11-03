package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_incomeinfv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_incomeinfv2res {

    private Incomeinfv2res private_objects;

    public Incomeinfv2res getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Incomeinfv2res private_objects) {
        this.private_objects = private_objects;
    }

    public static class Incomeinfv2res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private Patient_Information Patient_Information;

        private String Income_Information_Overflow;

        private Income_Information[] Income_Information;

        private Insurance_Information[] Insurance_Information;

        private String Unpaid_Money_Total;

        private String Unpaid_Money_Information_Overflow;

        private Unpaid_Money_Information[] Unpaid_Money_Information;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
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

        public Insurance_Information[] getInsurance_Information() {
            return Insurance_Information;
        }

        public void setInsurance_Information(Insurance_Information[] Insurance_Information) {
            this.Insurance_Information = Insurance_Information;
        }

        public String getUnpaid_Money_Total() {
            return Unpaid_Money_Total;
        }

        public void setUnpaid_Money_Total(String Unpaid_Money_Total) {
            this.Unpaid_Money_Total = Unpaid_Money_Total;
        }

        public String getUnpaid_Money_Information_Overflow() {
            return Unpaid_Money_Information_Overflow;
        }

        public void setUnpaid_Money_Information_Overflow(String Unpaid_Money_Information_Overflow) {
            this.Unpaid_Money_Information_Overflow = Unpaid_Money_Information_Overflow;
        }

        public Unpaid_Money_Information[] getUnpaid_Money_Information() {
            return Unpaid_Money_Information;
        }

        public void setUnpaid_Money_Information(Unpaid_Money_Information[] Unpaid_Money_Information) {
            this.Unpaid_Money_Information = Unpaid_Money_Information;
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

        private String Department_Name;

        private Cd_Information Cd_Information;

        private Ac_Point_Information Ac_Point_Information;

        private Oe_Etc_Information Oe_Etc_Information;

        private Lsi_Information Lsi_Information;

        private String Ml_Cost;

        private String Meal_Cost;

        private String Living_Cost;

        private String Oe_Meal_Cost;

        private String Oe_Meal_Smoney;

        private String Oe_Living_Cost;

        private String Oe_Living_Smoney;

        private String Room_Charge;

        private String Tax_In_Room_Charge;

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

        public String getDepartment_Name() {
            return Department_Name;
        }

        public void setDepartment_Name(String Department_Name) {
            this.Department_Name = Department_Name;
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

        public Oe_Etc_Information getOe_Etc_Information() {
            return Oe_Etc_Information;
        }

        public void setOe_Etc_Information(Oe_Etc_Information Oe_Etc_Information) {
            this.Oe_Etc_Information = Oe_Etc_Information;
        }

        public Lsi_Information getLsi_Information() {
            return Lsi_Information;
        }

        public void setLsi_Information(Lsi_Information Lsi_Information) {
            this.Lsi_Information = Lsi_Information;
        }

        public String getMl_Cost() {
            return Ml_Cost;
        }

        public void setMl_Cost(String Ml_Cost) {
            this.Ml_Cost = Ml_Cost;
        }

        public String getMeal_Cost() {
            return Meal_Cost;
        }

        public void setMeal_Cost(String Meal_Cost) {
            this.Meal_Cost = Meal_Cost;
        }

        public String getLiving_Cost() {
            return Living_Cost;
        }

        public void setLiving_Cost(String Living_Cost) {
            this.Living_Cost = Living_Cost;
        }

        public String getOe_Meal_Cost() {
            return Oe_Meal_Cost;
        }

        public void setOe_Meal_Cost(String Oe_Meal_Cost) {
            this.Oe_Meal_Cost = Oe_Meal_Cost;
        }

        public String getOe_Meal_Smoney() {
            return Oe_Meal_Smoney;
        }

        public void setOe_Meal_Smoney(String Oe_Meal_Smoney) {
            this.Oe_Meal_Smoney = Oe_Meal_Smoney;
        }

        public String getOe_Living_Cost() {
            return Oe_Living_Cost;
        }

        public void setOe_Living_Cost(String Oe_Living_Cost) {
            this.Oe_Living_Cost = Oe_Living_Cost;
        }

        public String getOe_Living_Smoney() {
            return Oe_Living_Smoney;
        }

        public void setOe_Living_Smoney(String Oe_Living_Smoney) {
            this.Oe_Living_Smoney = Oe_Living_Smoney;
        }

        public String getRoom_Charge() {
            return Room_Charge;
        }

        public void setRoom_Charge(String Room_Charge) {
            this.Room_Charge = Room_Charge;
        }

        public String getTax_In_Room_Charge() {
            return Tax_In_Room_Charge;
        }

        public void setTax_In_Room_Charge(String Tax_In_Room_Charge) {
            this.Tax_In_Room_Charge = Tax_In_Room_Charge;
        }

    }

    public static class Insurance_Information {

        private String Insurance_Combination_Number;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        /**
         * 枝番
         */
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

    public static class Unpaid_Money_Information {

        private String Perform_Date;

        private String InOut;

        private String Invoice_Number;

        private String Unpaid_Money;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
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

        public String getUnpaid_Money() {
            return Unpaid_Money;
        }

        public void setUnpaid_Money(String Unpaid_Money) {
            this.Unpaid_Money = Unpaid_Money;
        }

    }

    public static class Cd_Information {

        private String Ac_Money;

        private String Tax_In_Ac_Money;

        private String Ic_Money;

        private String Ai_Money;

        private String Oe_Money;

        private String Dg_Smoney;

        private String Om_Smoney;

        private String Pi_Smoney;

        private String Ml_Smoney;

        private String Meal_Smoney;

        private String Living_Smoney;

        private String Lsi_Total_Money_In_Ai_Money;

        private String Lsi_Total_Money;

        private String Dis_Money;

        private String Ad_Money1;

        private String Ad_Money2;

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getTax_In_Ac_Money() {
            return Tax_In_Ac_Money;
        }

        public void setTax_In_Ac_Money(String Tax_In_Ac_Money) {
            this.Tax_In_Ac_Money = Tax_In_Ac_Money;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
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

        public String getDg_Smoney() {
            return Dg_Smoney;
        }

        public void setDg_Smoney(String Dg_Smoney) {
            this.Dg_Smoney = Dg_Smoney;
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

        public String getMeal_Smoney() {
            return Meal_Smoney;
        }

        public void setMeal_Smoney(String Meal_Smoney) {
            this.Meal_Smoney = Meal_Smoney;
        }

        public String getLiving_Smoney() {
            return Living_Smoney;
        }

        public void setLiving_Smoney(String Living_Smoney) {
            this.Living_Smoney = Living_Smoney;
        }

        public String getLsi_Total_Money_In_Ai_Money() {
            return Lsi_Total_Money_In_Ai_Money;
        }

        public void setLsi_Total_Money_In_Ai_Money(String Lsi_Total_Money_In_Ai_Money) {
            this.Lsi_Total_Money_In_Ai_Money = Lsi_Total_Money_In_Ai_Money;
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

    }

    public static class Ac_Point_Information {

        private String Ac_Ttl_Point;

        private String Me_Ttl_Money;

        private String Tax_In_Me_Ttl_Money;

        private Ac_Point_Detail[] Ac_Point_Detail;

        public String getAc_Ttl_Point() {
            return Ac_Ttl_Point;
        }

        public void setAc_Ttl_Point(String Ac_Ttl_Point) {
            this.Ac_Ttl_Point = Ac_Ttl_Point;
        }

        public String getMe_Ttl_Money() {
            return Me_Ttl_Money;
        }

        public void setMe_Ttl_Money(String Me_Ttl_Money) {
            this.Me_Ttl_Money = Me_Ttl_Money;
        }

        public String getTax_In_Me_Ttl_Money() {
            return Tax_In_Me_Ttl_Money;
        }

        public void setTax_In_Me_Ttl_Money(String Tax_In_Me_Ttl_Money) {
            this.Tax_In_Me_Ttl_Money = Tax_In_Me_Ttl_Money;
        }

        public Ac_Point_Detail[] getAc_Point_Detail() {
            return Ac_Point_Detail;
        }

        public void setAc_Point_Detail(Ac_Point_Detail[] Ac_Point_Detail) {
            this.Ac_Point_Detail = Ac_Point_Detail;
        }

    }

    public static class Oe_Etc_Information {

        private String Oe_Etc_Ttl_Money_Non_Taxable;

        private String Oe_Etc_Ttl_Money_Taxable;

        private String Tax_In_Oe_Etc_Ttl_Money_Taxable;

        private Oe_Etc_Detail[] Oe_Etc_Detail;

        public String getOe_Etc_Ttl_Money_Non_Taxable() {
            return Oe_Etc_Ttl_Money_Non_Taxable;
        }

        public void setOe_Etc_Ttl_Money_Non_Taxable(String Oe_Etc_Ttl_Money_Non_Taxable) {
            this.Oe_Etc_Ttl_Money_Non_Taxable = Oe_Etc_Ttl_Money_Non_Taxable;
        }

        public String getOe_Etc_Ttl_Money_Taxable() {
            return Oe_Etc_Ttl_Money_Taxable;
        }

        public void setOe_Etc_Ttl_Money_Taxable(String Oe_Etc_Ttl_Money_Taxable) {
            this.Oe_Etc_Ttl_Money_Taxable = Oe_Etc_Ttl_Money_Taxable;
        }

        public String getTax_In_Oe_Etc_Ttl_Money_Taxable() {
            return Tax_In_Oe_Etc_Ttl_Money_Taxable;
        }

        public void setTax_In_Oe_Etc_Ttl_Money_Taxable(String Tax_In_Oe_Etc_Ttl_Money_Taxable) {
            this.Tax_In_Oe_Etc_Ttl_Money_Taxable = Tax_In_Oe_Etc_Ttl_Money_Taxable;
        }

        public Oe_Etc_Detail[] getOe_Etc_Detail() {
            return Oe_Etc_Detail;
        }

        public void setOe_Etc_Detail(Oe_Etc_Detail[] Oe_Etc_Detail) {
            this.Oe_Etc_Detail = Oe_Etc_Detail;
        }

    }

    public static class Lsi_Information {

        private String Lsi_Fv_Money;

        private String Lsi_Sv_Money;

        private String Lsi_Mm_Money;

        private String Lsi_Other_Money;

        public String getLsi_Fv_Money() {
            return Lsi_Fv_Money;
        }

        public void setLsi_Fv_Money(String Lsi_Fv_Money) {
            this.Lsi_Fv_Money = Lsi_Fv_Money;
        }

        public String getLsi_Sv_Money() {
            return Lsi_Sv_Money;
        }

        public void setLsi_Sv_Money(String Lsi_Sv_Money) {
            this.Lsi_Sv_Money = Lsi_Sv_Money;
        }

        public String getLsi_Mm_Money() {
            return Lsi_Mm_Money;
        }

        public void setLsi_Mm_Money(String Lsi_Mm_Money) {
            this.Lsi_Mm_Money = Lsi_Mm_Money;
        }

        public String getLsi_Other_Money() {
            return Lsi_Other_Money;
        }

        public void setLsi_Other_Money(String Lsi_Other_Money) {
            this.Lsi_Other_Money = Lsi_Other_Money;
        }

    }

    public static class Ac_Point_Detail {

        private String AC_Point_Code;

        private String AC_Point_Name;

        private String AC_Point;

        private String Me_Money;

        public String getAC_Point_Code() {
            return AC_Point_Code;
        }

        public void setAC_Point_Code(String AC_Point_Code) {
            this.AC_Point_Code = AC_Point_Code;
        }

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

        public String getMe_Money() {
            return Me_Money;
        }

        public void setMe_Money(String Me_Money) {
            this.Me_Money = Me_Money;
        }

    }

    public static class Oe_Etc_Detail {

        private String Oe_Etc_Number;

        private String Oe_Etc_Name;

        private String Oe_Etc_Money_Non_Taxable;

        private String Oe_Etc_Money_Taxable;

        public String getOe_Etc_Number() {
            return Oe_Etc_Number;
        }

        public void setOe_Etc_Number(String Oe_Etc_Number) {
            this.Oe_Etc_Number = Oe_Etc_Number;
        }

        public String getOe_Etc_Name() {
            return Oe_Etc_Name;
        }

        public void setOe_Etc_Name(String Oe_Etc_Name) {
            this.Oe_Etc_Name = Oe_Etc_Name;
        }

        public String getOe_Etc_Money_Non_Taxable() {
            return Oe_Etc_Money_Non_Taxable;
        }

        public void setOe_Etc_Money_Non_Taxable(String Oe_Etc_Money_Non_Taxable) {
            this.Oe_Etc_Money_Non_Taxable = Oe_Etc_Money_Non_Taxable;
        }

        public String getOe_Etc_Money_Taxable() {
            return Oe_Etc_Money_Taxable;
        }

        public void setOe_Etc_Money_Taxable(String Oe_Etc_Money_Taxable) {
            this.Oe_Etc_Money_Taxable = Oe_Etc_Money_Taxable;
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

}
