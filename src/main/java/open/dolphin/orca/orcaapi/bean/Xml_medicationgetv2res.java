package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicationgetv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicationgetv2res {

    private Medicationgetres medicationgetres;

    public Medicationgetres getMedicationgetres() {
        return medicationgetres;
    }

    public void setMedicationgetres(Medicationgetres medicationgetres) {
        this.medicationgetres = medicationgetres;
    }

    public static class Medicationgetres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Request_Code;

        private String Base_Date;

        private Medication_Information Medication_Information;

        /**
         * 選択式コメントリスト
         */
        private Selection_Expression_Information[] Selection_Expression_Information;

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

        public String getRequest_Code() {
            return Request_Code;
        }

        public void setRequest_Code(String Request_Code) {
            this.Request_Code = Request_Code;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public Medication_Information getMedication_Information() {
            return Medication_Information;
        }

        public void setMedication_Information(Medication_Information Medication_Information) {
            this.Medication_Information = Medication_Information;
        }

        public Selection_Expression_Information[] getSelection_Expression_Information() {
            return Selection_Expression_Information;
        }

        public void setSelection_Expression_Information(Selection_Expression_Information[] Selection_Expression_Information) {
            this.Selection_Expression_Information = Selection_Expression_Information;
        }

    }

    public static class Medication_Information {

        /**
         * 診療コード
         */
        private String Medication_Code;

        private String Medication_Name;

        private String Medication_Name_inKana;

        /**
         * 単位
         */
        private String Unit_Code;

        private String Unit_Name;

        private String StartDate;

        private String EndDate;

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

        public String getMedication_Name_inKana() {
            return Medication_Name_inKana;
        }

        public void setMedication_Name_inKana(String Medication_Name_inKana) {
            this.Medication_Name_inKana = Medication_Name_inKana;
        }

        public String getUnit_Code() {
            return Unit_Code;
        }

        public void setUnit_Code(String Unit_Code) {
            this.Unit_Code = Unit_Code;
        }

        public String getUnit_Name() {
            return Unit_Name;
        }

        public void setUnit_Name(String Unit_Name) {
            this.Unit_Name = Unit_Name;
        }

        public String getStartDate() {
            return StartDate;
        }

        public void setStartDate(String StartDate) {
            this.StartDate = StartDate;
        }

        public String getEndDate() {
            return EndDate;
        }

        public void setEndDate(String EndDate) {
            this.EndDate = EndDate;
        }

    }

    public static class Selection_Expression_Information {

        /**
         * コメントコード
         */
        private String Comment_Code;

        private String Comment_Name;

        /**
         * 項番
         */
        private String Item_Number;

        /**
         * 枝番
         */
        private String Item_Number_Branch;

        /**
         * 区分
         */
        private String Category;

        /**
         * 条件区分
         */
        private String Condition_Category;

        /**
         * 非算定理由コメント
         */
        private String Not_Use_Comment;

        /**
         * 処理区分
         */
        private String Process_Category;

        /**
         * 診療行為名称等
         */
        private String Selection_Grep_Name;

        public String getComment_Code() {
            return Comment_Code;
        }

        public void setComment_Code(String Comment_Code) {
            this.Comment_Code = Comment_Code;
        }

        public String getComment_Name() {
            return Comment_Name;
        }

        public void setComment_Name(String Comment_Name) {
            this.Comment_Name = Comment_Name;
        }

        public String getItem_Number() {
            return Item_Number;
        }

        public void setItem_Number(String Item_Number) {
            this.Item_Number = Item_Number;
        }

        public String getItem_Number_Branch() {
            return Item_Number_Branch;
        }

        public void setItem_Number_Branch(String Item_Number_Branch) {
            this.Item_Number_Branch = Item_Number_Branch;
        }

        public String getCategory() {
            return Category;
        }

        public void setCategory(String Category) {
            this.Category = Category;
        }

        public String getCondition_Category() {
            return Condition_Category;
        }

        public void setCondition_Category(String Condition_Category) {
            this.Condition_Category = Condition_Category;
        }

        public String getNot_Use_Comment() {
            return Not_Use_Comment;
        }

        public void setNot_Use_Comment(String Not_Use_Comment) {
            this.Not_Use_Comment = Not_Use_Comment;
        }

        public String getProcess_Category() {
            return Process_Category;
        }

        public void setProcess_Category(String Process_Category) {
            this.Process_Category = Process_Category;
        }

        public String getSelection_Grep_Name() {
            return Selection_Grep_Name;
        }

        public void setSelection_Grep_Name(String Selection_Grep_Name) {
            this.Selection_Grep_Name = Selection_Grep_Name;
        }

    }

}
