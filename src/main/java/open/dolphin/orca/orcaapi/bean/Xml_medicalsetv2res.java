package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalsetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalsetv2res {

    private Medicalsetres medicalsetres;

    public Medicalsetres getMedicalsetres() {
        return medicalsetres;
    }

    public void setMedicalsetres(Medicalsetres medicalsetres) {
        this.medicalsetres = medicalsetres;
    }

    public static class Medicalsetres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        /**
         * セット情報
         */
        private String Base_Date;

        private String Set_Code;

        private String Set_Code_Name;

        private String Start_Date;

        private String Ende_Date;

        /**
         * セット内容
         */
        private Medical_Information Medical_Information;

        /**
         * メッセージ
         */
        private Medical_Message_Information Medical_Message_Information;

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

        public String getSet_Code() {
            return Set_Code;
        }

        public void setSet_Code(String Set_Code) {
            this.Set_Code = Set_Code;
        }

        public String getSet_Code_Name() {
            return Set_Code_Name;
        }

        public void setSet_Code_Name(String Set_Code_Name) {
            this.Set_Code_Name = Set_Code_Name;
        }

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getEnde_Date() {
            return Ende_Date;
        }

        public void setEnde_Date(String Ende_Date) {
            this.Ende_Date = Ende_Date;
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

        private Medical_Message_Info[] Medical_Message_Info;

        private Medical_Warning_Info[] Medical_Warning_Info;

        public Medical_Message_Info[] getMedical_Message_Info() {
            return Medical_Message_Info;
        }

        public void setMedical_Message_Info(Medical_Message_Info[] Medical_Message_Info) {
            this.Medical_Message_Info = Medical_Message_Info;
        }

        public Medical_Warning_Info[] getMedical_Warning_Info() {
            return Medical_Warning_Info;
        }

        public void setMedical_Warning_Info(Medical_Warning_Info[] Medical_Warning_Info) {
            this.Medical_Warning_Info = Medical_Warning_Info;
        }

    }

    public static class Medical_Info {

        private String Medical_Class;

        private String Medical_Class_Name;

        private String Medical_Class_Number;

        private Medication_Info[] Medication_Info;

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

        private String Medication_Number;

        private String Medication_Money;

        private Medication_Input_Info[] Medication_Input_Info;

        private String Medication_Continue;

        private String Medication_Internal_Kinds;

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

        public String getMedication_Number() {
            return Medication_Number;
        }

        public void setMedication_Number(String Medication_Number) {
            this.Medication_Number = Medication_Number;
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

    public static class Medication_Input_Info {

        private String Medication_Input_Code;

        public String getMedication_Input_Code() {
            return Medication_Input_Code;
        }

        public void setMedication_Input_Code(String Medication_Input_Code) {
            this.Medication_Input_Code = Medication_Input_Code;
        }

    }

    public static class Medical_Message_Info {

        private String Medical_Result;

        private String Medical_Result_Message1;

        private String Medical_Result_Message2;

        private String Medical_Position;

        private String Medical_Item_Position;

        private String Medical_Result_Code;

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
