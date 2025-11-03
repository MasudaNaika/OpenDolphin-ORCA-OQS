package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalv3res5.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalv3res5 {

    private Medicalv3res5 medicalv3res5;

    public Medicalv3res5 getMedicalv3res5() {
        return medicalv3res5;
    }

    public void setMedicalv3res5(Medicalv3res5 medicalv3res5) {
        this.medicalv3res5 = medicalv3res5;
    }

    public static class Medicalv3res5 {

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
         * 患者情報
         */
        private Patient_Information Patient_Information;

        /**
         * リハビリ等開始日リスト
         */
        private Perform_Information[] Perform_Information;

        /**
         * 選択算定履歴
         */
        private Select_Perform_Information Select_Perform_Information;

        /**
         * リハビリコメント内容
         */
        private Rehabilitation_Comment_Information Rehabilitation_Comment_Information;

        /**
         * リハビリ等開始日未登録リスト
         */
        private Not_Set_Perform_Information[] Not_Set_Perform_Information;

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

        public Patient_Information getPatient_Information() {
            return Patient_Information;
        }

        public void setPatient_Information(Patient_Information Patient_Information) {
            this.Patient_Information = Patient_Information;
        }

        public Perform_Information[] getPerform_Information() {
            return Perform_Information;
        }

        public void setPerform_Information(Perform_Information[] Perform_Information) {
            this.Perform_Information = Perform_Information;
        }

        public Select_Perform_Information getSelect_Perform_Information() {
            return Select_Perform_Information;
        }

        public void setSelect_Perform_Information(Select_Perform_Information Select_Perform_Information) {
            this.Select_Perform_Information = Select_Perform_Information;
        }

        public Rehabilitation_Comment_Information getRehabilitation_Comment_Information() {
            return Rehabilitation_Comment_Information;
        }

        public void setRehabilitation_Comment_Information(Rehabilitation_Comment_Information Rehabilitation_Comment_Information) {
            this.Rehabilitation_Comment_Information = Rehabilitation_Comment_Information;
        }

        public Not_Set_Perform_Information[] getNot_Set_Perform_Information() {
            return Not_Set_Perform_Information;
        }

        public void setNot_Set_Perform_Information(Not_Set_Perform_Information[] Not_Set_Perform_Information) {
            this.Not_Set_Perform_Information = Not_Set_Perform_Information;
        }

    }

    public static class Patient_Information {

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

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

    }

    public static class Perform_Information {

        /**
         * 開始日予約コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 算定年月
         */
        private String Perform_Date;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 保険組合せ番号名称
         */
        private String Insurance_Combination_Name;

        /**
         * 算定日
         */
        private Perform_Day_Info[] Perform_Day_Info;

        /**
         * 登録区分１
         */
        private String Perform_Code1;

        /**
         * コメント登録区分２
         */
        private String Perform_Code2;

        /**
         * 終了日
         */
        private String Perform_End_Date;

        /**
         * 終了日登録区分２
         */
        private String Perform_Code3;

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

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

        public Perform_Day_Info[] getPerform_Day_Info() {
            return Perform_Day_Info;
        }

        public void setPerform_Day_Info(Perform_Day_Info[] Perform_Day_Info) {
            this.Perform_Day_Info = Perform_Day_Info;
        }

        public String getPerform_Code1() {
            return Perform_Code1;
        }

        public void setPerform_Code1(String Perform_Code1) {
            this.Perform_Code1 = Perform_Code1;
        }

        public String getPerform_Code2() {
            return Perform_Code2;
        }

        public void setPerform_Code2(String Perform_Code2) {
            this.Perform_Code2 = Perform_Code2;
        }

        public String getPerform_End_Date() {
            return Perform_End_Date;
        }

        public void setPerform_End_Date(String Perform_End_Date) {
            this.Perform_End_Date = Perform_End_Date;
        }

        public String getPerform_Code3() {
            return Perform_Code3;
        }

        public void setPerform_Code3(String Perform_Code3) {
            this.Perform_Code3 = Perform_Code3;
        }

    }

    public static class Select_Perform_Information {

        /**
         * 処理区分
         */
        private String Perform_Mode;

        /**
         * 開始日予約コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 算定年月
         */
        private String Perform_Date;

        /**
         * 保険組合せ番号
         */
        private String Insurance_Combination_Number;

        /**
         * 保険組合せ番号名称
         */
        private String Insurance_Combination_Name;

        /**
         * 算定日
         */
        private Perform_Day_Info[] Perform_Day_Info;

        /**
         * エラーメッセージ
         */
        private Medical_Result_Information[] Medical_Result_Information;

        public String getPerform_Mode() {
            return Perform_Mode;
        }

        public void setPerform_Mode(String Perform_Mode) {
            this.Perform_Mode = Perform_Mode;
        }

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

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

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

        public Perform_Day_Info[] getPerform_Day_Info() {
            return Perform_Day_Info;
        }

        public void setPerform_Day_Info(Perform_Day_Info[] Perform_Day_Info) {
            this.Perform_Day_Info = Perform_Day_Info;
        }

        public Medical_Result_Information[] getMedical_Result_Information() {
            return Medical_Result_Information;
        }

        public void setMedical_Result_Information(Medical_Result_Information[] Medical_Result_Information) {
            this.Medical_Result_Information = Medical_Result_Information;
        }

    }

    public static class Rehabilitation_Comment_Information {

        private Rehabilitation_Comment_Day_Info[] Rehabilitation_Comment_Day_Info;

        public Rehabilitation_Comment_Day_Info[] getRehabilitation_Comment_Day_Info() {
            return Rehabilitation_Comment_Day_Info;
        }

        public void setRehabilitation_Comment_Day_Info(Rehabilitation_Comment_Day_Info[] Rehabilitation_Comment_Day_Info) {
            this.Rehabilitation_Comment_Day_Info = Rehabilitation_Comment_Day_Info;
        }

    }

    public static class Not_Set_Perform_Information {

        /**
         * 開始日予約コード
         */
        private String Medication_Code;

        private String Medication_Name;

        /**
         * 適応開始日
         */
        private String Medication_Start_Date;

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

        public String getMedication_Start_Date() {
            return Medication_Start_Date;
        }

        public void setMedication_Start_Date(String Medication_Start_Date) {
            this.Medication_Start_Date = Medication_Start_Date;
        }

    }

    public static class Perform_Day_Info {

        private String Perform_Day;

        public String getPerform_Day() {
            return Perform_Day;
        }

        public void setPerform_Day(String Perform_Day) {
            this.Perform_Day = Perform_Day;
        }

    }

    public static class Medical_Result_Information {

        private String Result;

        private String Result_Message;

        public String getResult() {
            return Result;
        }

        public void setResult(String Result) {
            this.Result = Result;
        }

        public String getResult_Message() {
            return Result_Message;
        }

        public void setResult_Message(String Result_Message) {
            this.Result_Message = Result_Message;
        }

    }

    public static class Rehabilitation_Comment_Day_Info {

        private String Rehabilitation_Comment_Day;

        private String Perform_End_Date;

        private Rehabilitation_Comment_Info[] Rehabilitation_Comment_Info;

        /**
         * エラーメッセージ
         */
        private String Comment_Result;

        private String Comment_Result_Message1;

        public String getRehabilitation_Comment_Day() {
            return Rehabilitation_Comment_Day;
        }

        public void setRehabilitation_Comment_Day(String Rehabilitation_Comment_Day) {
            this.Rehabilitation_Comment_Day = Rehabilitation_Comment_Day;
        }

        public String getPerform_End_Date() {
            return Perform_End_Date;
        }

        public void setPerform_End_Date(String Perform_End_Date) {
            this.Perform_End_Date = Perform_End_Date;
        }

        public Rehabilitation_Comment_Info[] getRehabilitation_Comment_Info() {
            return Rehabilitation_Comment_Info;
        }

        public void setRehabilitation_Comment_Info(Rehabilitation_Comment_Info[] Rehabilitation_Comment_Info) {
            this.Rehabilitation_Comment_Info = Rehabilitation_Comment_Info;
        }

        public String getComment_Result() {
            return Comment_Result;
        }

        public void setComment_Result(String Comment_Result) {
            this.Comment_Result = Comment_Result;
        }

        public String getComment_Result_Message1() {
            return Comment_Result_Message1;
        }

        public void setComment_Result_Message1(String Comment_Result_Message1) {
            this.Comment_Result_Message1 = Comment_Result_Message1;
        }

    }

    public static class Rehabilitation_Comment_Info {

        private String Rehabilitation_Comment;

        private String Rehabilitation_Comment_End_Date;

        public String getRehabilitation_Comment() {
            return Rehabilitation_Comment;
        }

        public void setRehabilitation_Comment(String Rehabilitation_Comment) {
            this.Rehabilitation_Comment = Rehabilitation_Comment;
        }

        public String getRehabilitation_Comment_End_Date() {
            return Rehabilitation_Comment_End_Date;
        }

        public void setRehabilitation_Comment_End_Date(String Rehabilitation_Comment_End_Date) {
            this.Rehabilitation_Comment_End_Date = Rehabilitation_Comment_End_Date;
        }

    }

}
