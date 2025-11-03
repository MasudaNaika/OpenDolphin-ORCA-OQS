package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res2.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res2 {

    private Medicalv3res2 medicalv3res2;

    public Medicalv3res2 getMedicalv3res2() {
        return medicalv3res2;
    }

    public void setMedicalv3res2(Medicalv3res2 medicalv3res2) {
        this.medicalv3res2 = medicalv3res2;
    }

    public static class Medicalv3res2 {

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
         * 確認選択あり
         */
        private String Medical_Select_Flag;

        /**
         * 伝票番号
         */
        private String Invoice_Number;

        private String Department_Code;

        private String Department_Name;

        private String Physician_Code;

        private String Physician_WholeName;

        /**
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * 送信内容
         */
        private String Medical_Req_OffTime;

        private Medical_Req_Information Medical_Req_Information;

        /**
         * メッセージ
         */
        private Medical_Req_Message_Information Medical_Req_Message_Information;

        /**
         * 診療内容
         */
        private Medical_Information Medical_Information;

        private Data_Id_Information Data_Id_Information;

        /**
         * メッセージ
         */
        private Medical_Message_Information Medical_Message_Information;

        /**
         * 確認メッセージ
         */
        private Medical_Select_Information Medical_Select_Information;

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

        public String getMedical_Select_Flag() {
            return Medical_Select_Flag;
        }

        public void setMedical_Select_Flag(String Medical_Select_Flag) {
            this.Medical_Select_Flag = Medical_Select_Flag;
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

        public String getMedical_Req_OffTime() {
            return Medical_Req_OffTime;
        }

        public void setMedical_Req_OffTime(String Medical_Req_OffTime) {
            this.Medical_Req_OffTime = Medical_Req_OffTime;
        }

        public Medical_Req_Information getMedical_Req_Information() {
            return Medical_Req_Information;
        }

        public void setMedical_Req_Information(Medical_Req_Information Medical_Req_Information) {
            this.Medical_Req_Information = Medical_Req_Information;
        }

        public Medical_Req_Message_Information getMedical_Req_Message_Information() {
            return Medical_Req_Message_Information;
        }

        public void setMedical_Req_Message_Information(Medical_Req_Message_Information Medical_Req_Message_Information) {
            this.Medical_Req_Message_Information = Medical_Req_Message_Information;
        }

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public Data_Id_Information getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

        public Medical_Message_Information getMedical_Message_Information() {
            return Medical_Message_Information;
        }

        public void setMedical_Message_Information(Medical_Message_Information Medical_Message_Information) {
            this.Medical_Message_Information = Medical_Message_Information;
        }

        public Medical_Select_Information getMedical_Select_Information() {
            return Medical_Select_Information;
        }

        public void setMedical_Select_Information(Medical_Select_Information Medical_Select_Information) {
            this.Medical_Select_Information = Medical_Select_Information;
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

    public static class Medical_Req_Information {

        private Medical_Req_Info[] Medical_Req_Info;

        public Medical_Req_Info[] getMedical_Req_Info() {
            return Medical_Req_Info;
        }

        public void setMedical_Req_Info(Medical_Req_Info[] Medical_Req_Info) {
            this.Medical_Req_Info = Medical_Req_Info;
        }

    }

    public static class Medical_Req_Message_Information {

        private Medical_Req_Message_Info[] Medical_Req_Message_Info;

        public Medical_Req_Message_Info[] getMedical_Req_Message_Info() {
            return Medical_Req_Message_Info;
        }

        public void setMedical_Req_Message_Info(Medical_Req_Message_Info[] Medical_Req_Message_Info) {
            this.Medical_Req_Message_Info = Medical_Req_Message_Info;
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

    public static class Data_Id_Information {

        private String Data_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

    }

    public static class Medical_Message_Information {

        private String Medical_Result;

        private String Medical_Result_Message1;

        private String Medical_Result_Message2;

        private String Medical_Position;

        private String Medical_Item_Position;

        private String Medical_Result_Code;

        private Medical_Warning_Info[] Medical_Warning_Info;

        public String getMedical_Result() {
            return Medical_Result;
        }

        public void setMedical_Result(String Medical_Result) {
            this.Medical_Result = Medical_Result;
        }

        public String getMedical_Result_Message1() {
            return Medical_Result_Message1;
        }

        public void setMedical_Result_Message1(String Medical_Result_Message1) {
            this.Medical_Result_Message1 = Medical_Result_Message1;
        }

        public String getMedical_Result_Message2() {
            return Medical_Result_Message2;
        }

        public void setMedical_Result_Message2(String Medical_Result_Message2) {
            this.Medical_Result_Message2 = Medical_Result_Message2;
        }

        public String getMedical_Position() {
            return Medical_Position;
        }

        public void setMedical_Position(String Medical_Position) {
            this.Medical_Position = Medical_Position;
        }

        public String getMedical_Item_Position() {
            return Medical_Item_Position;
        }

        public void setMedical_Item_Position(String Medical_Item_Position) {
            this.Medical_Item_Position = Medical_Item_Position;
        }

        public String getMedical_Result_Code() {
            return Medical_Result_Code;
        }

        public void setMedical_Result_Code(String Medical_Result_Code) {
            this.Medical_Result_Code = Medical_Result_Code;
        }

        public Medical_Warning_Info[] getMedical_Warning_Info() {
            return Medical_Warning_Info;
        }

        public void setMedical_Warning_Info(Medical_Warning_Info[] Medical_Warning_Info) {
            this.Medical_Warning_Info = Medical_Warning_Info;
        }

    }

    public static class Medical_Select_Information {

        private String Medical_Select;

        private String Medical_Select_Message;

        public String getMedical_Select() {
            return Medical_Select;
        }

        public void setMedical_Select(String Medical_Select) {
            this.Medical_Select = Medical_Select;
        }

        public String getMedical_Select_Message() {
            return Medical_Select_Message;
        }

        public void setMedical_Select_Message(String Medical_Select_Message) {
            this.Medical_Select_Message = Medical_Select_Message;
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

        private String Rate_Outpatient;

        private String Money_Outpatient;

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

    }

    public static class Medical_Req_Info {

        /**
         * 複数科・保険組合せ切替
         */
        private Medication_Req_Change_Info Medication_Req_Change_Info;

        private String Medical_Req_Class;

        private String Medical_Req_Class_Name;

        private String Medical_Req_Class_Number;

        private Medication_Req_Info[] Medication_Req_Info;

        public Medication_Req_Change_Info getMedication_Req_Change_Info() {
            return Medication_Req_Change_Info;
        }

        public void setMedication_Req_Change_Info(Medication_Req_Change_Info Medication_Req_Change_Info) {
            this.Medication_Req_Change_Info = Medication_Req_Change_Info;
        }

        public String getMedical_Req_Class() {
            return Medical_Req_Class;
        }

        public void setMedical_Req_Class(String Medical_Req_Class) {
            this.Medical_Req_Class = Medical_Req_Class;
        }

        public String getMedical_Req_Class_Name() {
            return Medical_Req_Class_Name;
        }

        public void setMedical_Req_Class_Name(String Medical_Req_Class_Name) {
            this.Medical_Req_Class_Name = Medical_Req_Class_Name;
        }

        public String getMedical_Req_Class_Number() {
            return Medical_Req_Class_Number;
        }

        public void setMedical_Req_Class_Number(String Medical_Req_Class_Number) {
            this.Medical_Req_Class_Number = Medical_Req_Class_Number;
        }

        public Medication_Req_Info[] getMedication_Req_Info() {
            return Medication_Req_Info;
        }

        public void setMedication_Req_Info(Medication_Req_Info[] Medication_Req_Info) {
            this.Medication_Req_Info = Medication_Req_Info;
        }

    }

    public static class Medication_Req_Change_Info {

        private String Change_Req_Mode;

        private String Change_Req_Insurance_Combination_Number;

        private String Change_Req_Department_Code;

        private String Change_Req_Physician_Code;

        public String getChange_Req_Mode() {
            return Change_Req_Mode;
        }

        public void setChange_Req_Mode(String Change_Req_Mode) {
            this.Change_Req_Mode = Change_Req_Mode;
        }

        public String getChange_Req_Insurance_Combination_Number() {
            return Change_Req_Insurance_Combination_Number;
        }

        public void setChange_Req_Insurance_Combination_Number(String Change_Req_Insurance_Combination_Number) {
            this.Change_Req_Insurance_Combination_Number = Change_Req_Insurance_Combination_Number;
        }

        public String getChange_Req_Department_Code() {
            return Change_Req_Department_Code;
        }

        public void setChange_Req_Department_Code(String Change_Req_Department_Code) {
            this.Change_Req_Department_Code = Change_Req_Department_Code;
        }

        public String getChange_Req_Physician_Code() {
            return Change_Req_Physician_Code;
        }

        public void setChange_Req_Physician_Code(String Change_Req_Physician_Code) {
            this.Change_Req_Physician_Code = Change_Req_Physician_Code;
        }

    }

    public static class Medication_Req_Info {

        private String Medication_Req_Code;

        private String Medication_Req_Name;

        private String Medication_Req_Number;

        private String Medication_Req_Money;

        private Medication_Req_Input_Info[] Medication_Req_Input_Info;

        /**
         * フィルム分画数
         */
        private String Medication_Req_Film_Comp_Number;

        private String Medication_Req_Continue;

        private String Medication_Req_Internal_Kinds;

        /**
         * 加算自動算定なし
         */
        private String Medication_Req_No_Addition_Class;

        private String Medication_Req_Auto_Addition;

        public String getMedication_Req_Code() {
            return Medication_Req_Code;
        }

        public void setMedication_Req_Code(String Medication_Req_Code) {
            this.Medication_Req_Code = Medication_Req_Code;
        }

        public String getMedication_Req_Name() {
            return Medication_Req_Name;
        }

        public void setMedication_Req_Name(String Medication_Req_Name) {
            this.Medication_Req_Name = Medication_Req_Name;
        }

        public String getMedication_Req_Number() {
            return Medication_Req_Number;
        }

        public void setMedication_Req_Number(String Medication_Req_Number) {
            this.Medication_Req_Number = Medication_Req_Number;
        }

        public String getMedication_Req_Money() {
            return Medication_Req_Money;
        }

        public void setMedication_Req_Money(String Medication_Req_Money) {
            this.Medication_Req_Money = Medication_Req_Money;
        }

        public Medication_Req_Input_Info[] getMedication_Req_Input_Info() {
            return Medication_Req_Input_Info;
        }

        public void setMedication_Req_Input_Info(Medication_Req_Input_Info[] Medication_Req_Input_Info) {
            this.Medication_Req_Input_Info = Medication_Req_Input_Info;
        }

        public String getMedication_Req_Film_Comp_Number() {
            return Medication_Req_Film_Comp_Number;
        }

        public void setMedication_Req_Film_Comp_Number(String Medication_Req_Film_Comp_Number) {
            this.Medication_Req_Film_Comp_Number = Medication_Req_Film_Comp_Number;
        }

        public String getMedication_Req_Continue() {
            return Medication_Req_Continue;
        }

        public void setMedication_Req_Continue(String Medication_Req_Continue) {
            this.Medication_Req_Continue = Medication_Req_Continue;
        }

        public String getMedication_Req_Internal_Kinds() {
            return Medication_Req_Internal_Kinds;
        }

        public void setMedication_Req_Internal_Kinds(String Medication_Req_Internal_Kinds) {
            this.Medication_Req_Internal_Kinds = Medication_Req_Internal_Kinds;
        }

        public String getMedication_Req_No_Addition_Class() {
            return Medication_Req_No_Addition_Class;
        }

        public void setMedication_Req_No_Addition_Class(String Medication_Req_No_Addition_Class) {
            this.Medication_Req_No_Addition_Class = Medication_Req_No_Addition_Class;
        }

        public String getMedication_Req_Auto_Addition() {
            return Medication_Req_Auto_Addition;
        }

        public void setMedication_Req_Auto_Addition(String Medication_Req_Auto_Addition) {
            this.Medication_Req_Auto_Addition = Medication_Req_Auto_Addition;
        }

    }

    public static class Medication_Req_Input_Info {

        private String Medication_Req_Input_Code;

        public String getMedication_Req_Input_Code() {
            return Medication_Req_Input_Code;
        }

        public void setMedication_Req_Input_Code(String Medication_Req_Input_Code) {
            this.Medication_Req_Input_Code = Medication_Req_Input_Code;
        }

    }

    public static class Medical_Req_Message_Info {

        private String Medical_Req_Result;

        private String Medical_Req_Result_Message;

        private String Medical_Req_Position;

        private String Medical_Req_Item_Position;

        public String getMedical_Req_Result() {
            return Medical_Req_Result;
        }

        public void setMedical_Req_Result(String Medical_Req_Result) {
            this.Medical_Req_Result = Medical_Req_Result;
        }

        public String getMedical_Req_Result_Message() {
            return Medical_Req_Result_Message;
        }

        public void setMedical_Req_Result_Message(String Medical_Req_Result_Message) {
            this.Medical_Req_Result_Message = Medical_Req_Result_Message;
        }

        public String getMedical_Req_Position() {
            return Medical_Req_Position;
        }

        public void setMedical_Req_Position(String Medical_Req_Position) {
            this.Medical_Req_Position = Medical_Req_Position;
        }

        public String getMedical_Req_Item_Position() {
            return Medical_Req_Item_Position;
        }

        public void setMedical_Req_Item_Position(String Medical_Req_Item_Position) {
            this.Medical_Req_Item_Position = Medical_Req_Item_Position;
        }

    }

    public static class Medical_Info {

        /**
         * 複数科・保険組合せ切替
         */
        private Medication_Change_Info Medication_Change_Info;

        private String Medical_Class_Group;

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private String Medical_Point;

        private String Medical_Money;

        private String Medical_Inclusion_Class;

        /**
         * 包括検査の検査数
         */
        private String Medical_Examination_Count;

        /**
         * 長期収載品選定療養点数
         */
        private String Patient_Choice_Point;

        /**
         * 長期収載品選定療養特別料金（税込）
         */
        private String Patient_Choice_Money;

        /**
         * 剤削除可能連番
         */
        private String Medical_Delete_Number;

        private Medication_Info[] Medication_Info;

        public Medication_Change_Info getMedication_Change_Info() {
            return Medication_Change_Info;
        }

        public void setMedication_Change_Info(Medication_Change_Info Medication_Change_Info) {
            this.Medication_Change_Info = Medication_Change_Info;
        }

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

        public String getPatient_Choice_Point() {
            return Patient_Choice_Point;
        }

        public void setPatient_Choice_Point(String Patient_Choice_Point) {
            this.Patient_Choice_Point = Patient_Choice_Point;
        }

        public String getPatient_Choice_Money() {
            return Patient_Choice_Money;
        }

        public void setPatient_Choice_Money(String Patient_Choice_Money) {
            this.Patient_Choice_Money = Patient_Choice_Money;
        }

        public String getMedical_Delete_Number() {
            return Medical_Delete_Number;
        }

        public void setMedical_Delete_Number(String Medical_Delete_Number) {
            this.Medical_Delete_Number = Medical_Delete_Number;
        }

        public Medication_Info[] getMedication_Info() {
            return Medication_Info;
        }

        public void setMedication_Info(Medication_Info[] Medication_Info) {
            this.Medication_Info = Medication_Info;
        }

    }

    public static class Medication_Change_Info {

        private String Change_Mode;

        private String Change_Insurance_Combination_Number;

        private String Change_InsuranceProvider_WholeName;

        private Change_PublicInsurance_Information[] Change_PublicInsurance_Information;

        private String Change_Department_Code;

        private String Change_Department_Code_Name;

        private String Change_Physician_Code;

        private String Change_Physician_Code_Name;

        public String getChange_Mode() {
            return Change_Mode;
        }

        public void setChange_Mode(String Change_Mode) {
            this.Change_Mode = Change_Mode;
        }

        public String getChange_Insurance_Combination_Number() {
            return Change_Insurance_Combination_Number;
        }

        public void setChange_Insurance_Combination_Number(String Change_Insurance_Combination_Number) {
            this.Change_Insurance_Combination_Number = Change_Insurance_Combination_Number;
        }

        public String getChange_InsuranceProvider_WholeName() {
            return Change_InsuranceProvider_WholeName;
        }

        public void setChange_InsuranceProvider_WholeName(String Change_InsuranceProvider_WholeName) {
            this.Change_InsuranceProvider_WholeName = Change_InsuranceProvider_WholeName;
        }

        public Change_PublicInsurance_Information[] getChange_PublicInsurance_Information() {
            return Change_PublicInsurance_Information;
        }

        public void setChange_PublicInsurance_Information(Change_PublicInsurance_Information[] Change_PublicInsurance_Information) {
            this.Change_PublicInsurance_Information = Change_PublicInsurance_Information;
        }

        public String getChange_Department_Code() {
            return Change_Department_Code;
        }

        public void setChange_Department_Code(String Change_Department_Code) {
            this.Change_Department_Code = Change_Department_Code;
        }

        public String getChange_Department_Code_Name() {
            return Change_Department_Code_Name;
        }

        public void setChange_Department_Code_Name(String Change_Department_Code_Name) {
            this.Change_Department_Code_Name = Change_Department_Code_Name;
        }

        public String getChange_Physician_Code() {
            return Change_Physician_Code;
        }

        public void setChange_Physician_Code(String Change_Physician_Code) {
            this.Change_Physician_Code = Change_Physician_Code;
        }

        public String getChange_Physician_Code_Name() {
            return Change_Physician_Code_Name;
        }

        public void setChange_Physician_Code_Name(String Change_Physician_Code_Name) {
            this.Change_Physician_Code_Name = Change_Physician_Code_Name;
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

    public static class Change_PublicInsurance_Information {

        private String Change_PublicInsurance_Name;

        public String getChange_PublicInsurance_Name() {
            return Change_PublicInsurance_Name;
        }

        public void setChange_PublicInsurance_Name(String Change_PublicInsurance_Name) {
            this.Change_PublicInsurance_Name = Change_PublicInsurance_Name;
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

    public static class Medical_Warning_Info {

        private String Medical_Warning;

        private String Medical_Warning_Message1;

        private String Medical_Warning_Message2;

        private String Medical_Warning_Position;

        private String Medical_Warning_Item_Position;

        private String Medical_Warning_Code;

        public String getMedical_Warning() {
            return Medical_Warning;
        }

        public void setMedical_Warning(String Medical_Warning) {
            this.Medical_Warning = Medical_Warning;
        }

        public String getMedical_Warning_Message1() {
            return Medical_Warning_Message1;
        }

        public void setMedical_Warning_Message1(String Medical_Warning_Message1) {
            this.Medical_Warning_Message1 = Medical_Warning_Message1;
        }

        public String getMedical_Warning_Message2() {
            return Medical_Warning_Message2;
        }

        public void setMedical_Warning_Message2(String Medical_Warning_Message2) {
            this.Medical_Warning_Message2 = Medical_Warning_Message2;
        }

        public String getMedical_Warning_Position() {
            return Medical_Warning_Position;
        }

        public void setMedical_Warning_Position(String Medical_Warning_Position) {
            this.Medical_Warning_Position = Medical_Warning_Position;
        }

        public String getMedical_Warning_Item_Position() {
            return Medical_Warning_Item_Position;
        }

        public void setMedical_Warning_Item_Position(String Medical_Warning_Item_Position) {
            this.Medical_Warning_Item_Position = Medical_Warning_Item_Position;
        }

        public String getMedical_Warning_Code() {
            return Medical_Warning_Code;
        }

        public void setMedical_Warning_Code(String Medical_Warning_Code) {
            this.Medical_Warning_Code = Medical_Warning_Code;
        }

    }

}
