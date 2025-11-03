package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_system1001v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_system1001v2res {

    private System1001res system1001res;

    public System1001res getSystem1001res() {
        return system1001res;
    }

    public void setSystem1001res(System1001res system1001res) {
        this.system1001res = system1001res;
    }

    public static class System1001res {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * # 指定された基準日
         */
        private String Base_Date;

        /**
         * # 医療機関情報
         */
        private Medical_Information Medical_Information;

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

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Medical_Information getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(Medical_Information Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

    }

    public static class Medical_Information {

        /**
         * # 都道府県番号
         */
        private String Prefectures_Number;

        /**
         * # 点数表
         */
        private String Point_list;

        /**
         * # 医療機関コード
         */
        private String Institution_Code;

        /**
         * # 医療機関種別
         */
        private String Institution_Speciation;

        /**
         * # 医療機関ID
         */
        private String Institution_Id;

        /**
         * # 医療機関名称
         */
        private String Institution_WholeName;

        /**
         * # 短縮医療機関名称
         */
        private String Short_Institution_WholeName;

        /**
         * # 開設者名称
         */
        private String Establisher_WholeName;

        /**
         * # 管理者名称
         */
        private String Administrator_WholeName;

        /**
         * # 病床数
         */
        private String Hospital_bed_Capacity;

        /**
         * # 病床数（一般）
         */
        private String Hospital_bed_Capacity_General;

        /**
         * # 老人支払区分
         */
        private String Om_Payment_Class;

        private String Om_Payment_Class_Name;

        /**
         * # 旧総合病院
         */
        private String Old_General_Hospital_Class;

        private String Old_General_Hospital_Class_Name;

        /**
         * # 院外処方区分
         */
        private String Outside_Class;

        private String Outside_Class_Name;

        /**
         * # 医療機関コード
         */
        private String Institution_Code_Kanji;

        /**
         * # 分娩機関管理番号
         */
        private String Delivery_Organization_Control_Number;

        /**
         * # 請求書発行フラグ
         */
        private String Print_Invoice_Receipt_Class;

        private String Print_Invoice_Receipt_Class_Name;

        /**
         * # 院外処方せん発行フラグ
         */
        private String Print_Prescription_Class;

        private String Print_Prescription_Class_Name;

        /**
         * # 前回処方表示フラグ
         */
        private String Last_Prescription_Display_Class;

        private String Last_Prescription_Display_Class_Name;

        /**
         * # 薬剤情報発行フラグ
         */
        private String Print_Medicine_Information_Class;

        private String Print_Medicine_Information_Class_Name;

        /**
         * # 診療費明細書発行区分
         */
        private String Print_Statement_Class;

        private String Print_Statement_Class_Name;

        /**
         * # お薬手帳発行フラグ
         */
        private String Print_Medication_Note_Class;

        private String Print_Medication_Note_Class_Name;

        /**
         * # 予約票発行フラグ
         */
        private String Print_Appointment_Form_Class;

        private String Print_Appointment_Form_Class_Name;

        /**
         * # データ作成フラグ
         */
        private String Data_Collection_Creation_Class;

        private String Data_Collection_Creation_Class_Name;

        /**
         * # データ提出方法区分
         */
        private String Data_Collection_Submission_Method_Class;

        private String Data_Collection_Submission_Method_Class_Name;

        /**
         * # データ感染症区分
         */
        private String Orca_Surveillance_Class;

        private String Orca_Surveillance_Class_Name;

        /**
         * # 減免計算対象区分
         */
        private String Reduction_Calculation_Object_Class;

        private String Reduction_Calculation_Object_Class_Name;

        /**
         * # 請求額端数設定（減免有）
         */
        private String Ac_Money_Rounding_Reduction_Class;

        private String Ac_Money_Rounding_Reduction_Class_Name;

        /**
         * # 請求額端数設定（減免無・保険分）
         */
        private Ac_Money_Rounding_No_Reduction_Information Ac_Money_Rounding_No_Reduction_Information;

        /**
         * # 第三者行為（医療費）負担金額計算区分
         */
        private String Third_Party_Money_Calculation_Class;

        private String Third_Party_Money_Calculation_Class_Name;

        /**
         * # 消費税端数設定
         */
        private String Tax_Rounding_Class;

        private String Tax_Rounding_Class_Name;

        /**
         * # 自費保険集計先区分
         */
        private String Self_Insurance_Total_Class;

        private String Self_Insurance_Total_Class_Name;

        /**
         * # 地方公費保険番号タブ区分
         */
        private String Local_Public_Expenses_Insurance_Number_Tab_Class;

        private String Local_Public_Expenses_Insurance_Number_Tab_Class_Name;

        /**
         * # 更正・育成限度額日割計算区分
         */
        private String Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class;

        private String Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name;

        /**
         * # 自費コード端数設定区分
         */
        private String Oe_Rounding_Class;

        private String Oe_Rounding_Class_Name;

        private Address_Information Address_Information;

        public String getPrefectures_Number() {
            return Prefectures_Number;
        }

        public void setPrefectures_Number(String Prefectures_Number) {
            this.Prefectures_Number = Prefectures_Number;
        }

        public String getPoint_list() {
            return Point_list;
        }

        public void setPoint_list(String Point_list) {
            this.Point_list = Point_list;
        }

        public String getInstitution_Code() {
            return Institution_Code;
        }

        public void setInstitution_Code(String Institution_Code) {
            this.Institution_Code = Institution_Code;
        }

        public String getInstitution_Speciation() {
            return Institution_Speciation;
        }

        public void setInstitution_Speciation(String Institution_Speciation) {
            this.Institution_Speciation = Institution_Speciation;
        }

        public String getInstitution_Id() {
            return Institution_Id;
        }

        public void setInstitution_Id(String Institution_Id) {
            this.Institution_Id = Institution_Id;
        }

        public String getInstitution_WholeName() {
            return Institution_WholeName;
        }

        public void setInstitution_WholeName(String Institution_WholeName) {
            this.Institution_WholeName = Institution_WholeName;
        }

        public String getShort_Institution_WholeName() {
            return Short_Institution_WholeName;
        }

        public void setShort_Institution_WholeName(String Short_Institution_WholeName) {
            this.Short_Institution_WholeName = Short_Institution_WholeName;
        }

        public String getEstablisher_WholeName() {
            return Establisher_WholeName;
        }

        public void setEstablisher_WholeName(String Establisher_WholeName) {
            this.Establisher_WholeName = Establisher_WholeName;
        }

        public String getAdministrator_WholeName() {
            return Administrator_WholeName;
        }

        public void setAdministrator_WholeName(String Administrator_WholeName) {
            this.Administrator_WholeName = Administrator_WholeName;
        }

        public String getHospital_bed_Capacity() {
            return Hospital_bed_Capacity;
        }

        public void setHospital_bed_Capacity(String Hospital_bed_Capacity) {
            this.Hospital_bed_Capacity = Hospital_bed_Capacity;
        }

        public String getHospital_bed_Capacity_General() {
            return Hospital_bed_Capacity_General;
        }

        public void setHospital_bed_Capacity_General(String Hospital_bed_Capacity_General) {
            this.Hospital_bed_Capacity_General = Hospital_bed_Capacity_General;
        }

        public String getOm_Payment_Class() {
            return Om_Payment_Class;
        }

        public void setOm_Payment_Class(String Om_Payment_Class) {
            this.Om_Payment_Class = Om_Payment_Class;
        }

        public String getOm_Payment_Class_Name() {
            return Om_Payment_Class_Name;
        }

        public void setOm_Payment_Class_Name(String Om_Payment_Class_Name) {
            this.Om_Payment_Class_Name = Om_Payment_Class_Name;
        }

        public String getOld_General_Hospital_Class() {
            return Old_General_Hospital_Class;
        }

        public void setOld_General_Hospital_Class(String Old_General_Hospital_Class) {
            this.Old_General_Hospital_Class = Old_General_Hospital_Class;
        }

        public String getOld_General_Hospital_Class_Name() {
            return Old_General_Hospital_Class_Name;
        }

        public void setOld_General_Hospital_Class_Name(String Old_General_Hospital_Class_Name) {
            this.Old_General_Hospital_Class_Name = Old_General_Hospital_Class_Name;
        }

        public String getOutside_Class() {
            return Outside_Class;
        }

        public void setOutside_Class(String Outside_Class) {
            this.Outside_Class = Outside_Class;
        }

        public String getOutside_Class_Name() {
            return Outside_Class_Name;
        }

        public void setOutside_Class_Name(String Outside_Class_Name) {
            this.Outside_Class_Name = Outside_Class_Name;
        }

        public String getInstitution_Code_Kanji() {
            return Institution_Code_Kanji;
        }

        public void setInstitution_Code_Kanji(String Institution_Code_Kanji) {
            this.Institution_Code_Kanji = Institution_Code_Kanji;
        }

        public String getDelivery_Organization_Control_Number() {
            return Delivery_Organization_Control_Number;
        }

        public void setDelivery_Organization_Control_Number(String Delivery_Organization_Control_Number) {
            this.Delivery_Organization_Control_Number = Delivery_Organization_Control_Number;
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

        public String getLast_Prescription_Display_Class() {
            return Last_Prescription_Display_Class;
        }

        public void setLast_Prescription_Display_Class(String Last_Prescription_Display_Class) {
            this.Last_Prescription_Display_Class = Last_Prescription_Display_Class;
        }

        public String getLast_Prescription_Display_Class_Name() {
            return Last_Prescription_Display_Class_Name;
        }

        public void setLast_Prescription_Display_Class_Name(String Last_Prescription_Display_Class_Name) {
            this.Last_Prescription_Display_Class_Name = Last_Prescription_Display_Class_Name;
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

        public String getData_Collection_Creation_Class() {
            return Data_Collection_Creation_Class;
        }

        public void setData_Collection_Creation_Class(String Data_Collection_Creation_Class) {
            this.Data_Collection_Creation_Class = Data_Collection_Creation_Class;
        }

        public String getData_Collection_Creation_Class_Name() {
            return Data_Collection_Creation_Class_Name;
        }

        public void setData_Collection_Creation_Class_Name(String Data_Collection_Creation_Class_Name) {
            this.Data_Collection_Creation_Class_Name = Data_Collection_Creation_Class_Name;
        }

        public String getData_Collection_Submission_Method_Class() {
            return Data_Collection_Submission_Method_Class;
        }

        public void setData_Collection_Submission_Method_Class(String Data_Collection_Submission_Method_Class) {
            this.Data_Collection_Submission_Method_Class = Data_Collection_Submission_Method_Class;
        }

        public String getData_Collection_Submission_Method_Class_Name() {
            return Data_Collection_Submission_Method_Class_Name;
        }

        public void setData_Collection_Submission_Method_Class_Name(String Data_Collection_Submission_Method_Class_Name) {
            this.Data_Collection_Submission_Method_Class_Name = Data_Collection_Submission_Method_Class_Name;
        }

        public String getOrca_Surveillance_Class() {
            return Orca_Surveillance_Class;
        }

        public void setOrca_Surveillance_Class(String Orca_Surveillance_Class) {
            this.Orca_Surveillance_Class = Orca_Surveillance_Class;
        }

        public String getOrca_Surveillance_Class_Name() {
            return Orca_Surveillance_Class_Name;
        }

        public void setOrca_Surveillance_Class_Name(String Orca_Surveillance_Class_Name) {
            this.Orca_Surveillance_Class_Name = Orca_Surveillance_Class_Name;
        }

        public String getReduction_Calculation_Object_Class() {
            return Reduction_Calculation_Object_Class;
        }

        public void setReduction_Calculation_Object_Class(String Reduction_Calculation_Object_Class) {
            this.Reduction_Calculation_Object_Class = Reduction_Calculation_Object_Class;
        }

        public String getReduction_Calculation_Object_Class_Name() {
            return Reduction_Calculation_Object_Class_Name;
        }

        public void setReduction_Calculation_Object_Class_Name(String Reduction_Calculation_Object_Class_Name) {
            this.Reduction_Calculation_Object_Class_Name = Reduction_Calculation_Object_Class_Name;
        }

        public String getAc_Money_Rounding_Reduction_Class() {
            return Ac_Money_Rounding_Reduction_Class;
        }

        public void setAc_Money_Rounding_Reduction_Class(String Ac_Money_Rounding_Reduction_Class) {
            this.Ac_Money_Rounding_Reduction_Class = Ac_Money_Rounding_Reduction_Class;
        }

        public String getAc_Money_Rounding_Reduction_Class_Name() {
            return Ac_Money_Rounding_Reduction_Class_Name;
        }

        public void setAc_Money_Rounding_Reduction_Class_Name(String Ac_Money_Rounding_Reduction_Class_Name) {
            this.Ac_Money_Rounding_Reduction_Class_Name = Ac_Money_Rounding_Reduction_Class_Name;
        }

        public Ac_Money_Rounding_No_Reduction_Information getAc_Money_Rounding_No_Reduction_Information() {
            return Ac_Money_Rounding_No_Reduction_Information;
        }

        public void setAc_Money_Rounding_No_Reduction_Information(Ac_Money_Rounding_No_Reduction_Information Ac_Money_Rounding_No_Reduction_Information) {
            this.Ac_Money_Rounding_No_Reduction_Information = Ac_Money_Rounding_No_Reduction_Information;
        }

        public String getThird_Party_Money_Calculation_Class() {
            return Third_Party_Money_Calculation_Class;
        }

        public void setThird_Party_Money_Calculation_Class(String Third_Party_Money_Calculation_Class) {
            this.Third_Party_Money_Calculation_Class = Third_Party_Money_Calculation_Class;
        }

        public String getThird_Party_Money_Calculation_Class_Name() {
            return Third_Party_Money_Calculation_Class_Name;
        }

        public void setThird_Party_Money_Calculation_Class_Name(String Third_Party_Money_Calculation_Class_Name) {
            this.Third_Party_Money_Calculation_Class_Name = Third_Party_Money_Calculation_Class_Name;
        }

        public String getTax_Rounding_Class() {
            return Tax_Rounding_Class;
        }

        public void setTax_Rounding_Class(String Tax_Rounding_Class) {
            this.Tax_Rounding_Class = Tax_Rounding_Class;
        }

        public String getTax_Rounding_Class_Name() {
            return Tax_Rounding_Class_Name;
        }

        public void setTax_Rounding_Class_Name(String Tax_Rounding_Class_Name) {
            this.Tax_Rounding_Class_Name = Tax_Rounding_Class_Name;
        }

        public String getSelf_Insurance_Total_Class() {
            return Self_Insurance_Total_Class;
        }

        public void setSelf_Insurance_Total_Class(String Self_Insurance_Total_Class) {
            this.Self_Insurance_Total_Class = Self_Insurance_Total_Class;
        }

        public String getSelf_Insurance_Total_Class_Name() {
            return Self_Insurance_Total_Class_Name;
        }

        public void setSelf_Insurance_Total_Class_Name(String Self_Insurance_Total_Class_Name) {
            this.Self_Insurance_Total_Class_Name = Self_Insurance_Total_Class_Name;
        }

        public String getLocal_Public_Expenses_Insurance_Number_Tab_Class() {
            return Local_Public_Expenses_Insurance_Number_Tab_Class;
        }

        public void setLocal_Public_Expenses_Insurance_Number_Tab_Class(String Local_Public_Expenses_Insurance_Number_Tab_Class) {
            this.Local_Public_Expenses_Insurance_Number_Tab_Class = Local_Public_Expenses_Insurance_Number_Tab_Class;
        }

        public String getLocal_Public_Expenses_Insurance_Number_Tab_Class_Name() {
            return Local_Public_Expenses_Insurance_Number_Tab_Class_Name;
        }

        public void setLocal_Public_Expenses_Insurance_Number_Tab_Class_Name(String Local_Public_Expenses_Insurance_Number_Tab_Class_Name) {
            this.Local_Public_Expenses_Insurance_Number_Tab_Class_Name = Local_Public_Expenses_Insurance_Number_Tab_Class_Name;
        }

        public String getRehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class() {
            return Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class;
        }

        public void setRehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class(String Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class) {
            this.Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class = Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class;
        }

        public String getRehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name() {
            return Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name;
        }

        public void setRehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name(String Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name) {
            this.Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name = Rehabilitation_Nurture_Credit_Limit_Calculate_Daily_Rate_Class_Name;
        }

        public String getOe_Rounding_Class() {
            return Oe_Rounding_Class;
        }

        public void setOe_Rounding_Class(String Oe_Rounding_Class) {
            this.Oe_Rounding_Class = Oe_Rounding_Class;
        }

        public String getOe_Rounding_Class_Name() {
            return Oe_Rounding_Class_Name;
        }

        public void setOe_Rounding_Class_Name(String Oe_Rounding_Class_Name) {
            this.Oe_Rounding_Class_Name = Oe_Rounding_Class_Name;
        }

        public Address_Information getAddress_Information() {
            return Address_Information;
        }

        public void setAddress_Information(Address_Information Address_Information) {
            this.Address_Information = Address_Information;
        }

    }

    public static class Ac_Money_Rounding_No_Reduction_Information {

        /**
         * # 請求額端数設定医保（減免無・保険分）
         */
        private String Medical_Insurance_Class;

        private String Medical_Insurance_Class_Name;

        /**
         * # 請求額端数設定医保（減免無・自費分）
         */
        private String Medical_Insurance_Oe_Class;

        private String Medical_Insurance_Oe_Class_Name;

        /**
         * # 請求額端数設定労災（減免無・保険分）
         */
        private String Accident_Insurance_Class;

        private String Accident_Insurance_Class_Name;

        /**
         * # 請求額端数設定労災（減免無・自費分）
         */
        private String Accident_Insurance_Oe_Class;

        private String Accident_Insurance_Oe_Class_Name;

        /**
         * # 請求額端数設定自賠責（減免無・保険分）
         */
        private String Liability_Insurance_Class;

        private String Liability_Insurance_Class_Name;

        /**
         * # 請求額端数設定自賠責（減免無・自費分）
         */
        private String Liability_Insurance_Oe_Class;

        private String Liability_Insurance_Oe_Class_Name;

        /**
         * # 請求額端数設定公害（減免無・自費分）
         */
        private String Pollution_Oe_Class;

        private String Pollution_Oe_Class_Name;

        /**
         * # 請求額端数設定第三者行為（減免無・保険分）
         */
        private String Third_Party_Class;

        private String Third_Party_Class_Name;

        /**
         * # 請求額端数設定第三者行為（減免無・自費分）
         */
        private String Third_Party_Oe_Class;

        private String Third_Party_Oe_Class_Name;

        public String getMedical_Insurance_Class() {
            return Medical_Insurance_Class;
        }

        public void setMedical_Insurance_Class(String Medical_Insurance_Class) {
            this.Medical_Insurance_Class = Medical_Insurance_Class;
        }

        public String getMedical_Insurance_Class_Name() {
            return Medical_Insurance_Class_Name;
        }

        public void setMedical_Insurance_Class_Name(String Medical_Insurance_Class_Name) {
            this.Medical_Insurance_Class_Name = Medical_Insurance_Class_Name;
        }

        public String getMedical_Insurance_Oe_Class() {
            return Medical_Insurance_Oe_Class;
        }

        public void setMedical_Insurance_Oe_Class(String Medical_Insurance_Oe_Class) {
            this.Medical_Insurance_Oe_Class = Medical_Insurance_Oe_Class;
        }

        public String getMedical_Insurance_Oe_Class_Name() {
            return Medical_Insurance_Oe_Class_Name;
        }

        public void setMedical_Insurance_Oe_Class_Name(String Medical_Insurance_Oe_Class_Name) {
            this.Medical_Insurance_Oe_Class_Name = Medical_Insurance_Oe_Class_Name;
        }

        public String getAccident_Insurance_Class() {
            return Accident_Insurance_Class;
        }

        public void setAccident_Insurance_Class(String Accident_Insurance_Class) {
            this.Accident_Insurance_Class = Accident_Insurance_Class;
        }

        public String getAccident_Insurance_Class_Name() {
            return Accident_Insurance_Class_Name;
        }

        public void setAccident_Insurance_Class_Name(String Accident_Insurance_Class_Name) {
            this.Accident_Insurance_Class_Name = Accident_Insurance_Class_Name;
        }

        public String getAccident_Insurance_Oe_Class() {
            return Accident_Insurance_Oe_Class;
        }

        public void setAccident_Insurance_Oe_Class(String Accident_Insurance_Oe_Class) {
            this.Accident_Insurance_Oe_Class = Accident_Insurance_Oe_Class;
        }

        public String getAccident_Insurance_Oe_Class_Name() {
            return Accident_Insurance_Oe_Class_Name;
        }

        public void setAccident_Insurance_Oe_Class_Name(String Accident_Insurance_Oe_Class_Name) {
            this.Accident_Insurance_Oe_Class_Name = Accident_Insurance_Oe_Class_Name;
        }

        public String getLiability_Insurance_Class() {
            return Liability_Insurance_Class;
        }

        public void setLiability_Insurance_Class(String Liability_Insurance_Class) {
            this.Liability_Insurance_Class = Liability_Insurance_Class;
        }

        public String getLiability_Insurance_Class_Name() {
            return Liability_Insurance_Class_Name;
        }

        public void setLiability_Insurance_Class_Name(String Liability_Insurance_Class_Name) {
            this.Liability_Insurance_Class_Name = Liability_Insurance_Class_Name;
        }

        public String getLiability_Insurance_Oe_Class() {
            return Liability_Insurance_Oe_Class;
        }

        public void setLiability_Insurance_Oe_Class(String Liability_Insurance_Oe_Class) {
            this.Liability_Insurance_Oe_Class = Liability_Insurance_Oe_Class;
        }

        public String getLiability_Insurance_Oe_Class_Name() {
            return Liability_Insurance_Oe_Class_Name;
        }

        public void setLiability_Insurance_Oe_Class_Name(String Liability_Insurance_Oe_Class_Name) {
            this.Liability_Insurance_Oe_Class_Name = Liability_Insurance_Oe_Class_Name;
        }

        public String getPollution_Oe_Class() {
            return Pollution_Oe_Class;
        }

        public void setPollution_Oe_Class(String Pollution_Oe_Class) {
            this.Pollution_Oe_Class = Pollution_Oe_Class;
        }

        public String getPollution_Oe_Class_Name() {
            return Pollution_Oe_Class_Name;
        }

        public void setPollution_Oe_Class_Name(String Pollution_Oe_Class_Name) {
            this.Pollution_Oe_Class_Name = Pollution_Oe_Class_Name;
        }

        public String getThird_Party_Class() {
            return Third_Party_Class;
        }

        public void setThird_Party_Class(String Third_Party_Class) {
            this.Third_Party_Class = Third_Party_Class;
        }

        public String getThird_Party_Class_Name() {
            return Third_Party_Class_Name;
        }

        public void setThird_Party_Class_Name(String Third_Party_Class_Name) {
            this.Third_Party_Class_Name = Third_Party_Class_Name;
        }

        public String getThird_Party_Oe_Class() {
            return Third_Party_Oe_Class;
        }

        public void setThird_Party_Oe_Class(String Third_Party_Oe_Class) {
            this.Third_Party_Oe_Class = Third_Party_Oe_Class;
        }

        public String getThird_Party_Oe_Class_Name() {
            return Third_Party_Oe_Class_Name;
        }

        public void setThird_Party_Oe_Class_Name(String Third_Party_Oe_Class_Name) {
            this.Third_Party_Oe_Class_Name = Third_Party_Oe_Class_Name;
        }

    }

    public static class Address_Information {

        /**
         * # 所在地
         */
        private String WholeAddress;

        /**
         * # 郵便番号
         */
        private String Address_ZipCode;

        /**
         * # 電話番号
         */
        private String PhoneNumber;

        /**
         * # FAX番号
         */
        private String FaxNumber;

        /**
         * # eメールアドレス
         */
        private String E_mail_Address;

        /**
         * # ホームページアドレス
         */
        private String Homepage_Address;

        public String getWholeAddress() {
            return WholeAddress;
        }

        public void setWholeAddress(String WholeAddress) {
            this.WholeAddress = WholeAddress;
        }

        public String getAddress_ZipCode() {
            return Address_ZipCode;
        }

        public void setAddress_ZipCode(String Address_ZipCode) {
            this.Address_ZipCode = Address_ZipCode;
        }

        public String getPhoneNumber() {
            return PhoneNumber;
        }

        public void setPhoneNumber(String PhoneNumber) {
            this.PhoneNumber = PhoneNumber;
        }

        public String getFaxNumber() {
            return FaxNumber;
        }

        public void setFaxNumber(String FaxNumber) {
            this.FaxNumber = FaxNumber;
        }

        public String getE_mail_Address() {
            return E_mail_Address;
        }

        public void setE_mail_Address(String E_mail_Address) {
            this.E_mail_Address = E_mail_Address;
        }

        public String getHomepage_Address() {
            return Homepage_Address;
        }

        public void setHomepage_Address(String Homepage_Address) {
            this.Homepage_Address = Homepage_Address;
        }

    }

}
