package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalav3res3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalav3res3 {

    private Medicalav3res3 medicalav3res3;

    public Medicalav3res3 getMedicalav3res3() {
        return medicalav3res3;
    }

    public void setMedicalav3res3(Medicalav3res3 medicalav3res3) {
        this.medicalav3res3 = medicalav3res3;
    }

    public static class Medicalav3res3 {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * 診療日付
         */
        private String Perform_Date;

        private String Perform_Time;

        /**
         * 入院日
         */
        private String Admission_Date;

        /**
         * 退院日
         */
        private String Discharge_Date;

        /**
         * 同日再入院区分（連番）
         */
        private String Sequential_Number;

        /**
         * 訂正対象
         */
        private Modify_Information Modify_Information;

        private String Department_Code;

        private String Department_Name;

        /**
         * 主治医
         */
        private String Physician_Code;

        private String Physician_WholeName;

        private Patient_Information Patient_Information;

        /**
         * 診療内容
         */
        private Medical_Information Medical_Information;

        /**
         * メッセージ
         */
        private Medical_Message_Information Medical_Message_Information;

        /**
         * 入院調剤料内容
         */
        private Ad_Dispensing_fee_Information Ad_Dispensing_fee_Information;

        /**
         * 印刷区分
         */
        private Print_Information Print_Information;

        private Data_Id_Information Data_Id_Information;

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

        public String getSequential_Number() {
            return Sequential_Number;
        }

        public void setSequential_Number(String Sequential_Number) {
            this.Sequential_Number = Sequential_Number;
        }

        public Modify_Information getModify_Information() {
            return Modify_Information;
        }

        public void setModify_Information(Modify_Information Modify_Information) {
            this.Modify_Information = Modify_Information;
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

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getPhysician_WholeName() {
            return Physician_WholeName;
        }

        public void setPhysician_WholeName(String Physician_WholeName) {
            this.Physician_WholeName = Physician_WholeName;
        }

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Medical_Message_Information getMedical_Message_Information() {
            return Medical_Message_Information;
        }

        public void setMedical_Message_Information(Medical_Message_Information Medical_Message_Information) {
            this.Medical_Message_Information = Medical_Message_Information;
        }

        public Ad_Dispensing_fee_Information getAd_Dispensing_fee_Information() {
            return Ad_Dispensing_fee_Information;
        }

        public void setAd_Dispensing_fee_Information(Ad_Dispensing_fee_Information Ad_Dispensing_fee_Information) {
            this.Ad_Dispensing_fee_Information = Ad_Dispensing_fee_Information;
        }

        public Print_Information getPrint_Information() {
            return Print_Information;
        }

        public void setPrint_Information(Print_Information Print_Information) {
            this.Print_Information = Print_Information;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Modify_Information {

        private String Modify_Department_Code;

        private String Modify_Insurance_Combination_Number;

        public String getModify_Department_Code() {
            return Modify_Department_Code;
        }

        public void setModify_Department_Code(String Modify_Department_Code) {
            this.Modify_Department_Code = Modify_Department_Code;
        }

        public String getModify_Insurance_Combination_Number() {
            return Modify_Insurance_Combination_Number;
        }

        public void setModify_Insurance_Combination_Number(String Modify_Insurance_Combination_Number) {
            this.Modify_Insurance_Combination_Number = Modify_Insurance_Combination_Number;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private HealthInsurance_Information HealthInsurance_Information;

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

        public HealthInsurance_Information getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

    }

    public static class Medical_Information {

        private Medical_Info[] Medical_Info;

        public Medical_Info[] getMedical_Info() {
            return Medical_Info;
        }

        public void setMedical_Info(Medical_Info[] Medical_Info) {
            this.Medical_Info = Medical_Info;
        }

    }

    public static class Medical_Message_Information {

        private String Medical_Result;

        private String Medical_Result_Message;

        public String getMedical_Result() {
            return Medical_Result;
        }

        public void setMedical_Result(String Medical_Result) {
            this.Medical_Result = Medical_Result;
        }

        public String getMedical_Result_Message() {
            return Medical_Result_Message;
        }

        public void setMedical_Result_Message(String Medical_Result_Message) {
            this.Medical_Result_Message = Medical_Result_Message;
        }

    }

    public static class Ad_Dispensing_fee_Information {

        private Ad_Dispensing_fee_Info[] Ad_Dispensing_fee_Info;

        public Ad_Dispensing_fee_Info[] getAd_Dispensing_fee_Info() {
            return Ad_Dispensing_fee_Info;
        }

        public void setAd_Dispensing_fee_Info(Ad_Dispensing_fee_Info[] Ad_Dispensing_fee_Info) {
            this.Ad_Dispensing_fee_Info = Ad_Dispensing_fee_Info;
        }

    }

    public static class Print_Information {

        /**
         * 処方せん
         */
        private String Print_Prescription_H_Class;

        private String Print_Prescription_H_Name;

        /**
         * 注射せん
         */
        private String Print_Order_Injection_Class;

        private String Print_Order_Injection_Name;

        /**
         * 指示せん
         */
        private String Print_Order_Direction_Class;

        private String Print_Order_Direction_Name;

        /**
         * 印刷ドクター
         */
        private String Print_Physician_Code;

        private String Print_Physician_Code_Name;

        public String getPrint_Prescription_H_Class() {
            return Print_Prescription_H_Class;
        }

        public void setPrint_Prescription_H_Class(String Print_Prescription_H_Class) {
            this.Print_Prescription_H_Class = Print_Prescription_H_Class;
        }

        public String getPrint_Prescription_H_Name() {
            return Print_Prescription_H_Name;
        }

        public void setPrint_Prescription_H_Name(String Print_Prescription_H_Name) {
            this.Print_Prescription_H_Name = Print_Prescription_H_Name;
        }

        public String getPrint_Order_Injection_Class() {
            return Print_Order_Injection_Class;
        }

        public void setPrint_Order_Injection_Class(String Print_Order_Injection_Class) {
            this.Print_Order_Injection_Class = Print_Order_Injection_Class;
        }

        public String getPrint_Order_Injection_Name() {
            return Print_Order_Injection_Name;
        }

        public void setPrint_Order_Injection_Name(String Print_Order_Injection_Name) {
            this.Print_Order_Injection_Name = Print_Order_Injection_Name;
        }

        public String getPrint_Order_Direction_Class() {
            return Print_Order_Direction_Class;
        }

        public void setPrint_Order_Direction_Class(String Print_Order_Direction_Class) {
            this.Print_Order_Direction_Class = Print_Order_Direction_Class;
        }

        public String getPrint_Order_Direction_Name() {
            return Print_Order_Direction_Name;
        }

        public void setPrint_Order_Direction_Name(String Print_Order_Direction_Name) {
            this.Print_Order_Direction_Name = Print_Order_Direction_Name;
        }

        public String getPrint_Physician_Code() {
            return Print_Physician_Code;
        }

        public void setPrint_Physician_Code(String Print_Physician_Code) {
            this.Print_Physician_Code = Print_Physician_Code;
        }

        public String getPrint_Physician_Code_Name() {
            return Print_Physician_Code_Name;
        }

        public void setPrint_Physician_Code_Name(String Print_Physician_Code_Name) {
            this.Print_Physician_Code_Name = Print_Physician_Code_Name;
        }

    }

    public static class Data_Id_Information {

        private String Data_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

    }

    public static class HealthInsurance_Information {

        private String Insurance_Combination_Number;

        private String Insurance_Combination_Rate;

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

        private String HealthInsuredPerson_Assistance_Name;

        private String RelationToInsuredPerson;

        private PublicInsurance_Information[] PublicInsurance_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_Rate() {
            return Insurance_Combination_Rate;
        }

        public void setInsurance_Combination_Rate(String Insurance_Combination_Rate) {
            this.Insurance_Combination_Rate = Insurance_Combination_Rate;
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

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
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

    public static class Medical_Info {

        private String Medical_Class_Group;

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        /**
         * 算定日
         */
        private String Medical_Calendar;

        private String Medical_Point;

        private String Medical_Money;

        private String Medical_Inclusion_Class;

        /**
         * 包括検査の検査数
         */
        private String Medical_Examination_Count;

        private String Medical_Delete_Number;

        private String Medical_Delete_Info;

        private Medication_Info[] Medication_Info;

        public String getMedical_Class_Group() {
            return Medical_Class_Group;
        }

        public void setMedical_Class_Group(String Medical_Class_Group) {
            this.Medical_Class_Group = Medical_Class_Group;
        }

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

        public String getMedical_Calendar() {
            return Medical_Calendar;
        }

        public void setMedical_Calendar(String Medical_Calendar) {
            this.Medical_Calendar = Medical_Calendar;
        }

        public String getMedical_Point() {
            return Medical_Point;
        }

        public void setMedical_Point(String Medical_Point) {
            this.Medical_Point = Medical_Point;
        }

        public String getMedical_Money() {
            return Medical_Money;
        }

        public void setMedical_Money(String Medical_Money) {
            this.Medical_Money = Medical_Money;
        }

        public String getMedical_Inclusion_Class() {
            return Medical_Inclusion_Class;
        }

        public void setMedical_Inclusion_Class(String Medical_Inclusion_Class) {
            this.Medical_Inclusion_Class = Medical_Inclusion_Class;
        }

        public String getMedical_Examination_Count() {
            return Medical_Examination_Count;
        }

        public void setMedical_Examination_Count(String Medical_Examination_Count) {
            this.Medical_Examination_Count = Medical_Examination_Count;
        }

        public String getMedical_Delete_Number() {
            return Medical_Delete_Number;
        }

        public void setMedical_Delete_Number(String Medical_Delete_Number) {
            this.Medical_Delete_Number = Medical_Delete_Number;
        }

        public String getMedical_Delete_Info() {
            return Medical_Delete_Info;
        }

        public void setMedical_Delete_Info(String Medical_Delete_Info) {
            this.Medical_Delete_Info = Medical_Delete_Info;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medication_Info {

        private String Medication_Code;

        private String Medication_Name;

        /**
         * コメント入力内容
         */
        private String Medication_Name_Input_Value;

        private String Medication_Number;

        /**
         * 単位コード
         */
        private String Medication_Unit_Code;

        private String Medication_Unit_Code_Name;

        private String Medication_Money;

        private Medication_Input_Info[] Medication_Input_Info;

        /**
         * フィルム分画数
         */
        private String Medication_Film_Comp_Number;

        private String Medication_Generic;

        private String Medication_Generic_Name;

        private String Medication_Continue;

        private String Medication_Internal_Kinds;

        /**
         * 加算自動算定なし
         */
        private String Medication_No_Addition_Class;

        private String Medication_Auto_Addition;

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

        public String getMedication_Name_Input_Value() {
            return Medication_Name_Input_Value;
        }

        public void setMedication_Name_Input_Value(String Medication_Name_Input_Value) {
            this.Medication_Name_Input_Value = Medication_Name_Input_Value;
        }

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
        }

        public String getMedication_Unit_Code() {
            return Medication_Unit_Code;
        }

        public void setMedication_Unit_Code(String Medication_Unit_Code) {
            this.Medication_Unit_Code = Medication_Unit_Code;
        }

        public String getMedication_Unit_Code_Name() {
            return Medication_Unit_Code_Name;
        }

        public void setMedication_Unit_Code_Name(String Medication_Unit_Code_Name) {
            this.Medication_Unit_Code_Name = Medication_Unit_Code_Name;
        }

        public String getMedication_Money() {
            return Medication_Money;
        }

        public void setMedication_Money(String Medication_Money) {
            this.Medication_Money = Medication_Money;
        }

        public Medication_Input_Info[] getMedication_Input_Info() {
            return Medication_Input_Info;
        }

        public void setMedication_Input_Info(Medication_Input_Info[] Medication_Input_Info) {
            this.Medication_Input_Info = Medication_Input_Info;
        }

        public String getMedication_Film_Comp_Number() {
            return Medication_Film_Comp_Number;
        }

        public void setMedication_Film_Comp_Number(String Medication_Film_Comp_Number) {
            this.Medication_Film_Comp_Number = Medication_Film_Comp_Number;
        }

        public String getMedication_Generic() {
            return Medication_Generic;
        }

        public void setMedication_Generic(String Medication_Generic) {
            this.Medication_Generic = Medication_Generic;
        }

        public String getMedication_Generic_Name() {
            return Medication_Generic_Name;
        }

        public void setMedication_Generic_Name(String Medication_Generic_Name) {
            this.Medication_Generic_Name = Medication_Generic_Name;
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

        public String getMedication_No_Addition_Class() {
            return Medication_No_Addition_Class;
        }

        public void setMedication_No_Addition_Class(String Medication_No_Addition_Class) {
            this.Medication_No_Addition_Class = Medication_No_Addition_Class;
        }

        public String getMedication_Auto_Addition() {
            return Medication_Auto_Addition;
        }

        public void setMedication_Auto_Addition(String Medication_Auto_Addition) {
            this.Medication_Auto_Addition = Medication_Auto_Addition;
        }

    }

    public static class Medication_Input_Info {

        private String Medication_Input_Code;

        public String getMedication_Input_Code() {
            return Medication_Input_Code;
        }

        public void setMedication_Input_Code(String Medication_Input_Code) {
            this.Medication_Input_Code = Medication_Input_Code;
        }

    }

    public static class Ad_Dispensing_fee_Info {

        private String Ad_Department_Code;

        private String Ad_Insurance_Combination_Number;

        private String Ad_Medical_Class_Group;

        private String Ad_Medical_Class;

        private String Ad_Medical_Class_Name;

        private String Ad_Medical_Point_Info;

        /**
         * 算定日
         */
        private String Ad_Medical_Calendar;

        private String Ad_Medical_Inclusion_Class;

        private Ad_Medication_Info[] Ad_Medication_Info;

        public String getAd_Department_Code() {
            return Ad_Department_Code;
        }

        public void setAd_Department_Code(String Ad_Department_Code) {
            this.Ad_Department_Code = Ad_Department_Code;
        }

        public String getAd_Insurance_Combination_Number() {
            return Ad_Insurance_Combination_Number;
        }

        public void setAd_Insurance_Combination_Number(String Ad_Insurance_Combination_Number) {
            this.Ad_Insurance_Combination_Number = Ad_Insurance_Combination_Number;
        }

        public String getAd_Medical_Class_Group() {
            return Ad_Medical_Class_Group;
        }

        public void setAd_Medical_Class_Group(String Ad_Medical_Class_Group) {
            this.Ad_Medical_Class_Group = Ad_Medical_Class_Group;
        }

        public String getAd_Medical_Class() {
            return Ad_Medical_Class;
        }

        public void setAd_Medical_Class(String Ad_Medical_Class) {
            this.Ad_Medical_Class = Ad_Medical_Class;
        }

        public String getAd_Medical_Class_Name() {
            return Ad_Medical_Class_Name;
        }

        public void setAd_Medical_Class_Name(String Ad_Medical_Class_Name) {
            this.Ad_Medical_Class_Name = Ad_Medical_Class_Name;
        }

        public String getAd_Medical_Point_Info() {
            return Ad_Medical_Point_Info;
        }

        public void setAd_Medical_Point_Info(String Ad_Medical_Point_Info) {
            this.Ad_Medical_Point_Info = Ad_Medical_Point_Info;
        }

        public String getAd_Medical_Calendar() {
            return Ad_Medical_Calendar;
        }

        public void setAd_Medical_Calendar(String Ad_Medical_Calendar) {
            this.Ad_Medical_Calendar = Ad_Medical_Calendar;
        }

        public String getAd_Medical_Inclusion_Class() {
            return Ad_Medical_Inclusion_Class;
        }

        public void setAd_Medical_Inclusion_Class(String Ad_Medical_Inclusion_Class) {
            this.Ad_Medical_Inclusion_Class = Ad_Medical_Inclusion_Class;
        }

        public Ad_Medication_Info[] getAd_Medication_Info() {
            return Ad_Medication_Info;
        }

        public void setAd_Medication_Info(Ad_Medication_Info[] Ad_Medication_Info) {
            this.Ad_Medication_Info = Ad_Medication_Info;
        }

    }

    public static class Ad_Medication_Info {

        private String Ad_Medication_Code;

        private String Ad_Medication_Name;

        private String Ad_Medication_Auto_Addition;

        public String getAd_Medication_Code() {
            return Ad_Medication_Code;
        }

        public void setAd_Medication_Code(String Ad_Medication_Code) {
            this.Ad_Medication_Code = Ad_Medication_Code;
        }

        public String getAd_Medication_Name() {
            return Ad_Medication_Name;
        }

        public void setAd_Medication_Name(String Ad_Medication_Name) {
            this.Ad_Medication_Name = Ad_Medication_Name;
        }

        public String getAd_Medication_Auto_Addition() {
            return Ad_Medication_Auto_Addition;
        }

        public void setAd_Medication_Auto_Addition(String Ad_Medication_Auto_Addition) {
            this.Ad_Medication_Auto_Addition = Ad_Medication_Auto_Addition;
        }

    }

}
