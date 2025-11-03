package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientinfov2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientinfov2res {

    private Patientinfores patientinfores;

    public Patientinfores getPatientinfores() {
        return patientinfores;
    }

    public void setPatientinfores(Patientinfores patientinfores) {
        this.patientinfores = patientinfores;
    }

    public static class Patientinfores {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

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

        private String Patient_Internal_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private String HouseHolder_WholeName;

        private String Relationship;

        private Home_Address_Information Home_Address_Information;

        /**
         * 勤務先
         */
        private WorkPlace_Information WorkPlace_Information;

        /**
         * 連絡先
         */
        private Contact_Information Contact_Information;

        /**
         * 帰省先
         */
        private Home2_Information Home2_Information;

        private String Contraindication1;

        private String Contraindication2;

        private String Allergy1;

        private String Allergy2;

        private String Infection1;

        private String Infection2;

        private String Comment1;

        private String Comment2;

        /**
         * テスト患者区分
         */
        private String TestPatient_Flag;

        /**
         * 死亡区分
         */
        private String Death_Flag;

        /**
         * 職業
         */
        private String Occupation;

        /**
         * 通称名
         */
        private String NickName;

        /**
         * 携帯電話番号
         */
        private String CellularNumber;

        /**
         * ＦＡＸ番号
         */
        private String FaxNumber;

        /**
         * 電子メールアドレス
         */
        private String EmailAddress;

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
         * 状態１から３
         */
        private String Condition1;

        private String Condition1_Name;

        private String Condition2;

        private String Condition2_Name;

        private String Condition3;

        private String Condition3_Name;

        /**
         * 入金方法区分
         */
        private String Ic_Code;

        private String Ic_Code_Name;

        /**
         * 地域連携
         */
        private String Community_Cid;

        private String Community_Cid_Agree;

        /**
         * 初回来院日等
         */
        private String FirstVisit_Date;

        private String LastVisit_Date;

        private String Outpatient_Class;

        private String Admission_Date;

        private String Discharge_Date;

        private HealthInsurance_Information[] HealthInsurance_Information;

        private Care_Information Care_Information;

        /**
         * 患者個別情報
         */
        private Personally_Information Personally_Information;

        /**
         * 個人番号情報
         */
        private Individual_Number[] Individual_Number;

        /**
         * 管理料等自動算定
         */
        private Auto_Management_Information[] Auto_Management_Information;

        /**
         * 患者禁忌薬剤情報
         */
        private Patient_Contra_Information Patient_Contra_Information;

        /**
         * 資格確認結果情報
         */
        private ResultOfQualificationConfirmation ResultOfQualificationConfirmation;

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPatient_Internal_ID() {
            return Patient_Internal_ID;
        }

        public void setPatient_Internal_ID(String Patient_Internal_ID) {
            this.Patient_Internal_ID = Patient_Internal_ID;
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

        public Contact_Information getContact_Information() {
            return Contact_Information;
        }

        public void setContact_Information(Contact_Information Contact_Information) {
            this.Contact_Information = Contact_Information;
        }

        public Home2_Information getHome2_Information() {
            return Home2_Information;
        }

        public void setHome2_Information(Home2_Information Home2_Information) {
            this.Home2_Information = Home2_Information;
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

        public String getTestPatient_Flag() {
            return TestPatient_Flag;
        }

        public void setTestPatient_Flag(String TestPatient_Flag) {
            this.TestPatient_Flag = TestPatient_Flag;
        }

        public String getDeath_Flag() {
            return Death_Flag;
        }

        public void setDeath_Flag(String Death_Flag) {
            this.Death_Flag = Death_Flag;
        }

        public String getOccupation() {
            return Occupation;
        }

        public void setOccupation(String Occupation) {
            this.Occupation = Occupation;
        }

        public String getNickName() {
            return NickName;
        }

        public void setNickName(String NickName) {
            this.NickName = NickName;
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

        public String getCommunity_Cid() {
            return Community_Cid;
        }

        public void setCommunity_Cid(String Community_Cid) {
            this.Community_Cid = Community_Cid;
        }

        public String getCommunity_Cid_Agree() {
            return Community_Cid_Agree;
        }

        public void setCommunity_Cid_Agree(String Community_Cid_Agree) {
            this.Community_Cid_Agree = Community_Cid_Agree;
        }

        public String getFirstVisit_Date() {
            return FirstVisit_Date;
        }

        public void setFirstVisit_Date(String FirstVisit_Date) {
            this.FirstVisit_Date = FirstVisit_Date;
        }

        public String getLastVisit_Date() {
            return LastVisit_Date;
        }

        public void setLastVisit_Date(String LastVisit_Date) {
            this.LastVisit_Date = LastVisit_Date;
        }

        public String getOutpatient_Class() {
            return Outpatient_Class;
        }

        public void setOutpatient_Class(String Outpatient_Class) {
            this.Outpatient_Class = Outpatient_Class;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getDischarge_Date() {
            return Discharge_Date;
        }

        public void setDischarge_Date(String Discharge_Date) {
            this.Discharge_Date = Discharge_Date;
        }

        public HealthInsurance_Information[] getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information[] HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Care_Information getCare_Information() {
            return Care_Information;
        }

        public void setCare_Information(Care_Information Care_Information) {
            this.Care_Information = Care_Information;
        }

        public Personally_Information getPersonally_Information() {
            return Personally_Information;
        }

        public void setPersonally_Information(Personally_Information Personally_Information) {
            this.Personally_Information = Personally_Information;
        }

        public Individual_Number[] getIndividual_Number() {
            return Individual_Number;
        }

        public void setIndividual_Number(Individual_Number[] Individual_Number) {
            this.Individual_Number = Individual_Number;
        }

        public Auto_Management_Information[] getAuto_Management_Information() {
            return Auto_Management_Information;
        }

        public void setAuto_Management_Information(Auto_Management_Information[] Auto_Management_Information) {
            this.Auto_Management_Information = Auto_Management_Information;
        }

        public Patient_Contra_Information getPatient_Contra_Information() {
            return Patient_Contra_Information;
        }

        public void setPatient_Contra_Information(Patient_Contra_Information Patient_Contra_Information) {
            this.Patient_Contra_Information = Patient_Contra_Information;
        }

        public ResultOfQualificationConfirmation getResultOfQualificationConfirmation() {
            return ResultOfQualificationConfirmation;
        }

        public void setResultOfQualificationConfirmation(ResultOfQualificationConfirmation ResultOfQualificationConfirmation) {
            this.ResultOfQualificationConfirmation = ResultOfQualificationConfirmation;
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

    public static class Contact_Information {

        private String WholeName;

        private String Relationship;

        private String Address_ZipCode;

        private String WholeAddress1;

        private String WholeAddress2;

        private String PhoneNumber1;

        private String PhoneNumber2;

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getRelationship() {
            return Relationship;
        }

        public void setRelationship(String Relationship) {
            this.Relationship = Relationship;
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

    public static class Home2_Information {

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

        /**
         * 保険組合せ負担割合
         */
        private String InsuranceCombination_Rate_Admission;

        private String InsuranceCombination_Rate_Outpatient;

        /**
         * 保険組合せ非表示区分
         */
        private String Insurance_Nondisplay;

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Symbol;

        private String HealthInsuredPerson_Number;

        private String HealthInsuredPerson_Branch_Number;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        /**
         * 資格取得日
         */
        private String Certificate_GetDate;

        /**
         * 最終確認日
         */
        private String Insurance_CheckDate;

        private PublicInsurance_Information[] PublicInsurance_Information;

        /**
         * 労災情報
         */
        private Accident_Insurance_Information Accident_Insurance_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsuranceCombination_Rate_Admission() {
            return InsuranceCombination_Rate_Admission;
        }

        public void setInsuranceCombination_Rate_Admission(String InsuranceCombination_Rate_Admission) {
            this.InsuranceCombination_Rate_Admission = InsuranceCombination_Rate_Admission;
        }

        public String getInsuranceCombination_Rate_Outpatient() {
            return InsuranceCombination_Rate_Outpatient;
        }

        public void setInsuranceCombination_Rate_Outpatient(String InsuranceCombination_Rate_Outpatient) {
            this.InsuranceCombination_Rate_Outpatient = InsuranceCombination_Rate_Outpatient;
        }

        public String getInsurance_Nondisplay() {
            return Insurance_Nondisplay;
        }

        public void setInsurance_Nondisplay(String Insurance_Nondisplay) {
            this.Insurance_Nondisplay = Insurance_Nondisplay;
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

        public String getHealthInsuredPerson_Assistance_Name() {
            return HealthInsuredPerson_Assistance_Name;
        }

        public void setHealthInsuredPerson_Assistance_Name(String HealthInsuredPerson_Assistance_Name) {
            this.HealthInsuredPerson_Assistance_Name = HealthInsuredPerson_Assistance_Name;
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

        public String getInsurance_CheckDate() {
            return Insurance_CheckDate;
        }

        public void setInsurance_CheckDate(String Insurance_CheckDate) {
            this.Insurance_CheckDate = Insurance_CheckDate;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public Accident_Insurance_Information getAccident_Insurance_Information() {
            return Accident_Insurance_Information;
        }

        public void setAccident_Insurance_Information(Accident_Insurance_Information Accident_Insurance_Information) {
            this.Accident_Insurance_Information = Accident_Insurance_Information;
        }

    }

    public static class Care_Information {

        private Insurance[] Insurance;

        private Certification[] Certification;

        private Community_Disease[] Community_Disease;

        public Insurance[] getInsurance() {
            return Insurance;
        }

        public void setInsurance(Insurance[] Insurance) {
            this.Insurance = Insurance;
        }

        public Certification[] getCertification() {
            return Certification;
        }

        public void setCertification(Certification[] Certification) {
            this.Certification = Certification;
        }

        public Community_Disease[] getCommunity_Disease() {
            return Community_Disease;
        }

        public void setCommunity_Disease(Community_Disease[] Community_Disease) {
            this.Community_Disease = Community_Disease;
        }

    }

    public static class Personally_Information {

        /**
         * 妊婦設定
         */
        private String Pregnant_Class;

        /**
         * 認知症地域包括診療加算算定
         */
        private String Community_Disease2;

        /**
         * 小児かかりつけ診療料算定
         */
        private String Community_Disease3;

        public String getPregnant_Class() {
            return Pregnant_Class;
        }

        public void setPregnant_Class(String Pregnant_Class) {
            this.Pregnant_Class = Pregnant_Class;
        }

        public String getCommunity_Disease2() {
            return Community_Disease2;
        }

        public void setCommunity_Disease2(String Community_Disease2) {
            this.Community_Disease2 = Community_Disease2;
        }

        public String getCommunity_Disease3() {
            return Community_Disease3;
        }

        public void setCommunity_Disease3(String Community_Disease3) {
            this.Community_Disease3 = Community_Disease3;
        }

    }

    public static class Individual_Number {

        private String In_Id;

        private String In_Number;

        private String In_Description;

        public String getIn_Id() {
            return In_Id;
        }

        public void setIn_Id(String In_Id) {
            this.In_Id = In_Id;
        }

        public String getIn_Number() {
            return In_Number;
        }

        public void setIn_Number(String In_Number) {
            this.In_Number = In_Number;
        }

        public String getIn_Description() {
            return In_Description;
        }

        public void setIn_Description(String In_Description) {
            this.In_Description = In_Description;
        }

    }

    public static class Auto_Management_Information {

        private String Medication_Code;

        private String Medication_Name;

        private String Medication_EndDate;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_EndDate() {
            return Medication_EndDate;
        }

        public void setMedication_EndDate(String Medication_EndDate) {
            this.Medication_EndDate = Medication_EndDate;
        }

    }

    public static class Patient_Contra_Information {

        private Patient_Contra_Info[] Patient_Contra_Info;

        public Patient_Contra_Info[] getPatient_Contra_Info() {
            return Patient_Contra_Info;
        }

        public void setPatient_Contra_Info(Patient_Contra_Info[] Patient_Contra_Info) {
            this.Patient_Contra_Info = Patient_Contra_Info;
        }

    }

    public static class ResultOfQualificationConfirmation {

        private String FaceInfExistence;

        private String PrescriptionIssueSelect;

        private String QualificationValidity;

        private String LimitApplicationCertificateRelatedConsFlg;

        private String SpecificHealthCheckupsInfoConsFlg;

        private String SpecificHealthCheckupsInfoAvailableTime;

        private String PharmacistsInfoConsFlg;

        private String PharmacistsInfoAvailableTime;

        private String DiagnosisInfoConsFlg;

        private String DiagnosisInfoAvailableTime;

        private String OperationInfoConsFlg;

        private String OperationInfoAvailableTime;

        /**
         * 傷病名閲覧同意
         */
        private String DiagnosisNameConsFlg;

        private String DiagnosisNameConsTime;

        private String DiagnosisNameAvailableTime;

        /**
         * 感染症情報閲覧同意
         */
        private String InfectiousInfoConsFlg;

        private String InfectiousInfoConsTime;

        private String InfectiousInfoAvailableTime;

        /**
         * その他アレルギー等情報閲覧同意
         */
        private String AllergyInfoConsFlg;

        private String AllergyInfoConsTime;

        private String AllergyInfoAvailableTime;

        /**
         * 薬剤アレルギー等情報閲覧同意
         */
        private String ContraindicationInfoConsFlg;

        private String ContraindicationInfoConsTime;

        private String ContraindicationInfoAvailableTime;

        /**
         * 検査情報閲覧同意
         */
        private String TestInfoConsFlg;

        private String TestInfoConsTime;

        private String TestInfoAvailableTime;

        /**
         * 処方情報閲覧同意
         */
        private String PrescriptionInfoConsFlg;

        private String PrescriptionInfoConsTime;

        private String PrescriptionInfoAvailableTime;

        public String getFaceInfExistence() {
            return FaceInfExistence;
        }

        public void setFaceInfExistence(String FaceInfExistence) {
            this.FaceInfExistence = FaceInfExistence;
        }

        public String getPrescriptionIssueSelect() {
            return PrescriptionIssueSelect;
        }

        public void setPrescriptionIssueSelect(String PrescriptionIssueSelect) {
            this.PrescriptionIssueSelect = PrescriptionIssueSelect;
        }

        public String getQualificationValidity() {
            return QualificationValidity;
        }

        public void setQualificationValidity(String QualificationValidity) {
            this.QualificationValidity = QualificationValidity;
        }

        public String getLimitApplicationCertificateRelatedConsFlg() {
            return LimitApplicationCertificateRelatedConsFlg;
        }

        public void setLimitApplicationCertificateRelatedConsFlg(String LimitApplicationCertificateRelatedConsFlg) {
            this.LimitApplicationCertificateRelatedConsFlg = LimitApplicationCertificateRelatedConsFlg;
        }

        public String getSpecificHealthCheckupsInfoConsFlg() {
            return SpecificHealthCheckupsInfoConsFlg;
        }

        public void setSpecificHealthCheckupsInfoConsFlg(String SpecificHealthCheckupsInfoConsFlg) {
            this.SpecificHealthCheckupsInfoConsFlg = SpecificHealthCheckupsInfoConsFlg;
        }

        public String getSpecificHealthCheckupsInfoAvailableTime() {
            return SpecificHealthCheckupsInfoAvailableTime;
        }

        public void setSpecificHealthCheckupsInfoAvailableTime(String SpecificHealthCheckupsInfoAvailableTime) {
            this.SpecificHealthCheckupsInfoAvailableTime = SpecificHealthCheckupsInfoAvailableTime;
        }

        public String getPharmacistsInfoConsFlg() {
            return PharmacistsInfoConsFlg;
        }

        public void setPharmacistsInfoConsFlg(String PharmacistsInfoConsFlg) {
            this.PharmacistsInfoConsFlg = PharmacistsInfoConsFlg;
        }

        public String getPharmacistsInfoAvailableTime() {
            return PharmacistsInfoAvailableTime;
        }

        public void setPharmacistsInfoAvailableTime(String PharmacistsInfoAvailableTime) {
            this.PharmacistsInfoAvailableTime = PharmacistsInfoAvailableTime;
        }

        public String getDiagnosisInfoConsFlg() {
            return DiagnosisInfoConsFlg;
        }

        public void setDiagnosisInfoConsFlg(String DiagnosisInfoConsFlg) {
            this.DiagnosisInfoConsFlg = DiagnosisInfoConsFlg;
        }

        public String getDiagnosisInfoAvailableTime() {
            return DiagnosisInfoAvailableTime;
        }

        public void setDiagnosisInfoAvailableTime(String DiagnosisInfoAvailableTime) {
            this.DiagnosisInfoAvailableTime = DiagnosisInfoAvailableTime;
        }

        public String getOperationInfoConsFlg() {
            return OperationInfoConsFlg;
        }

        public void setOperationInfoConsFlg(String OperationInfoConsFlg) {
            this.OperationInfoConsFlg = OperationInfoConsFlg;
        }

        public String getOperationInfoAvailableTime() {
            return OperationInfoAvailableTime;
        }

        public void setOperationInfoAvailableTime(String OperationInfoAvailableTime) {
            this.OperationInfoAvailableTime = OperationInfoAvailableTime;
        }

        public String getDiagnosisNameConsFlg() {
            return DiagnosisNameConsFlg;
        }

        public void setDiagnosisNameConsFlg(String DiagnosisNameConsFlg) {
            this.DiagnosisNameConsFlg = DiagnosisNameConsFlg;
        }

        public String getDiagnosisNameConsTime() {
            return DiagnosisNameConsTime;
        }

        public void setDiagnosisNameConsTime(String DiagnosisNameConsTime) {
            this.DiagnosisNameConsTime = DiagnosisNameConsTime;
        }

        public String getDiagnosisNameAvailableTime() {
            return DiagnosisNameAvailableTime;
        }

        public void setDiagnosisNameAvailableTime(String DiagnosisNameAvailableTime) {
            this.DiagnosisNameAvailableTime = DiagnosisNameAvailableTime;
        }

        public String getInfectiousInfoConsFlg() {
            return InfectiousInfoConsFlg;
        }

        public void setInfectiousInfoConsFlg(String InfectiousInfoConsFlg) {
            this.InfectiousInfoConsFlg = InfectiousInfoConsFlg;
        }

        public String getInfectiousInfoConsTime() {
            return InfectiousInfoConsTime;
        }

        public void setInfectiousInfoConsTime(String InfectiousInfoConsTime) {
            this.InfectiousInfoConsTime = InfectiousInfoConsTime;
        }

        public String getInfectiousInfoAvailableTime() {
            return InfectiousInfoAvailableTime;
        }

        public void setInfectiousInfoAvailableTime(String InfectiousInfoAvailableTime) {
            this.InfectiousInfoAvailableTime = InfectiousInfoAvailableTime;
        }

        public String getAllergyInfoConsFlg() {
            return AllergyInfoConsFlg;
        }

        public void setAllergyInfoConsFlg(String AllergyInfoConsFlg) {
            this.AllergyInfoConsFlg = AllergyInfoConsFlg;
        }

        public String getAllergyInfoConsTime() {
            return AllergyInfoConsTime;
        }

        public void setAllergyInfoConsTime(String AllergyInfoConsTime) {
            this.AllergyInfoConsTime = AllergyInfoConsTime;
        }

        public String getAllergyInfoAvailableTime() {
            return AllergyInfoAvailableTime;
        }

        public void setAllergyInfoAvailableTime(String AllergyInfoAvailableTime) {
            this.AllergyInfoAvailableTime = AllergyInfoAvailableTime;
        }

        public String getContraindicationInfoConsFlg() {
            return ContraindicationInfoConsFlg;
        }

        public void setContraindicationInfoConsFlg(String ContraindicationInfoConsFlg) {
            this.ContraindicationInfoConsFlg = ContraindicationInfoConsFlg;
        }

        public String getContraindicationInfoConsTime() {
            return ContraindicationInfoConsTime;
        }

        public void setContraindicationInfoConsTime(String ContraindicationInfoConsTime) {
            this.ContraindicationInfoConsTime = ContraindicationInfoConsTime;
        }

        public String getContraindicationInfoAvailableTime() {
            return ContraindicationInfoAvailableTime;
        }

        public void setContraindicationInfoAvailableTime(String ContraindicationInfoAvailableTime) {
            this.ContraindicationInfoAvailableTime = ContraindicationInfoAvailableTime;
        }

        public String getTestInfoConsFlg() {
            return TestInfoConsFlg;
        }

        public void setTestInfoConsFlg(String TestInfoConsFlg) {
            this.TestInfoConsFlg = TestInfoConsFlg;
        }

        public String getTestInfoConsTime() {
            return TestInfoConsTime;
        }

        public void setTestInfoConsTime(String TestInfoConsTime) {
            this.TestInfoConsTime = TestInfoConsTime;
        }

        public String getTestInfoAvailableTime() {
            return TestInfoAvailableTime;
        }

        public void setTestInfoAvailableTime(String TestInfoAvailableTime) {
            this.TestInfoAvailableTime = TestInfoAvailableTime;
        }

        public String getPrescriptionInfoConsFlg() {
            return PrescriptionInfoConsFlg;
        }

        public void setPrescriptionInfoConsFlg(String PrescriptionInfoConsFlg) {
            this.PrescriptionInfoConsFlg = PrescriptionInfoConsFlg;
        }

        public String getPrescriptionInfoConsTime() {
            return PrescriptionInfoConsTime;
        }

        public void setPrescriptionInfoConsTime(String PrescriptionInfoConsTime) {
            this.PrescriptionInfoConsTime = PrescriptionInfoConsTime;
        }

        public String getPrescriptionInfoAvailableTime() {
            return PrescriptionInfoAvailableTime;
        }

        public void setPrescriptionInfoAvailableTime(String PrescriptionInfoAvailableTime) {
            this.PrescriptionInfoAvailableTime = PrescriptionInfoAvailableTime;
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

        /**
         * 最終確認日
         */
        private String Certificate_CheckDate;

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

        public String getCertificate_CheckDate() {
            return Certificate_CheckDate;
        }

        public void setCertificate_CheckDate(String Certificate_CheckDate) {
            this.Certificate_CheckDate = Certificate_CheckDate;
        }

    }

    public static class Accident_Insurance_Information {

        private String Accident_Insurance_WholeName;

        private String Disease_Location;

        private String Disease_Date;

        /**
         * 労働保険番号
         */
        private String Accident_Insurance_Number;

        /**
         * 年金証書番号
         */
        private String PensionCertificate_Number;

        /**
         * 災害区分名称
         */
        private String Accident_Class;

        /**
         * 労働基準監督署コード
         */
        private String Labor_Station_Code;

        private String Labor_Station_Code_Name;

        private Liability_Office_Information Liability_Office_Information;

        /**
         * 自賠責保険会社名
         */
        private String Liability_Insurance_Office_Name;

        /**
         * アフターケア 健康管理手帳番号
         */
        private String PersonalHealthRecord_Number;

        private Damage_Class Damage_Class;

        public String getAccident_Insurance_WholeName() {
            return Accident_Insurance_WholeName;
        }

        public void setAccident_Insurance_WholeName(String Accident_Insurance_WholeName) {
            this.Accident_Insurance_WholeName = Accident_Insurance_WholeName;
        }

        public String getDisease_Location() {
            return Disease_Location;
        }

        public void setDisease_Location(String Disease_Location) {
            this.Disease_Location = Disease_Location;
        }

        public String getDisease_Date() {
            return Disease_Date;
        }

        public void setDisease_Date(String Disease_Date) {
            this.Disease_Date = Disease_Date;
        }

        public String getAccident_Insurance_Number() {
            return Accident_Insurance_Number;
        }

        public void setAccident_Insurance_Number(String Accident_Insurance_Number) {
            this.Accident_Insurance_Number = Accident_Insurance_Number;
        }

        public String getPensionCertificate_Number() {
            return PensionCertificate_Number;
        }

        public void setPensionCertificate_Number(String PensionCertificate_Number) {
            this.PensionCertificate_Number = PensionCertificate_Number;
        }

        public String getAccident_Class() {
            return Accident_Class;
        }

        public void setAccident_Class(String Accident_Class) {
            this.Accident_Class = Accident_Class;
        }

        public String getLabor_Station_Code() {
            return Labor_Station_Code;
        }

        public void setLabor_Station_Code(String Labor_Station_Code) {
            this.Labor_Station_Code = Labor_Station_Code;
        }

        public String getLabor_Station_Code_Name() {
            return Labor_Station_Code_Name;
        }

        public void setLabor_Station_Code_Name(String Labor_Station_Code_Name) {
            this.Labor_Station_Code_Name = Labor_Station_Code_Name;
        }

        public Liability_Office_Information getLiability_Office_Information() {
            return Liability_Office_Information;
        }

        public void setLiability_Office_Information(Liability_Office_Information Liability_Office_Information) {
            this.Liability_Office_Information = Liability_Office_Information;
        }

        public String getLiability_Insurance_Office_Name() {
            return Liability_Insurance_Office_Name;
        }

        public void setLiability_Insurance_Office_Name(String Liability_Insurance_Office_Name) {
            this.Liability_Insurance_Office_Name = Liability_Insurance_Office_Name;
        }

        public String getPersonalHealthRecord_Number() {
            return PersonalHealthRecord_Number;
        }

        public void setPersonalHealthRecord_Number(String PersonalHealthRecord_Number) {
            this.PersonalHealthRecord_Number = PersonalHealthRecord_Number;
        }

        public Damage_Class getDamage_Class() {
            return Damage_Class;
        }

        public void setDamage_Class(Damage_Class Damage_Class) {
            this.Damage_Class = Damage_Class;
        }

    }

    public static class Liability_Office_Information {

        /**
         * 事業所名称
         */
        private String L_WholeName;

        /**
         * 所在地都道府県
         */
        private Prefecture_Information Prefecture_Information;

        /**
         * 所在地郡市
         */
        private City_Information City_Information;

        public String getL_WholeName() {
            return L_WholeName;
        }

        public void setL_WholeName(String L_WholeName) {
            this.L_WholeName = L_WholeName;
        }

        public Prefecture_Information getPrefecture_Information() {
            return Prefecture_Information;
        }

        public void setPrefecture_Information(Prefecture_Information Prefecture_Information) {
            this.Prefecture_Information = Prefecture_Information;
        }

        public City_Information getCity_Information() {
            return City_Information;
        }

        public void setCity_Information(City_Information City_Information) {
            this.City_Information = City_Information;
        }

    }

    public static class Damage_Class {

        private String D_Code;

        private String D_WholeName;

        public String getD_Code() {
            return D_Code;
        }

        public void setD_Code(String D_Code) {
            this.D_Code = D_Code;
        }

        public String getD_WholeName() {
            return D_WholeName;
        }

        public void setD_WholeName(String D_WholeName) {
            this.D_WholeName = D_WholeName;
        }

    }

    public static class Prefecture_Information {

        private String P_WholeName;

        private String P_Class;

        private String P_Class_Name;

        public String getP_WholeName() {
            return P_WholeName;
        }

        public void setP_WholeName(String P_WholeName) {
            this.P_WholeName = P_WholeName;
        }

        public String getP_Class() {
            return P_Class;
        }

        public void setP_Class(String P_Class) {
            this.P_Class = P_Class;
        }

        public String getP_Class_Name() {
            return P_Class_Name;
        }

        public void setP_Class_Name(String P_Class_Name) {
            this.P_Class_Name = P_Class_Name;
        }

    }

    public static class City_Information {

        private String C_WholeName;

        private String C_Class;

        private String C_Class_Name;

        public String getC_WholeName() {
            return C_WholeName;
        }

        public void setC_WholeName(String C_WholeName) {
            this.C_WholeName = C_WholeName;
        }

        public String getC_Class() {
            return C_Class;
        }

        public void setC_Class(String C_Class) {
            this.C_Class = C_Class;
        }

        public String getC_Class_Name() {
            return C_Class_Name;
        }

        public void setC_Class_Name(String C_Class_Name) {
            this.C_Class_Name = C_Class_Name;
        }

    }

    public static class Insurance {

        private String InsuranceProvider_Number;

        private String HealthInsuredPerson_Number;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        public String getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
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

    }

    public static class Certification {

        private String Need_Care_State_Code;

        private String Need_Care_State;

        private String Certification_Date;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        public String getNeed_Care_State_Code() {
            return Need_Care_State_Code;
        }

        public void setNeed_Care_State_Code(String Need_Care_State_Code) {
            this.Need_Care_State_Code = Need_Care_State_Code;
        }

        public String getNeed_Care_State() {
            return Need_Care_State;
        }

        public void setNeed_Care_State(String Need_Care_State) {
            this.Need_Care_State = Need_Care_State;
        }

        public String getCertification_Date() {
            return Certification_Date;
        }

        public void setCertification_Date(String Certification_Date) {
            this.Certification_Date = Certification_Date;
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

    }

    public static class Community_Disease {

        private String Target_Disease;

        public String getTarget_Disease() {
            return Target_Disease;
        }

        public void setTarget_Disease(String Target_Disease) {
            this.Target_Disease = Target_Disease;
        }

    }

    public static class Patient_Contra_Info {

        /**
         * 薬剤コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 有効終了日
         */
        private String Medication_EndDate;

        /**
         * 禁忌開始日
         */
        private String Contra_StartDate;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_EndDate() {
            return Medication_EndDate;
        }

        public void setMedication_EndDate(String Medication_EndDate) {
            this.Medication_EndDate = Medication_EndDate;
        }

        public String getContra_StartDate() {
            return Contra_StartDate;
        }

        public void setContra_StartDate(String Contra_StartDate) {
            this.Contra_StartDate = Contra_StartDate;
        }

    }

}
