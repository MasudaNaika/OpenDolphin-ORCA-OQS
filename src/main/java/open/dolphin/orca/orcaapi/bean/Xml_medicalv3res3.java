package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res3.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res3 {

    private Medicalv3res3 medicalv3res3;

    public Medicalv3res3 getMedicalv3res3() {
        return medicalv3res3;
    }

    public void setMedicalv3res3(Medicalv3res3 medicalv3res3) {
        this.medicalv3res3 = medicalv3res3;
    }

    public static class Medicalv3res3 {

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

        private String Base_Date;

        private String Department_Code;

        private String Department_Name;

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
         * 伝票番号
         */
        private String Invoice_Number;

        /**
         * !!!!!
         * 送信調整金情報
         */
        private In_Cd_Information In_Cd_Information;

        /**
         * !!!!!
         * 収納情報
         */
        private Cd_Information Cd_Information;

        /**
         * !!!!!
         * 複数科・保険組合せ情報
         */
        private Cd_Sub_Information2 Cd_Sub_Information2;

        /**
         * !!!!!
         * 発行区分
         */
        private Print_Order_Information Print_Order_Information;

        /**
         * !!!!!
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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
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

        public String getInvoice_Number() {
            return Invoice_Number;
        }

        public void setInvoice_Number(String Invoice_Number) {
            this.Invoice_Number = Invoice_Number;
        }

        public In_Cd_Information getIn_Cd_Information() {
            return In_Cd_Information;
        }

        public void setIn_Cd_Information(In_Cd_Information In_Cd_Information) {
            this.In_Cd_Information = In_Cd_Information;
        }

        public Cd_Information getCd_Information() {
            return Cd_Information;
        }

        public void setCd_Information(Cd_Information Cd_Information) {
            this.Cd_Information = Cd_Information;
        }

        public Cd_Sub_Information2 getCd_Sub_Information2() {
            return Cd_Sub_Information2;
        }

        public void setCd_Sub_Information2(Cd_Sub_Information2 Cd_Sub_Information2) {
            this.Cd_Sub_Information2 = Cd_Sub_Information2;
        }

        public Print_Order_Information getPrint_Order_Information() {
            return Print_Order_Information;
        }

        public void setPrint_Order_Information(Print_Order_Information Print_Order_Information) {
            this.Print_Order_Information = Print_Order_Information;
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

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        /**
         * 保険組合せ情報
         */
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

    public static class In_Cd_Information {

        private In_Change_Info[] In_Change_Info;

        private String In_Ad_Money1;

        private String In_Ad_Money2;

        private String In_Ic_Money;

        private String In_Re_Money;

        public In_Change_Info[] getIn_Change_Info() {
            return In_Change_Info;
        }

        public void setIn_Change_Info(In_Change_Info[] In_Change_Info) {
            this.In_Change_Info = In_Change_Info;
        }

        public String getIn_Ad_Money1() {
            return In_Ad_Money1;
        }

        public void setIn_Ad_Money1(String In_Ad_Money1) {
            this.In_Ad_Money1 = In_Ad_Money1;
        }

        public String getIn_Ad_Money2() {
            return In_Ad_Money2;
        }

        public void setIn_Ad_Money2(String In_Ad_Money2) {
            this.In_Ad_Money2 = In_Ad_Money2;
        }

        public String getIn_Ic_Money() {
            return In_Ic_Money;
        }

        public void setIn_Ic_Money(String In_Ic_Money) {
            this.In_Ic_Money = In_Ic_Money;
        }

        public String getIn_Re_Money() {
            return In_Re_Money;
        }

        public void setIn_Re_Money(String In_Re_Money) {
            this.In_Re_Money = In_Re_Money;
        }

    }

    public static class Cd_Information {

        private String Ic_Code;

        private String Ic_Code_Name;

        /**
         * 入金取り扱い区分
         */
        private String Ic_Request_Code;

        private String Ic_Request_Code_Name;

        /**
         * 今回請求額合計
         */
        private String Total_Ac_Money;

        /**
         * 今回入金合計
         */
        private String Total_Ic_Money;

        /**
         * 今回返金合計
         */
        private String Total_Re_Money;

        /**
         * 今回入金額上限
         */
        private String Max_Ac_Money;

        private Cd_Information2 Cd_Information2;

        /**
         * 減免情報
         */
        private Discount_Information Discount_Information;

        private Old_Total_Information Old_Total_Information;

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

        public String getIc_Request_Code() {
            return Ic_Request_Code;
        }

        public void setIc_Request_Code(String Ic_Request_Code) {
            this.Ic_Request_Code = Ic_Request_Code;
        }

        public String getIc_Request_Code_Name() {
            return Ic_Request_Code_Name;
        }

        public void setIc_Request_Code_Name(String Ic_Request_Code_Name) {
            this.Ic_Request_Code_Name = Ic_Request_Code_Name;
        }

        public String getTotal_Ac_Money() {
            return Total_Ac_Money;
        }

        public void setTotal_Ac_Money(String Total_Ac_Money) {
            this.Total_Ac_Money = Total_Ac_Money;
        }

        public String getTotal_Ic_Money() {
            return Total_Ic_Money;
        }

        public void setTotal_Ic_Money(String Total_Ic_Money) {
            this.Total_Ic_Money = Total_Ic_Money;
        }

        public String getTotal_Re_Money() {
            return Total_Re_Money;
        }

        public void setTotal_Re_Money(String Total_Re_Money) {
            this.Total_Re_Money = Total_Re_Money;
        }

        public String getMax_Ac_Money() {
            return Max_Ac_Money;
        }

        public void setMax_Ac_Money(String Max_Ac_Money) {
            this.Max_Ac_Money = Max_Ac_Money;
        }

        public Cd_Information2 getCd_Information2() {
            return Cd_Information2;
        }

        public void setCd_Information2(Cd_Information2 Cd_Information2) {
            this.Cd_Information2 = Cd_Information2;
        }

        public Discount_Information getDiscount_Information() {
            return Discount_Information;
        }

        public void setDiscount_Information(Discount_Information Discount_Information) {
            this.Discount_Information = Discount_Information;
        }

        public Old_Total_Information getOld_Total_Information() {
            return Old_Total_Information;
        }

        public void setOld_Total_Information(Old_Total_Information Old_Total_Information) {
            this.Old_Total_Information = Old_Total_Information;
        }

    }

    public static class Cd_Sub_Information2 {

        private Cd_Sub_Info2[] Cd_Sub_Info2;

        public Cd_Sub_Info2[] getCd_Sub_Info2() {
            return Cd_Sub_Info2;
        }

        public void setCd_Sub_Info2(Cd_Sub_Info2[] Cd_Sub_Info2) {
            this.Cd_Sub_Info2 = Cd_Sub_Info2;
        }

    }

    public static class Print_Order_Information {

        /**
         * 請求書明細書発行区分
         */
        private String Order_Invoice_Receipt_Class;

        private String Order_Invoice_Receipt_Class_Name;

        public String getOrder_Invoice_Receipt_Class() {
            return Order_Invoice_Receipt_Class;
        }

        public void setOrder_Invoice_Receipt_Class(String Order_Invoice_Receipt_Class) {
            this.Order_Invoice_Receipt_Class = Order_Invoice_Receipt_Class;
        }

        public String getOrder_Invoice_Receipt_Class_Name() {
            return Order_Invoice_Receipt_Class_Name;
        }

        public void setOrder_Invoice_Receipt_Class_Name(String Order_Invoice_Receipt_Class_Name) {
            this.Order_Invoice_Receipt_Class_Name = Order_Invoice_Receipt_Class_Name;
        }

    }

    public static class Print_Information {

        private String Print_Prescription_Class;

        private String Print_Prescription_Class_Name;

        private String Print_Invoice_Receipt_Class;

        private String Print_Invoice_Receipt_Class_Name;

        private String Print_Statement_Class;

        private String Print_Statement_Class_Name;

        private String Print_Medicine_Information_Class;

        private String Print_Medicine_Information_Class_Name;

        private String Print_Medication_Note_Class;

        private String Print_Medication_Note_Class_Name;

        private String Print_Appointment_Form_Class;

        private String Print_Appointment_Form_Class_Name;

        public String getPrint_Prescription_Class() {
            return Print_Prescription_Class;
        }

        public void setPrint_Prescription_Class(String Print_Prescription_Class) {
            this.Print_Prescription_Class = Print_Prescription_Class;
        }

        public String getPrint_Prescription_Class_Name() {
            return Print_Prescription_Class_Name;
        }

        public void setPrint_Prescription_Class_Name(String Print_Prescription_Class_Name) {
            this.Print_Prescription_Class_Name = Print_Prescription_Class_Name;
        }

        public String getPrint_Invoice_Receipt_Class() {
            return Print_Invoice_Receipt_Class;
        }

        public void setPrint_Invoice_Receipt_Class(String Print_Invoice_Receipt_Class) {
            this.Print_Invoice_Receipt_Class = Print_Invoice_Receipt_Class;
        }

        public String getPrint_Invoice_Receipt_Class_Name() {
            return Print_Invoice_Receipt_Class_Name;
        }

        public void setPrint_Invoice_Receipt_Class_Name(String Print_Invoice_Receipt_Class_Name) {
            this.Print_Invoice_Receipt_Class_Name = Print_Invoice_Receipt_Class_Name;
        }

        public String getPrint_Statement_Class() {
            return Print_Statement_Class;
        }

        public void setPrint_Statement_Class(String Print_Statement_Class) {
            this.Print_Statement_Class = Print_Statement_Class;
        }

        public String getPrint_Statement_Class_Name() {
            return Print_Statement_Class_Name;
        }

        public void setPrint_Statement_Class_Name(String Print_Statement_Class_Name) {
            this.Print_Statement_Class_Name = Print_Statement_Class_Name;
        }

        public String getPrint_Medicine_Information_Class() {
            return Print_Medicine_Information_Class;
        }

        public void setPrint_Medicine_Information_Class(String Print_Medicine_Information_Class) {
            this.Print_Medicine_Information_Class = Print_Medicine_Information_Class;
        }

        public String getPrint_Medicine_Information_Class_Name() {
            return Print_Medicine_Information_Class_Name;
        }

        public void setPrint_Medicine_Information_Class_Name(String Print_Medicine_Information_Class_Name) {
            this.Print_Medicine_Information_Class_Name = Print_Medicine_Information_Class_Name;
        }

        public String getPrint_Medication_Note_Class() {
            return Print_Medication_Note_Class;
        }

        public void setPrint_Medication_Note_Class(String Print_Medication_Note_Class) {
            this.Print_Medication_Note_Class = Print_Medication_Note_Class;
        }

        public String getPrint_Medication_Note_Class_Name() {
            return Print_Medication_Note_Class_Name;
        }

        public void setPrint_Medication_Note_Class_Name(String Print_Medication_Note_Class_Name) {
            this.Print_Medication_Note_Class_Name = Print_Medication_Note_Class_Name;
        }

        public String getPrint_Appointment_Form_Class() {
            return Print_Appointment_Form_Class;
        }

        public void setPrint_Appointment_Form_Class(String Print_Appointment_Form_Class) {
            this.Print_Appointment_Form_Class = Print_Appointment_Form_Class;
        }

        public String getPrint_Appointment_Form_Class_Name() {
            return Print_Appointment_Form_Class_Name;
        }

        public void setPrint_Appointment_Form_Class_Name(String Print_Appointment_Form_Class_Name) {
            this.Print_Appointment_Form_Class_Name = Print_Appointment_Form_Class_Name;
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

    public static class Medical_Info {

        /**
         * !!!!!
         * 複数科・保険組合せ切替
         */
        private Medication_Change_Info Medication_Change_Info;

        /**
         * !!!!!
         */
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

        private String Medical_Delete_Number;

        private String Medical_Delete_Info;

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

    public static class In_Change_Info {

        /**
         * 複数科・保険組合せ情報
         */
        private String In_Insurance_Combination_Number;

        private String In_Department_Code;

        private String In_Cd_Ic_Money;

        private String In_Cd_Ad_Money1;

        private String In_Cd_Ad_Money2;

        public String getIn_Insurance_Combination_Number() {
            return In_Insurance_Combination_Number;
        }

        public void setIn_Insurance_Combination_Number(String In_Insurance_Combination_Number) {
            this.In_Insurance_Combination_Number = In_Insurance_Combination_Number;
        }

        public String getIn_Department_Code() {
            return In_Department_Code;
        }

        public void setIn_Department_Code(String In_Department_Code) {
            this.In_Department_Code = In_Department_Code;
        }

        public String getIn_Cd_Ic_Money() {
            return In_Cd_Ic_Money;
        }

        public void setIn_Cd_Ic_Money(String In_Cd_Ic_Money) {
            this.In_Cd_Ic_Money = In_Cd_Ic_Money;
        }

        public String getIn_Cd_Ad_Money1() {
            return In_Cd_Ad_Money1;
        }

        public void setIn_Cd_Ad_Money1(String In_Cd_Ad_Money1) {
            this.In_Cd_Ad_Money1 = In_Cd_Ad_Money1;
        }

        public String getIn_Cd_Ad_Money2() {
            return In_Cd_Ad_Money2;
        }

        public void setIn_Cd_Ad_Money2(String In_Cd_Ad_Money2) {
            this.In_Cd_Ad_Money2 = In_Cd_Ad_Money2;
        }

    }

    public static class Cd_Information2 {

        /**
         * !!!!!
         * 診療科・保険組合せ番号
         */
        private String Insurance_Combination_Number;

        private String Insurance_Combination_Name;

        private String Department_Code;

        private String Department_Code_Name;

        /**
         * !!!!!
         * 今回入金額
         */
        private String Ic_Money;

        private String Ad_Money1;

        private String Ad_Money2;

        /**
         * 今回請求額
         */
        private String Ac_Money;

        /**
         * 返金額
         */
        private String Re_Money;

        private Cd_Ac_Information Cd_Ac_Information;

        /**
         * 請求点数情報
         */
        private Ac_Point_Information Ac_Point_Information;

        /**
         * 自費明細
         */
        private Oe_Etc_Information Oe_Etc_Information;

        /**
         * 訂正前情報
         */
        private Old_Money_Information Old_Money_Information;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getInsurance_Combination_Name() {
            return Insurance_Combination_Name;
        }

        public void setInsurance_Combination_Name(String Insurance_Combination_Name) {
            this.Insurance_Combination_Name = Insurance_Combination_Name;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Code_Name() {
            return Department_Code_Name;
        }

        public void setDepartment_Code_Name(String Department_Code_Name) {
            this.Department_Code_Name = Department_Code_Name;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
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

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getRe_Money() {
            return Re_Money;
        }

        public void setRe_Money(String Re_Money) {
            this.Re_Money = Re_Money;
        }

        public Cd_Ac_Information getCd_Ac_Information() {
            return Cd_Ac_Information;
        }

        public void setCd_Ac_Information(Cd_Ac_Information Cd_Ac_Information) {
            this.Cd_Ac_Information = Cd_Ac_Information;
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

        public Old_Money_Information getOld_Money_Information() {
            return Old_Money_Information;
        }

        public void setOld_Money_Information(Old_Money_Information Old_Money_Information) {
            this.Old_Money_Information = Old_Money_Information;
        }

    }

    public static class Discount_Information {

        private String Discount_Name;

        public String getDiscount_Name() {
            return Discount_Name;
        }

        public void setDiscount_Name(String Discount_Name) {
            this.Discount_Name = Discount_Name;
        }

    }

    public static class Old_Total_Information {

        /**
         * 前回までの未収金
         */
        private String Old_Total_Re_Money;

        /**
         * 前回までの過入金
         */
        private String Old_Total_Ov_Money;

        public String getOld_Total_Re_Money() {
            return Old_Total_Re_Money;
        }

        public void setOld_Total_Re_Money(String Old_Total_Re_Money) {
            this.Old_Total_Re_Money = Old_Total_Re_Money;
        }

        public String getOld_Total_Ov_Money() {
            return Old_Total_Ov_Money;
        }

        public void setOld_Total_Ov_Money(String Old_Total_Ov_Money) {
            this.Old_Total_Ov_Money = Old_Total_Ov_Money;
        }

    }

    public static class Cd_Ac_Information {

        private String Ai_Money;

        private String Oe_Money;

        private String Dg_Smoney;

        private String Om_Smoney;

        private String Pi_Smoney;

        private String Lsi_Total_Money;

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

        public String getLsi_Total_Money() {
            return Lsi_Total_Money;
        }

        public void setLsi_Total_Money(String Lsi_Total_Money) {
            this.Lsi_Total_Money = Lsi_Total_Money;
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

    public static class Oe_Etc_Information {

        private Oe_Etc_Detail[] Oe_Etc_Detail;

        /**
         * 自費消費税額（再計）
         */
        private String Tax_In_Oe_Etc_Ttl_Money_Taxable;

        public Oe_Etc_Detail[] getOe_Etc_Detail() {
            return Oe_Etc_Detail;
        }

        public void setOe_Etc_Detail(Oe_Etc_Detail[] Oe_Etc_Detail) {
            this.Oe_Etc_Detail = Oe_Etc_Detail;
        }

        public String getTax_In_Oe_Etc_Ttl_Money_Taxable() {
            return Tax_In_Oe_Etc_Ttl_Money_Taxable;
        }

        public void setTax_In_Oe_Etc_Ttl_Money_Taxable(String Tax_In_Oe_Etc_Ttl_Money_Taxable) {
            this.Tax_In_Oe_Etc_Ttl_Money_Taxable = Tax_In_Oe_Etc_Ttl_Money_Taxable;
        }

    }

    public static class Old_Money_Information {

        private String Old_Ic_Money;

        private String Old_Ac_Money;

        private String Old_Ad_Money1;

        private String Old_Ad_Money2;

        public String getOld_Ic_Money() {
            return Old_Ic_Money;
        }

        public void setOld_Ic_Money(String Old_Ic_Money) {
            this.Old_Ic_Money = Old_Ic_Money;
        }

        public String getOld_Ac_Money() {
            return Old_Ac_Money;
        }

        public void setOld_Ac_Money(String Old_Ac_Money) {
            this.Old_Ac_Money = Old_Ac_Money;
        }

        public String getOld_Ad_Money1() {
            return Old_Ad_Money1;
        }

        public void setOld_Ad_Money1(String Old_Ad_Money1) {
            this.Old_Ad_Money1 = Old_Ad_Money1;
        }

        public String getOld_Ad_Money2() {
            return Old_Ad_Money2;
        }

        public void setOld_Ad_Money2(String Old_Ad_Money2) {
            this.Old_Ad_Money2 = Old_Ad_Money2;
        }

    }

    public static class Ac_Point_Detail {

        private String Ac_Point_Name;

        private String Ac_Point;

        private String Me_Money;

        public String getAc_Point_Name() {
            return Ac_Point_Name;
        }

        public void setAc_Point_Name(String Ac_Point_Name) {
            this.Ac_Point_Name = Ac_Point_Name;
        }

        public String getAc_Point() {
            return Ac_Point;
        }

        public void setAc_Point(String Ac_Point) {
            this.Ac_Point = Ac_Point;
        }

        public String getMe_Money() {
            return Me_Money;
        }

        public void setMe_Money(String Me_Money) {
            this.Me_Money = Me_Money;
        }

    }

    public static class Oe_Etc_Detail {

        private String Oe_Etc_Name;

        private String Oe_Etc_Money_Non_Taxable;

        private String Oe_Etc_Money_Taxable;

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

    public static class Cd_Sub_Info2 {

        private Sub_Change_Info Sub_Change_Info;

        /**
         * 今回入金額
         */
        private String Ic_Money;

        private String Ad_Money1;

        private String Ad_Money2;

        /**
         * 今回請求額
         */
        private String Ac_Money;

        /**
         * 返金額
         */
        private String Re_Money;

        private Cd_Ac_Information Cd_Ac_Information;

        /**
         * 請求点数情報
         */
        private Ac_Point_Information Ac_Point_Information;

        /**
         * 自費明細
         */
        private Oe_Etc_Information Oe_Etc_Information;

        /**
         * 訂正前情報
         */
        private Old_Money_Information Old_Money_Information;

        /**
         * まとめ入力差額
         */
        private Grp_Money_Information Grp_Money_Information;

        public Sub_Change_Info getSub_Change_Info() {
            return Sub_Change_Info;
        }

        public void setSub_Change_Info(Sub_Change_Info Sub_Change_Info) {
            this.Sub_Change_Info = Sub_Change_Info;
        }

        public String getIc_Money() {
            return Ic_Money;
        }

        public void setIc_Money(String Ic_Money) {
            this.Ic_Money = Ic_Money;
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

        public String getAc_Money() {
            return Ac_Money;
        }

        public void setAc_Money(String Ac_Money) {
            this.Ac_Money = Ac_Money;
        }

        public String getRe_Money() {
            return Re_Money;
        }

        public void setRe_Money(String Re_Money) {
            this.Re_Money = Re_Money;
        }

        public Cd_Ac_Information getCd_Ac_Information() {
            return Cd_Ac_Information;
        }

        public void setCd_Ac_Information(Cd_Ac_Information Cd_Ac_Information) {
            this.Cd_Ac_Information = Cd_Ac_Information;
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

        public Old_Money_Information getOld_Money_Information() {
            return Old_Money_Information;
        }

        public void setOld_Money_Information(Old_Money_Information Old_Money_Information) {
            this.Old_Money_Information = Old_Money_Information;
        }

        public Grp_Money_Information getGrp_Money_Information() {
            return Grp_Money_Information;
        }

        public void setGrp_Money_Information(Grp_Money_Information Grp_Money_Information) {
            this.Grp_Money_Information = Grp_Money_Information;
        }

    }

    public static class Sub_Change_Info {

        /**
         * 複数科・保険組合せ情報
         */
        private String Insurance_Combination_Number;

        private String Department_Code;

        private String Department_Code_Name;

        private String Physician_Code;

        /**
         * 伝票番号
         */
        private String Sub_Invoice_Number;

        public String getInsurance_Combination_Number() {
            return Insurance_Combination_Number;
        }

        public void setInsurance_Combination_Number(String Insurance_Combination_Number) {
            this.Insurance_Combination_Number = Insurance_Combination_Number;
        }

        public String getDepartment_Code() {
            return Department_Code;
        }

        public void setDepartment_Code(String Department_Code) {
            this.Department_Code = Department_Code;
        }

        public String getDepartment_Code_Name() {
            return Department_Code_Name;
        }

        public void setDepartment_Code_Name(String Department_Code_Name) {
            this.Department_Code_Name = Department_Code_Name;
        }

        public String getPhysician_Code() {
            return Physician_Code;
        }

        public void setPhysician_Code(String Physician_Code) {
            this.Physician_Code = Physician_Code;
        }

        public String getSub_Invoice_Number() {
            return Sub_Invoice_Number;
        }

        public void setSub_Invoice_Number(String Sub_Invoice_Number) {
            this.Sub_Invoice_Number = Sub_Invoice_Number;
        }

    }

    public static class Grp_Money_Information {

        private String Grp_SGK_Money;

        public String getGrp_SGK_Money() {
            return Grp_SGK_Money;
        }

        public void setGrp_SGK_Money(String Grp_SGK_Money) {
            this.Grp_SGK_Money = Grp_SGK_Money;
        }

    }

}
