package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_findv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_findv3req {

    private Findv3req findv3req;

    public Findv3req getFindv3req() {
        return findv3req;
    }

    public void setFindv3req(Findv3req findv3req) {
        this.findv3req = findv3req;
    }

    public static class Findv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private Selection Selection;

        private String Result_Class;

        private Perform_Date Perform_Date;

        private Patient_Information Patient_Information;

        private HealthInsurance_Information HealthInsurance_Information;

        private PublicInsurance_Information PublicInsurance_Information;

        private String Insurance_Logic_Type;

        private Desease_Information Desease_Information;

        private Medical_Action_Information Medical_Action_Information;

        private Care_Information Care_Information;

        private Sort_Key[] Sort_Key;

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

        public String getOrca_Uid() {
            return Orca_Uid;
        }

        public void setOrca_Uid(String Orca_Uid) {
            this.Orca_Uid = Orca_Uid;
        }

        public Selection getSelection() {
            return Selection;
        }

        public void setSelection(Selection Selection) {
            this.Selection = Selection;
        }

        public String getResult_Class() {
            return Result_Class;
        }

        public void setResult_Class(String Result_Class) {
            this.Result_Class = Result_Class;
        }

        public Perform_Date getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(Perform_Date Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public PublicInsurance_Information getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

        public String getInsurance_Logic_Type() {
            return Insurance_Logic_Type;
        }

        public void setInsurance_Logic_Type(String Insurance_Logic_Type) {
            this.Insurance_Logic_Type = Insurance_Logic_Type;
        }

        public Desease_Information getDesease_Information() {
            return Desease_Information;
        }

        public void setDesease_Information(Desease_Information Desease_Information) {
            this.Desease_Information = Desease_Information;
        }

        public Medical_Action_Information getMedical_Action_Information() {
            return Medical_Action_Information;
        }

        public void setMedical_Action_Information(Medical_Action_Information Medical_Action_Information) {
            this.Medical_Action_Information = Medical_Action_Information;
        }

        public Care_Information getCare_Information() {
            return Care_Information;
        }

        public void setCare_Information(Care_Information Care_Information) {
            this.Care_Information = Care_Information;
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

    public static class Perform_Date {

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

        private BirthDate BirthDate;

        private String Birth_Month;

        private String Sex;

        private LastVisit_Date LastVisit_Date;

        private String Doctor_Code;

        private String InOut;

        private String Department_Code;

        private String Death_Class;

        private Patient_ID Patient_ID;

        private String Regional_Partnership_Class;

        private String TestPatient_Class;

        private String[] WholeName;

        private String[] WholeAddress;

        private String PhoneNumber_Class;

        private String[] PhoneNumber;

        private String[] Condition1_Code;

        private String[] Condition2_Code;

        private String[] Condition3_Code;

        private String Comment_Class;

        private String[] Comment;

        private String[] Discount_Reason_Code;

        private Low_Income_Information Low_Income_Information;

        private String Special_Notes_Receipt_Code;

        private String Special_Notes_Receipt_Code_Name;

        private Point Point;

        private String Disaster_Class;

        private String Inspection_Receipt_Class;

        public BirthDate getBirthDate() {
            return BirthDate;
        }

        public void setBirthDate(BirthDate BirthDate) {
            this.BirthDate = BirthDate;
        }

        public String getBirth_Month() {
            return Birth_Month;
        }

        public void setBirth_Month(String Birth_Month) {
            this.Birth_Month = Birth_Month;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

        public LastVisit_Date getLastVisit_Date() {
            return LastVisit_Date;
        }

        public void setLastVisit_Date(LastVisit_Date LastVisit_Date) {
            this.LastVisit_Date = LastVisit_Date;
        }

        public String getDoctor_Code() {
            return Doctor_Code;
        }

        public void setDoctor_Code(String Doctor_Code) {
            this.Doctor_Code = Doctor_Code;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDeath_Class() {
            return Death_Class;
        }

        public void setDeath_Class(String Death_Class) {
            this.Death_Class = Death_Class;
        }

        public Patient_ID getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(Patient_ID Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getRegional_Partnership_Class() {
            return Regional_Partnership_Class;
        }

        public void setRegional_Partnership_Class(String Regional_Partnership_Class) {
            this.Regional_Partnership_Class = Regional_Partnership_Class;
        }

        public String getTestPatient_Class() {
            return TestPatient_Class;
        }

        public void setTestPatient_Class(String TestPatient_Class) {
            this.TestPatient_Class = TestPatient_Class;
        }

        public String[] getWholeName() {
            return WholeName;
        }

        public void setWholeName(String[] WholeName) {
            this.WholeName = WholeName;
        }

        public String[] getWholeAddress() {
            return WholeAddress;
        }

        public void setWholeAddress(String[] WholeAddress) {
            this.WholeAddress = WholeAddress;
        }

        public String getPhoneNumber_Class() {
            return PhoneNumber_Class;
        }

        public void setPhoneNumber_Class(String PhoneNumber_Class) {
            this.PhoneNumber_Class = PhoneNumber_Class;
        }

        public String[] getPhoneNumber() {
            return PhoneNumber;
        }

        public void setPhoneNumber(String[] PhoneNumber) {
            this.PhoneNumber = PhoneNumber;
        }

        public String[] getCondition1_Code() {
            return Condition1_Code;
        }

        public void setCondition1_Code(String[] Condition1_Code) {
            this.Condition1_Code = Condition1_Code;
        }

        public String[] getCondition2_Code() {
            return Condition2_Code;
        }

        public void setCondition2_Code(String[] Condition2_Code) {
            this.Condition2_Code = Condition2_Code;
        }

        public String[] getCondition3_Code() {
            return Condition3_Code;
        }

        public void setCondition3_Code(String[] Condition3_Code) {
            this.Condition3_Code = Condition3_Code;
        }

        public String getComment_Class() {
            return Comment_Class;
        }

        public void setComment_Class(String Comment_Class) {
            this.Comment_Class = Comment_Class;
        }

        public String[] getComment() {
            return Comment;
        }

        public void setComment(String[] Comment) {
            this.Comment = Comment;
        }

        public String[] getDiscount_Reason_Code() {
            return Discount_Reason_Code;
        }

        public void setDiscount_Reason_Code(String[] Discount_Reason_Code) {
            this.Discount_Reason_Code = Discount_Reason_Code;
        }

        public Low_Income_Information getLow_Income_Information() {
            return Low_Income_Information;
        }

        public void setLow_Income_Information(Low_Income_Information Low_Income_Information) {
            this.Low_Income_Information = Low_Income_Information;
        }

        public String getSpecial_Notes_Receipt_Code() {
            return Special_Notes_Receipt_Code;
        }

        public void setSpecial_Notes_Receipt_Code(String Special_Notes_Receipt_Code) {
            this.Special_Notes_Receipt_Code = Special_Notes_Receipt_Code;
        }

        public String getSpecial_Notes_Receipt_Code_Name() {
            return Special_Notes_Receipt_Code_Name;
        }

        public void setSpecial_Notes_Receipt_Code_Name(String Special_Notes_Receipt_Code_Name) {
            this.Special_Notes_Receipt_Code_Name = Special_Notes_Receipt_Code_Name;
        }

        public Point getPoint() {
            return Point;
        }

        public void setPoint(Point Point) {
            this.Point = Point;
        }

        public String getDisaster_Class() {
            return Disaster_Class;
        }

        public void setDisaster_Class(String Disaster_Class) {
            this.Disaster_Class = Disaster_Class;
        }

        public String getInspection_Receipt_Class() {
            return Inspection_Receipt_Class;
        }

        public void setInspection_Receipt_Class(String Inspection_Receipt_Class) {
            this.Inspection_Receipt_Class = Inspection_Receipt_Class;
        }

    }

    public static class HealthInsurance_Information {

        private String Certificate_Expired_Year_Month;

        private String RelationToInsuredPerson;

        private String Insurance_Rate_Class;

        private String InsuranceProvider_Number_Logic_Type;

        private String[] InsuranceProvider_Number;

        private String InsuranceProvider_Class_Logic_Type;

        private String[] InsuranceProvider_Class;

        private String[] HealthInsuredPerson_Symbol;

        private String[] HealthInsuredPerson_Number;

        public String getCertificate_Expired_Year_Month() {
            return Certificate_Expired_Year_Month;
        }

        public void setCertificate_Expired_Year_Month(String Certificate_Expired_Year_Month) {
            this.Certificate_Expired_Year_Month = Certificate_Expired_Year_Month;
        }

        public String getRelationToInsuredPerson() {
            return RelationToInsuredPerson;
        }

        public void setRelationToInsuredPerson(String RelationToInsuredPerson) {
            this.RelationToInsuredPerson = RelationToInsuredPerson;
        }

        public String getInsurance_Rate_Class() {
            return Insurance_Rate_Class;
        }

        public void setInsurance_Rate_Class(String Insurance_Rate_Class) {
            this.Insurance_Rate_Class = Insurance_Rate_Class;
        }

        public String getInsuranceProvider_Number_Logic_Type() {
            return InsuranceProvider_Number_Logic_Type;
        }

        public void setInsuranceProvider_Number_Logic_Type(String InsuranceProvider_Number_Logic_Type) {
            this.InsuranceProvider_Number_Logic_Type = InsuranceProvider_Number_Logic_Type;
        }

        public String[] getInsuranceProvider_Number() {
            return InsuranceProvider_Number;
        }

        public void setInsuranceProvider_Number(String[] InsuranceProvider_Number) {
            this.InsuranceProvider_Number = InsuranceProvider_Number;
        }

        public String getInsuranceProvider_Class_Logic_Type() {
            return InsuranceProvider_Class_Logic_Type;
        }

        public void setInsuranceProvider_Class_Logic_Type(String InsuranceProvider_Class_Logic_Type) {
            this.InsuranceProvider_Class_Logic_Type = InsuranceProvider_Class_Logic_Type;
        }

        public String[] getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String[] InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String[] getHealthInsuredPerson_Symbol() {
            return HealthInsuredPerson_Symbol;
        }

        public void setHealthInsuredPerson_Symbol(String[] HealthInsuredPerson_Symbol) {
            this.HealthInsuredPerson_Symbol = HealthInsuredPerson_Symbol;
        }

        public String[] getHealthInsuredPerson_Number() {
            return HealthInsuredPerson_Number;
        }

        public void setHealthInsuredPerson_Number(String[] HealthInsuredPerson_Number) {
            this.HealthInsuredPerson_Number = HealthInsuredPerson_Number;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Expired_Year_Month;

        private String PublicInsurance_Class_Logic_Type;

        private String[] PublicInsurance_Class;

        private String[] PublicInsurer_Number;

        public String getPublicInsurance_Expired_Year_Month() {
            return PublicInsurance_Expired_Year_Month;
        }

        public void setPublicInsurance_Expired_Year_Month(String PublicInsurance_Expired_Year_Month) {
            this.PublicInsurance_Expired_Year_Month = PublicInsurance_Expired_Year_Month;
        }

        public String getPublicInsurance_Class_Logic_Type() {
            return PublicInsurance_Class_Logic_Type;
        }

        public void setPublicInsurance_Class_Logic_Type(String PublicInsurance_Class_Logic_Type) {
            this.PublicInsurance_Class_Logic_Type = PublicInsurance_Class_Logic_Type;
        }

        public String[] getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String[] PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String[] getPublicInsurer_Number() {
            return PublicInsurer_Number;
        }

        public void setPublicInsurer_Number(String[] PublicInsurer_Number) {
            this.PublicInsurer_Number = PublicInsurer_Number;
        }

    }

    public static class Desease_Information {

        private StartDate StartDate;

        private String OutCome_Class;

        private EndDate EndDate;

        private String Suspected_Class;

        private String Acute_Class;

        private String Category_Class;

        private String Desease_Logic_Type;

        private Desease[] Desease;

        public StartDate getStartDate() {
            return StartDate;
        }

        public void setStartDate(StartDate StartDate) {
            this.StartDate = StartDate;
        }

        public String getOutCome_Class() {
            return OutCome_Class;
        }

        public void setOutCome_Class(String OutCome_Class) {
            this.OutCome_Class = OutCome_Class;
        }

        public EndDate getEndDate() {
            return EndDate;
        }

        public void setEndDate(EndDate EndDate) {
            this.EndDate = EndDate;
        }

        public String getSuspected_Class() {
            return Suspected_Class;
        }

        public void setSuspected_Class(String Suspected_Class) {
            this.Suspected_Class = Suspected_Class;
        }

        public String getAcute_Class() {
            return Acute_Class;
        }

        public void setAcute_Class(String Acute_Class) {
            this.Acute_Class = Acute_Class;
        }

        public String getCategory_Class() {
            return Category_Class;
        }

        public void setCategory_Class(String Category_Class) {
            this.Category_Class = Category_Class;
        }

        public String getDesease_Logic_Type() {
            return Desease_Logic_Type;
        }

        public void setDesease_Logic_Type(String Desease_Logic_Type) {
            this.Desease_Logic_Type = Desease_Logic_Type;
        }

        public Desease[] getDesease() {
            return Desease;
        }

        public void setDesease(Desease[] Desease) {
            this.Desease = Desease;
        }

    }

    public static class Medical_Action_Information {

        private String Medical_Class;

        private String Medical_Class2;

        private String Inclusion_Class;

        private String Medical_Number_Class;

        private String Medical_Action_Logic_Type;

        private Medical_Action[] Medical_Action;

        private String[] Receipt_Comment;

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class2() {
            return Medical_Class2;
        }

        public void setMedical_Class2(String Medical_Class2) {
            this.Medical_Class2 = Medical_Class2;
        }

        public String getInclusion_Class() {
            return Inclusion_Class;
        }

        public void setInclusion_Class(String Inclusion_Class) {
            this.Inclusion_Class = Inclusion_Class;
        }

        public String getMedical_Number_Class() {
            return Medical_Number_Class;
        }

        public void setMedical_Number_Class(String Medical_Number_Class) {
            this.Medical_Number_Class = Medical_Number_Class;
        }

        public String getMedical_Action_Logic_Type() {
            return Medical_Action_Logic_Type;
        }

        public void setMedical_Action_Logic_Type(String Medical_Action_Logic_Type) {
            this.Medical_Action_Logic_Type = Medical_Action_Logic_Type;
        }

        public Medical_Action[] getMedical_Action() {
            return Medical_Action;
        }

        public void setMedical_Action(Medical_Action[] Medical_Action) {
            this.Medical_Action = Medical_Action;
        }

        public String[] getReceipt_Comment() {
            return Receipt_Comment;
        }

        public void setReceipt_Comment(String[] Receipt_Comment) {
            this.Receipt_Comment = Receipt_Comment;
        }

    }

    public static class Care_Information {

        private Care_Insurance_Information Care_Insurance_Information;

        private Care_Certification_Information Care_Certification_Information;

        public Care_Insurance_Information getCare_Insurance_Information() {
            return Care_Insurance_Information;
        }

        public void setCare_Insurance_Information(Care_Insurance_Information Care_Insurance_Information) {
            this.Care_Insurance_Information = Care_Insurance_Information;
        }

        public Care_Certification_Information getCare_Certification_Information() {
            return Care_Certification_Information;
        }

        public void setCare_Certification_Information(Care_Certification_Information Care_Certification_Information) {
            this.Care_Certification_Information = Care_Certification_Information;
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

    public static class LastVisit_Date {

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

    public static class Patient_ID {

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

    public static class Low_Income_Information {

        private String Low_Income_Class;

        private String Effective_Period_Class;

        private Effective_Period Effective_Period;

        public String getLow_Income_Class() {
            return Low_Income_Class;
        }

        public void setLow_Income_Class(String Low_Income_Class) {
            this.Low_Income_Class = Low_Income_Class;
        }

        public String getEffective_Period_Class() {
            return Effective_Period_Class;
        }

        public void setEffective_Period_Class(String Effective_Period_Class) {
            this.Effective_Period_Class = Effective_Period_Class;
        }

        public Effective_Period getEffective_Period() {
            return Effective_Period;
        }

        public void setEffective_Period(Effective_Period Effective_Period) {
            this.Effective_Period = Effective_Period;
        }

    }

    public static class Point {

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

    public static class Effective_Period {

        private String Year_Month;

        private String First;

        private String Last;

        public String getYear_Month() {
            return Year_Month;
        }

        public void setYear_Month(String Year_Month) {
            this.Year_Month = Year_Month;
        }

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

    public static class StartDate {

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

    public static class EndDate {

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

    public static class Desease {

        private String Name;

        public String getName() {
            return Name;
        }

        public void setName(String Name) {
            this.Name = Name;
        }

    }

    public static class Medical_Action {

        private String Medication_Code;

        private String Negative_Class;

        private String Medical_Number;

        private String Comparison_Class;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getNegative_Class() {
            return Negative_Class;
        }

        public void setNegative_Class(String Negative_Class) {
            this.Negative_Class = Negative_Class;
        }

        public String getMedical_Number() {
            return Medical_Number;
        }

        public void setMedical_Number(String Medical_Number) {
            this.Medical_Number = Medical_Number;
        }

        public String getComparison_Class() {
            return Comparison_Class;
        }

        public void setComparison_Class(String Comparison_Class) {
            this.Comparison_Class = Comparison_Class;
        }

    }

    public static class Care_Insurance_Information {

        private String Effective_Period_Class;

        private Effective_Period Effective_Period;

        private String Provider_Number;

        public String getEffective_Period_Class() {
            return Effective_Period_Class;
        }

        public void setEffective_Period_Class(String Effective_Period_Class) {
            this.Effective_Period_Class = Effective_Period_Class;
        }

        public Effective_Period getEffective_Period() {
            return Effective_Period;
        }

        public void setEffective_Period(Effective_Period Effective_Period) {
            this.Effective_Period = Effective_Period;
        }

        public String getProvider_Number() {
            return Provider_Number;
        }

        public void setProvider_Number(String Provider_Number) {
            this.Provider_Number = Provider_Number;
        }

    }

    public static class Care_Certification_Information {

        private String Effective_Period_Class;

        private Effective_Period Effective_Period;

        private String Condition_Class;

        public String getEffective_Period_Class() {
            return Effective_Period_Class;
        }

        public void setEffective_Period_Class(String Effective_Period_Class) {
            this.Effective_Period_Class = Effective_Period_Class;
        }

        public Effective_Period getEffective_Period() {
            return Effective_Period;
        }

        public void setEffective_Period(Effective_Period Effective_Period) {
            this.Effective_Period = Effective_Period;
        }

        public String getCondition_Class() {
            return Condition_Class;
        }

        public void setCondition_Class(String Condition_Class) {
            this.Condition_Class = Condition_Class;
        }

    }

}
