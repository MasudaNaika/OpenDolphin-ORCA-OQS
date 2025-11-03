package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_medicalv2req {

    private Medicalreq medicalreq;

    public Medicalreq getMedicalreq() {
        return medicalreq;
    }

    public void setMedicalreq(Medicalreq medicalreq) {
        this.medicalreq = medicalreq;
    }

    public static class Medicalreq {

        /**
         * リクエスト番号
         */
        private String Request_Number;

        private String InOut;

        private String Patient_ID;

        private String Perform_Date;

        private String Perform_Time;

        private String Medical_Uid;

        private String Admission_Date;

        private Diagnosis_Information Diagnosis_Information;

        /**
         * 処方箋情報
         */
        private Prescription_Information Prescription_Information;

        private String Medical_Push;

        /**
         * 診察料自動算定
         */
        private String Medical_Fee_Auto;

        /**
         * 処方箋情報（リフィル回数）
         */
        private Prescription_Refill_Information[] Prescription_Refill_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getInOut() {
            return InOut;
        }

        public void setInOut(String InOut) {
            this.InOut = InOut;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getPerform_Time() {
            return Perform_Time;
        }

        public void setPerform_Time(String Perform_Time) {
            this.Perform_Time = Perform_Time;
        }

        public String getMedical_Uid() {
            return Medical_Uid;
        }

        public void setMedical_Uid(String Medical_Uid) {
            this.Medical_Uid = Medical_Uid;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public Diagnosis_Information getDiagnosis_Information() {
            return Diagnosis_Information;
        }

        public void setDiagnosis_Information(Diagnosis_Information Diagnosis_Information) {
            this.Diagnosis_Information = Diagnosis_Information;
        }

        public Prescription_Information getPrescription_Information() {
            return Prescription_Information;
        }

        public void setPrescription_Information(Prescription_Information Prescription_Information) {
            this.Prescription_Information = Prescription_Information;
        }

        public String getMedical_Push() {
            return Medical_Push;
        }

        public void setMedical_Push(String Medical_Push) {
            this.Medical_Push = Medical_Push;
        }

        public String getMedical_Fee_Auto() {
            return Medical_Fee_Auto;
        }

        public void setMedical_Fee_Auto(String Medical_Fee_Auto) {
            this.Medical_Fee_Auto = Medical_Fee_Auto;
        }

        public Prescription_Refill_Information[] getPrescription_Refill_Information() {
            return Prescription_Refill_Information;
        }

        public void setPrescription_Refill_Information(Prescription_Refill_Information[] Prescription_Refill_Information) {
            this.Prescription_Refill_Information = Prescription_Refill_Information;
        }

    }

    public static class Diagnosis_Information {

        private String Department_Code;

        private String Physician_Code;

        private HealthInsurance_Information HealthInsurance_Information;

        private Medical_Information[] Medical_Information;

        private Disease_Information[] Disease_Information;

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public Medical_Information[] getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information[] Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Disease_Information[] getDisease_Information() {
            return Disease_Information;
        }

        public void setDisease_Information(Disease_Information[] Disease_Information) {
            this.Disease_Information = Disease_Information;
        }

    }

    public static class Prescription_Information {

        private String PrescriptionIssueSelect;

        private String PrescriptionId;

        private String AccessCode;

        private String Refill_Number;

        private String Refill_Class_Number;

        private Prescription_Comment[] Prescription_Comment;

        public String getPrescriptionIssueSelect() {
            return PrescriptionIssueSelect;
        }

        public void setPrescriptionIssueSelect(String PrescriptionIssueSelect) {
            this.PrescriptionIssueSelect = PrescriptionIssueSelect;
        }

        public String getPrescriptionId() {
            return PrescriptionId;
        }

        public void setPrescriptionId(String PrescriptionId) {
            this.PrescriptionId = PrescriptionId;
        }

        public String getAccessCode() {
            return AccessCode;
        }

        public void setAccessCode(String AccessCode) {
            this.AccessCode = AccessCode;
        }

        public String getRefill_Number() {
            return Refill_Number;
        }

        public void setRefill_Number(String Refill_Number) {
            this.Refill_Number = Refill_Number;
        }

        public String getRefill_Class_Number() {
            return Refill_Class_Number;
        }

        public void setRefill_Class_Number(String Refill_Class_Number) {
            this.Refill_Class_Number = Refill_Class_Number;
        }

        public Prescription_Comment[] getPrescription_Comment() {
            return Prescription_Comment;
        }

        public void setPrescription_Comment(Prescription_Comment[] Prescription_Comment) {
            this.Prescription_Comment = Prescription_Comment;
        }

    }

    public static class Prescription_Refill_Information {

        private String PrescriptionIssueSelect;

        private String PrescriptionId;

        private String AccessCode;

        private String Refill_Number;

        private String Refill_Class_Number;

        private Prescription_Comment[] Prescription_Comment;

        public String getPrescriptionIssueSelect() {
            return PrescriptionIssueSelect;
        }

        public void setPrescriptionIssueSelect(String PrescriptionIssueSelect) {
            this.PrescriptionIssueSelect = PrescriptionIssueSelect;
        }

        public String getPrescriptionId() {
            return PrescriptionId;
        }

        public void setPrescriptionId(String PrescriptionId) {
            this.PrescriptionId = PrescriptionId;
        }

        public String getAccessCode() {
            return AccessCode;
        }

        public void setAccessCode(String AccessCode) {
            this.AccessCode = AccessCode;
        }

        public String getRefill_Number() {
            return Refill_Number;
        }

        public void setRefill_Number(String Refill_Number) {
            this.Refill_Number = Refill_Number;
        }

        public String getRefill_Class_Number() {
            return Refill_Class_Number;
        }

        public void setRefill_Class_Number(String Refill_Class_Number) {
            this.Refill_Class_Number = Refill_Class_Number;
        }

        public Prescription_Comment[] getPrescription_Comment() {
            return Prescription_Comment;
        }

        public void setPrescription_Comment(Prescription_Comment[] Prescription_Comment) {
            this.Prescription_Comment = Prescription_Comment;
        }

    }

    public static class HealthInsurance_Information {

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

        private String HealthInsuredPerson_Continuation;

        private String HealthInsuredPerson_Assistance;

        private String RelationToInsuredPerson;

        private String HealthInsuredPerson_WholeName;

        private String Certificate_StartDate;

        private String Certificate_ExpiredDate;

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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class Medical_Information {

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private Medication_info[] Medication_info;

        public String getMedical_Class() {
            return Medical_Class;
        }

        public void setMedical_Class(String Medical_Class) {
            this.Medical_Class = Medical_Class;
        }

        public String getMedical_Class_Name() {
            return Medical_Class_Name;
        }

        public void setMedical_Class_Name(String Medical_Class_Name) {
            this.Medical_Class_Name = Medical_Class_Name;
        }

        public String getMedical_Class_Number() {
            return Medical_Class_Number;
        }

        public void setMedical_Class_Number(String Medical_Class_Number) {
            this.Medical_Class_Number = Medical_Class_Number;
        }

        public Medication_info[] getMedication_info() {
            return Medication_info;
        }

        public void setMedication_info(Medication_info[] Medication_info) {
            this.Medication_info = Medication_info;
        }

    }

    public static class Disease_Information {

        private String Disease_Code;

        private String Disease_InOut;

        private String Disease_Name;

        private Disease_Single[] Disease_Single;

        private Disease_Supplement Disease_Supplement;

        private String Disease_Category;

        private String Disease_SuspectedFlag;

        private String Disease_StartDate;

        private String Disease_EndDate;

        private String Disease_OutCome;

        public String getDisease_Code() {
            return Disease_Code;
        }

        public void setDisease_Code(String Disease_Code) {
            this.Disease_Code = Disease_Code;
        }

        public String getDisease_InOut() {
            return Disease_InOut;
        }

        public void setDisease_InOut(String Disease_InOut) {
            this.Disease_InOut = Disease_InOut;
        }

        public String getDisease_Name() {
            return Disease_Name;
        }

        public void setDisease_Name(String Disease_Name) {
            this.Disease_Name = Disease_Name;
        }

        public Disease_Single[] getDisease_Single() {
            return Disease_Single;
        }

        public void setDisease_Single(Disease_Single[] Disease_Single) {
            this.Disease_Single = Disease_Single;
        }

        public Disease_Supplement getDisease_Supplement() {
            return Disease_Supplement;
        }

        public void setDisease_Supplement(Disease_Supplement Disease_Supplement) {
            this.Disease_Supplement = Disease_Supplement;
        }

        public String getDisease_Category() {
            return Disease_Category;
        }

        public void setDisease_Category(String Disease_Category) {
            this.Disease_Category = Disease_Category;
        }

        public String getDisease_SuspectedFlag() {
            return Disease_SuspectedFlag;
        }

        public void setDisease_SuspectedFlag(String Disease_SuspectedFlag) {
            this.Disease_SuspectedFlag = Disease_SuspectedFlag;
        }

        public String getDisease_StartDate() {
            return Disease_StartDate;
        }

        public void setDisease_StartDate(String Disease_StartDate) {
            this.Disease_StartDate = Disease_StartDate;
        }

        public String getDisease_EndDate() {
            return Disease_EndDate;
        }

        public void setDisease_EndDate(String Disease_EndDate) {
            this.Disease_EndDate = Disease_EndDate;
        }

        public String getDisease_OutCome() {
            return Disease_OutCome;
        }

        public void setDisease_OutCome(String Disease_OutCome) {
            this.Disease_OutCome = Disease_OutCome;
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

    public static class Medication_info {

        private String Medication_Code;

        /**
         * 標準用法コード
         */
        private String Medication_Usage_Code;

        private String Medication_Name;

        private String Medication_Number;

        private String Medication_Generic_Flg;

        private String Medication_Continue;

        private String Medication_Internal_Kinds;

        public String getMedication_Code() {
            return Medication_Code;
        }

        public void setMedication_Code(String Medication_Code) {
            this.Medication_Code = Medication_Code;
        }

        public String getMedication_Usage_Code() {
            return Medication_Usage_Code;
        }

        public void setMedication_Usage_Code(String Medication_Usage_Code) {
            this.Medication_Usage_Code = Medication_Usage_Code;
        }

        public String getMedication_Name() {
            return Medication_Name;
        }

        public void setMedication_Name(String Medication_Name) {
            this.Medication_Name = Medication_Name;
        }

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
        }

        public String getMedication_Generic_Flg() {
            return Medication_Generic_Flg;
        }

        public void setMedication_Generic_Flg(String Medication_Generic_Flg) {
            this.Medication_Generic_Flg = Medication_Generic_Flg;
        }

        public String getMedication_Continue() {
            return Medication_Continue;
        }

        public void setMedication_Continue(String Medication_Continue) {
            this.Medication_Continue = Medication_Continue;
        }

        public String getMedication_Internal_Kinds() {
            return Medication_Internal_Kinds;
        }

        public void setMedication_Internal_Kinds(String Medication_Internal_Kinds) {
            this.Medication_Internal_Kinds = Medication_Internal_Kinds;
        }

    }

    public static class Disease_Single {

        private String Disease_Single_Code;

        private String Disease_Single_Name;

        public String getDisease_Single_Code() {
            return Disease_Single_Code;
        }

        public void setDisease_Single_Code(String Disease_Single_Code) {
            this.Disease_Single_Code = Disease_Single_Code;
        }

        public String getDisease_Single_Name() {
            return Disease_Single_Name;
        }

        public void setDisease_Single_Name(String Disease_Single_Name) {
            this.Disease_Single_Name = Disease_Single_Name;
        }

    }

    public static class Disease_Supplement {

        private String Disease_Scode1;

        private String Disease_Scode2;

        private String Disease_Scode3;

        private String Disease_Sname;

        public String getDisease_Scode1() {
            return Disease_Scode1;
        }

        public void setDisease_Scode1(String Disease_Scode1) {
            this.Disease_Scode1 = Disease_Scode1;
        }

        public String getDisease_Scode2() {
            return Disease_Scode2;
        }

        public void setDisease_Scode2(String Disease_Scode2) {
            this.Disease_Scode2 = Disease_Scode2;
        }

        public String getDisease_Scode3() {
            return Disease_Scode3;
        }

        public void setDisease_Scode3(String Disease_Scode3) {
            this.Disease_Scode3 = Disease_Scode3;
        }

        public String getDisease_Sname() {
            return Disease_Sname;
        }

        public void setDisease_Sname(String Disease_Sname) {
            this.Disease_Sname = Disease_Sname;
        }

    }

    public static class Prescription_Comment {

        private String Medicine_Name;

        private String Medicine_Comment;

        public String getMedicine_Name() {
            return Medicine_Name;
        }

        public void setMedicine_Name(String Medicine_Name) {
            this.Medicine_Name = Medicine_Name;
        }

        public String getMedicine_Comment() {
            return Medicine_Comment;
        }

        public void setMedicine_Comment(String Medicine_Comment) {
            this.Medicine_Comment = Medicine_Comment;
        }

    }

}
