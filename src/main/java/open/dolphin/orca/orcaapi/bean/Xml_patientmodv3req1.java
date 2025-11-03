package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_patientmodv3req1.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_patientmodv3req1 {

    private Patientmodv3req1 patientmodv3req1;

    public Patientmodv3req1 getPatientmodv3req1() {
        return patientmodv3req1;
    }

    public void setPatientmodv3req1(Patientmodv3req1 patientmodv3req1) {
        this.patientmodv3req1 = patientmodv3req1;
    }

    public static class Patientmodv3req1 {

        private String Request_Number;

        private String Karte_Uid;

        private String Patient_ID;

        private String Patient_Mode;

        private String Orca_Uid;

        private String Select_Answer;

        private String Continue_Mode;

        private Patient_Information Patient_Information;

        /**
         * 旧姓履歴登録
         */
        private Modify_Option Modify_Option;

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

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPatient_Mode() {
            return Patient_Mode;
        }

        public void setPatient_Mode(String Patient_Mode) {
            this.Patient_Mode = Patient_Mode;
        }

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public String getSelect_Answer() {
            return Select_Answer;
        }

        public void setSelect_Answer(String Select_Answer) {
            this.Select_Answer = Select_Answer;
        }

        public String getContinue_Mode() {
            return Continue_Mode;
        }

        public void setContinue_Mode(String Continue_Mode) {
            this.Continue_Mode = Continue_Mode;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Modify_Option getModify_Option() {
            return Modify_Option;
        }

        public void setModify_Option(Modify_Option Modify_Option) {
            this.Modify_Option = Modify_Option;
        }

    }

    public static class Patient_Information {

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private String HouseHolder_WholeName;

        private String Relationship;

        private String Occupation;

        private String NickName;

        private String CellularNumber;

        private String FaxNumber;

        private String EmailAddress;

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

        private String TestPatient_Flag;

        private String Death_Flag;

        /**
         * 減免事由
         */
        private String Reduction_Reason;

        /**
         * 割引率
         */
        private String Discount;

        /**
         * 状態１から３
         */
        private String Condition1;

        private String Condition2;

        private String Condition3;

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

        public String getReduction_Reason() {
            return Reduction_Reason;
        }

        public void setReduction_Reason(String Reduction_Reason) {
            this.Reduction_Reason = Reduction_Reason;
        }

        public String getDiscount() {
            return Discount;
        }

        public void setDiscount(String Discount) {
            this.Discount = Discount;
        }

        public String getCondition1() {
            return Condition1;
        }

        public void setCondition1(String Condition1) {
            this.Condition1 = Condition1;
        }

        public String getCondition2() {
            return Condition2;
        }

        public void setCondition2(String Condition2) {
            this.Condition2 = Condition2;
        }

        public String getCondition3() {
            return Condition3;
        }

        public void setCondition3(String Condition3) {
            this.Condition3 = Condition3;
        }

    }

    public static class Modify_Option {

        private String Former_Name_Mode;

        public String getFormer_Name_Mode() {
            return Former_Name_Mode;
        }

        public void setFormer_Name_Mode(String Former_Name_Mode) {
            this.Former_Name_Mode = Former_Name_Mode;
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

}
