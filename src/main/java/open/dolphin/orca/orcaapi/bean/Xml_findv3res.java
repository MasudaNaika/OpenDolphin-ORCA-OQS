package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_findv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_findv3res {

    private Findv3res findv3res;

    public Findv3res getFindv3res() {
        return findv3res;
    }

    public void setFindv3res(Findv3res findv3res) {
        this.findv3res = findv3res;
    }

    public static class Findv3res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Count;

        private Selection Selection;

        private Result[] Result;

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

        public String getCount() {
            return Count;
        }

        public void setCount(String Count) {
            this.Count = Count;
        }

        public Selection getSelection() {
            return Selection;
        }

        public void setSelection(Selection Selection) {
            this.Selection = Selection;
        }

        public Result[] getResult() {
            return Result;
        }

        public void setResult(Result[] Result) {
            this.Result = Result;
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

    public static class Result {

        private String Number;

        private String Patient_ID;

        private String WholeName_inKana;

        private String WholeName;

        private String Sex;

        private String Birth_Date;

        private String Ward_Number;

        private String Ward_Name;

        private String Room_Number;

        private String LastVisit_Date;

        private String PhoneNumber;

        private String ZipCode;

        private String Address1;

        private String Address2;

        private String InOut_Class;

        private String Regional_Partnership_ID;

        private HealthInsurance_Information HealthInsurance_Information;

        private Special_Report_Information[] Special_Report_Information;

        private String Point;

        private Medical_Information Medical_Information;

        public String getNumber() {
            return Number;
        }

        public void setNumber(String Number) {
            this.Number = Number;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getWholeName_inKana() {
            return WholeName_inKana;
        }

        public void setWholeName_inKana(String WholeName_inKana) {
            this.WholeName_inKana = WholeName_inKana;
        }

        public String getWholeName() {
            return WholeName;
        }

        public void setWholeName(String WholeName) {
            this.WholeName = WholeName;
        }

        public String getSex() {
            return Sex;
        }

        public void setSex(String Sex) {
            this.Sex = Sex;
        }

        public String getBirth_Date() {
            return Birth_Date;
        }

        public void setBirth_Date(String Birth_Date) {
            this.Birth_Date = Birth_Date;
        }

        public String getWard_Number() {
            return Ward_Number;
        }

        public void setWard_Number(String Ward_Number) {
            this.Ward_Number = Ward_Number;
        }

        public String getWard_Name() {
            return Ward_Name;
        }

        public void setWard_Name(String Ward_Name) {
            this.Ward_Name = Ward_Name;
        }

        public String getRoom_Number() {
            return Room_Number;
        }

        public void setRoom_Number(String Room_Number) {
            this.Room_Number = Room_Number;
        }

        public String getLastVisit_Date() {
            return LastVisit_Date;
        }

        public void setLastVisit_Date(String LastVisit_Date) {
            this.LastVisit_Date = LastVisit_Date;
        }

        public String getPhoneNumber() {
            return PhoneNumber;
        }

        public void setPhoneNumber(String PhoneNumber) {
            this.PhoneNumber = PhoneNumber;
        }

        public String getZipCode() {
            return ZipCode;
        }

        public void setZipCode(String ZipCode) {
            this.ZipCode = ZipCode;
        }

        public String getAddress1() {
            return Address1;
        }

        public void setAddress1(String Address1) {
            this.Address1 = Address1;
        }

        public String getAddress2() {
            return Address2;
        }

        public void setAddress2(String Address2) {
            this.Address2 = Address2;
        }

        public String getInOut_Class() {
            return InOut_Class;
        }

        public void setInOut_Class(String InOut_Class) {
            this.InOut_Class = InOut_Class;
        }

        public String getRegional_Partnership_ID() {
            return Regional_Partnership_ID;
        }

        public void setRegional_Partnership_ID(String Regional_Partnership_ID) {
            this.Regional_Partnership_ID = Regional_Partnership_ID;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Special_Report_Information[] getSpecial_Report_Information() {
            return Special_Report_Information;
        }

        public void setSpecial_Report_Information(Special_Report_Information[] Special_Report_Information) {
            this.Special_Report_Information = Special_Report_Information;
        }

        public String getPoint() {
            return Point;
        }

        public void setPoint(String Point) {
            this.Point = Point;
        }

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

    }

    public static class HealthInsurance_Information {

        private String InsuranceProvider_Class;

        private String InsuranceProvider_Number;

        private String InsuranceProvider_WholeName;

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

        private PublicInsurance_Information[] PublicInsurance_Information;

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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Special_Report_Information {

        private String Special_Report_Code;

        private String Special_Report;

        public String getSpecial_Report_Code() {
            return Special_Report_Code;
        }

        public void setSpecial_Report_Code(String Special_Report_Code) {
            this.Special_Report_Code = Special_Report_Code;
        }

        public String getSpecial_Report() {
            return Special_Report;
        }

        public void setSpecial_Report(String Special_Report) {
            this.Special_Report = Special_Report;
        }

    }

    public static class Medical_Information {

        private String Medication_Code;

        private String Medication_Name;

        private String Medical_Class_Total_Number;

        private String Medical_Total_Number;

        private String Unit_Code;

        private String Unit_Code_Name;

        private Perform_Date_Information[] Perform_Date_Information;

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

        public String getMedical_Class_Total_Number() {
            return Medical_Class_Total_Number;
        }

        public void setMedical_Class_Total_Number(String Medical_Class_Total_Number) {
            this.Medical_Class_Total_Number = Medical_Class_Total_Number;
        }

        public String getMedical_Total_Number() {
            return Medical_Total_Number;
        }

        public void setMedical_Total_Number(String Medical_Total_Number) {
            this.Medical_Total_Number = Medical_Total_Number;
        }

        public String getUnit_Code() {
            return Unit_Code;
        }

        public void setUnit_Code(String Unit_Code) {
            this.Unit_Code = Unit_Code;
        }

        public String getUnit_Code_Name() {
            return Unit_Code_Name;
        }

        public void setUnit_Code_Name(String Unit_Code_Name) {
            this.Unit_Code_Name = Unit_Code_Name;
        }

        public Perform_Date_Information[] getPerform_Date_Information() {
            return Perform_Date_Information;
        }

        public void setPerform_Date_Information(Perform_Date_Information[] Perform_Date_Information) {
            this.Perform_Date_Information = Perform_Date_Information;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        private String PublicInsurer_Number;

        private String PublicInsuredPerson_Number;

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

    public static class Perform_Date_Information {

        private String Perform_Date;

        private String Medication_Number;

        private String Medical_Class_Number;

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
        }

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

    }

}
