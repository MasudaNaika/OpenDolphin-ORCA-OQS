package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv2res {

    private Patientmodres patientmodres;

    public Patientmodres getPatientmodres() {
        return patientmodres;
    }

    public void setPatientmodres(Patientmodres patientmodres) {
        this.patientmodres = patientmodres;
    }

    public static class Patientmodres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Api_Warning_Message1;

        private String Api_Warning_Message2;

        private String Api_Warning_Message3;

        private String Api_Warning_Message4;

        private String Api_Warning_Message5;

        private String Reskey;

        private Patient_Information Patient_Information;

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

        public String getApi_Warning_Message1() {
            return Api_Warning_Message1;
        }

        public void setApi_Warning_Message1(String Api_Warning_Message1) {
            this.Api_Warning_Message1 = Api_Warning_Message1;
        }

        public String getApi_Warning_Message2() {
            return Api_Warning_Message2;
        }

        public void setApi_Warning_Message2(String Api_Warning_Message2) {
            this.Api_Warning_Message2 = Api_Warning_Message2;
        }

        public String getApi_Warning_Message3() {
            return Api_Warning_Message3;
        }

        public void setApi_Warning_Message3(String Api_Warning_Message3) {
            this.Api_Warning_Message3 = Api_Warning_Message3;
        }

        public String getApi_Warning_Message4() {
            return Api_Warning_Message4;
        }

        public void setApi_Warning_Message4(String Api_Warning_Message4) {
            this.Api_Warning_Message4 = Api_Warning_Message4;
        }

        public String getApi_Warning_Message5() {
            return Api_Warning_Message5;
        }

        public void setApi_Warning_Message5(String Api_Warning_Message5) {
            this.Api_Warning_Message5 = Api_Warning_Message5;
        }

        public String getReskey() {
            return Reskey;
        }

        public void setReskey(String Reskey) {
            this.Reskey = Reskey;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private String HouseHolder_WholeName;

        private String Relationship;

        private String Occupation;

        private String CellularNumber;

        private String FaxNumber;

        private String EmailAddress;

        private Home_Address_Information Home_Address_Information;

        private WorkPlace_Information WorkPlace_Information;

        private String Contraindication1;

        private String Contraindication2;

        private String Allergy1;

        private String Allergy2;

        private String Infection1;

        private String Infection2;

        private String Comment1;

        private String Comment2;

        private HealthInsurance_Information[] HealthInsurance_Information;

        /**
         * 患者個別情報
         */
        private Personally_Information Personally_Information;

        /**
         * 支払情報
         */
        private Payment_Information Payment_Information;

        /**
         * 状態情報
         */
        private Condition_Information Condition_Information;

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

        public String getHouseHolder_WholeName() {
            return HouseHolder_WholeName;
        }

        public void setHouseHolder_WholeName(String HouseHolder_WholeName) {
            this.HouseHolder_WholeName = HouseHolder_WholeName;
        }

        public String getRelationship() {
            return Relationship;
        }

        public void setRelationship(String Relationship) {
            this.Relationship = Relationship;
        }

        public String getOccupation() {
            return Occupation;
        }

        public void setOccupation(String Occupation) {
            this.Occupation = Occupation;
        }

        public String getCellularNumber() {
            return CellularNumber;
        }

        public void setCellularNumber(String CellularNumber) {
            this.CellularNumber = CellularNumber;
        }

        public String getFaxNumber() {
            return FaxNumber;
        }

        public void setFaxNumber(String FaxNumber) {
            this.FaxNumber = FaxNumber;
        }

        public String getEmailAddress() {
            return EmailAddress;
        }

        public void setEmailAddress(String EmailAddress) {
            this.EmailAddress = EmailAddress;
        }

        public Home_Address_Information getHome_Address_Information() {
            return Home_Address_Information;
        }

        public void setHome_Address_Information(Home_Address_Information Home_Address_Information) {
            this.Home_Address_Information = Home_Address_Information;
        }

        public WorkPlace_Information getWorkPlace_Information() {
            return WorkPlace_Information;
        }

        public void setWorkPlace_Information(WorkPlace_Information WorkPlace_Information) {
            this.WorkPlace_Information = WorkPlace_Information;
        }

        public String getContraindication1() {
            return Contraindication1;
        }

        public void setContraindication1(String Contraindication1) {
            this.Contraindication1 = Contraindication1;
        }

        public String getContraindication2() {
            return Contraindication2;
        }

        public void setContraindication2(String Contraindication2) {
            this.Contraindication2 = Contraindication2;
        }

        public String getAllergy1() {
            return Allergy1;
        }

        public void setAllergy1(String Allergy1) {
            this.Allergy1 = Allergy1;
        }

        public String getAllergy2() {
            return Allergy2;
        }

        public void setAllergy2(String Allergy2) {
            this.Allergy2 = Allergy2;
        }

        public String getInfection1() {
            return Infection1;
        }

        public void setInfection1(String Infection1) {
            this.Infection1 = Infection1;
        }

        public String getInfection2() {
            return Infection2;
        }

        public void setInfection2(String Infection2) {
            this.Infection2 = Infection2;
        }

        public String getComment1() {
            return Comment1;
        }

        public void setComment1(String Comment1) {
            this.Comment1 = Comment1;
        }

        public String getComment2() {
            return Comment2;
        }

        public void setComment2(String Comment2) {
            this.Comment2 = Comment2;
        }

        public HealthInsurance_Information[] getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information[] HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Personally_Information getPersonally_Information() {
            return Personally_Information;
        }

        public void setPersonally_Information(Personally_Information Personally_Information) {
            this.Personally_Information = Personally_Information;
        }

        public Payment_Information getPayment_Information() {
            return Payment_Information;
        }

        public void setPayment_Information(Payment_Information Payment_Information) {
            this.Payment_Information = Payment_Information;
        }

        public Condition_Information getCondition_Information() {
            return Condition_Information;
        }

        public void setCondition_Information(Condition_Information Condition_Information) {
            this.Condition_Information = Condition_Information;
        }

    }

    public static class Home_Address_Information {

        private String Address_ZipCode;

        private String WholeAddress1;

        private String WholeAddress2;

        private String PhoneNumber1;

        private String PhoneNumber2;

        public String getAddress_ZipCode() {
            return Address_ZipCode;
        }

        public void setAddress_ZipCode(String Address_ZipCode) {
            this.Address_ZipCode = Address_ZipCode;
        }

        public String getWholeAddress1() {
            return WholeAddress1;
        }

        public void setWholeAddress1(String WholeAddress1) {
            this.WholeAddress1 = WholeAddress1;
        }

        public String getWholeAddress2() {
            return WholeAddress2;
        }

        public void setWholeAddress2(String WholeAddress2) {
            this.WholeAddress2 = WholeAddress2;
        }

        public String getPhoneNumber1() {
            return PhoneNumber1;
        }

        public void setPhoneNumber1(String PhoneNumber1) {
            this.PhoneNumber1 = PhoneNumber1;
        }

        public String getPhoneNumber2() {
            return PhoneNumber2;
        }

        public void setPhoneNumber2(String PhoneNumber2) {
            this.PhoneNumber2 = PhoneNumber2;
        }

    }

    public static class WorkPlace_Information {

        private String WholeName;

        private String Address_ZipCode;

        private String WholeAddress1;

        private String WholeAddress2;

        private String PhoneNumber;

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getAddress_ZipCode() {
            return Address_ZipCode;
        }

        public void setAddress_ZipCode(String Address_ZipCode) {
            this.Address_ZipCode = Address_ZipCode;
        }

        public String getWholeAddress1() {
            return WholeAddress1;
        }

        public void setWholeAddress1(String WholeAddress1) {
            this.WholeAddress1 = WholeAddress1;
        }

        public String getWholeAddress2() {
            return WholeAddress2;
        }

        public void setWholeAddress2(String WholeAddress2) {
            this.WholeAddress2 = WholeAddress2;
        }

        public String getPhoneNumber() {
            return PhoneNumber;
        }

        public void setPhoneNumber(String PhoneNumber) {
            this.PhoneNumber = PhoneNumber;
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

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private String Certificate_GetDate;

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

        public String getHealthInsuredPerson_Continuation() {
            return HealthInsuredPerson_Continuation;
        }

        public void setHealthInsuredPerson_Continuation(String HealthInsuredPerson_Continuation) {
            this.HealthInsuredPerson_Continuation = HealthInsuredPerson_Continuation;
        }

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

        public String getHealthInsuredPerson_WholeName() {
            return HealthInsuredPerson_WholeName;
        }

        public void setHealthInsuredPerson_WholeName(String HealthInsuredPerson_WholeName) {
            this.HealthInsuredPerson_WholeName = HealthInsuredPerson_WholeName;
        }

        public String getCertificate_StartDate() {
            return Certificate_StartDate;
        }

        public void setCertificate_StartDate(String Certificate_StartDate) {
            this.Certificate_StartDate = Certificate_StartDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

        public String getCertificate_GetDate() {
            return Certificate_GetDate;
        }

        public void setCertificate_GetDate(String Certificate_GetDate) {
            this.Certificate_GetDate = Certificate_GetDate;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Personally_Information {

        /**
         * 妊婦設定
         */
        private String Pregnant_Class;

        public String getPregnant_Class() {
            return Pregnant_Class;
        }

        public void setPregnant_Class(String Pregnant_Class) {
            this.Pregnant_Class = Pregnant_Class;
        }

    }

    public static class Payment_Information {

        /**
         * 減免事由
         */
        private String Reduction_Reason;

        private String Reduction_Reason_Name;

        /**
         * 割引率
         */
        private String Discount;

        private String Discount_Name;

        /**
         * 入金方法区分
         */
        private String Ic_Code;

        private String Ic_Code_Name;

        public String getReduction_Reason() {
            return Reduction_Reason;
        }

        public void setReduction_Reason(String Reduction_Reason) {
            this.Reduction_Reason = Reduction_Reason;
        }

        public String getReduction_Reason_Name() {
            return Reduction_Reason_Name;
        }

        public void setReduction_Reason_Name(String Reduction_Reason_Name) {
            this.Reduction_Reason_Name = Reduction_Reason_Name;
        }

        public String getDiscount() {
            return Discount;
        }

        public void setDiscount(String Discount) {
            this.Discount = Discount;
        }

        public String getDiscount_Name() {
            return Discount_Name;
        }

        public void setDiscount_Name(String Discount_Name) {
            this.Discount_Name = Discount_Name;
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

    public static class Condition_Information {

        /**
         * 状態１から３
         */
        private String Condition1;

        private String Condition1_Name;

        private String Condition2;

        private String Condition2_Name;

        private String Condition3;

        private String Condition3_Name;

        public String getCondition1() {
            return Condition1;
        }

        public void setCondition1(String Condition1) {
            this.Condition1 = Condition1;
        }

        public String getCondition1_Name() {
            return Condition1_Name;
        }

        public void setCondition1_Name(String Condition1_Name) {
            this.Condition1_Name = Condition1_Name;
        }

        public String getCondition2() {
            return Condition2;
        }

        public void setCondition2(String Condition2) {
            this.Condition2 = Condition2;
        }

        public String getCondition2_Name() {
            return Condition2_Name;
        }

        public void setCondition2_Name(String Condition2_Name) {
            this.Condition2_Name = Condition2_Name;
        }

        public String getCondition3() {
            return Condition3;
        }

        public void setCondition3(String Condition3) {
            this.Condition3 = Condition3;
        }

        public String getCondition3_Name() {
            return Condition3_Name;
        }

        public void setCondition3_Name(String Condition3_Name) {
            this.Condition3_Name = Condition3_Name;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

        private String Rate_Admission;

        private String Money_Admission;

        private String Rate_Outpatient;

        private String Money_Outpatient;

        private String Certificate_IssuedDate;

        private String Certificate_ExpiredDate;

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

        public String getRate_Admission() {
            return Rate_Admission;
        }

        public void setRate_Admission(String Rate_Admission) {
            this.Rate_Admission = Rate_Admission;
        }

        public String getMoney_Admission() {
            return Money_Admission;
        }

        public void setMoney_Admission(String Money_Admission) {
            this.Money_Admission = Money_Admission;
        }

        public String getRate_Outpatient() {
            return Rate_Outpatient;
        }

        public void setRate_Outpatient(String Rate_Outpatient) {
            this.Rate_Outpatient = Rate_Outpatient;
        }

        public String getMoney_Outpatient() {
            return Money_Outpatient;
        }

        public void setMoney_Outpatient(String Money_Outpatient) {
            this.Money_Outpatient = Money_Outpatient;
        }

        public String getCertificate_IssuedDate() {
            return Certificate_IssuedDate;
        }

        public void setCertificate_IssuedDate(String Certificate_IssuedDate) {
            this.Certificate_IssuedDate = Certificate_IssuedDate;
        }

        public String getCertificate_ExpiredDate() {
            return Certificate_ExpiredDate;
        }

        public void setCertificate_ExpiredDate(String Certificate_ExpiredDate) {
            this.Certificate_ExpiredDate = Certificate_ExpiredDate;
        }

    }

}
