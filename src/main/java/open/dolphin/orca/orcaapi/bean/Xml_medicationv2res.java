package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicationv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicationv2res {

    private Medicationres medicationres;

    public Medicationres getMedicationres() {
        return medicationres;
    }

    public void setMedicationres(Medicationres medicationres) {
        this.medicationres = medicationres;
    }

    public static class Medicationres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Medication_Code;

        private String Medication_Name;

        private String Medication_Name_inKana;

        private String StartDate;

        private String EndDate;

        private String Amount_Money;

        private String Content_Amount_Money;

        private String Total_Destination_Out;

        private String Total_Destination_In;

        private String Liability_Insurance_Total_Destination_Out;

        private String Liability_Insurance_Total_Destination_In;

        private String Location_Category;

        /**
         * 部位選択式コメントコード
         */
        private String Location_Comment_Code;

        private Comment_Information[] Comment_Information;

        private Medication_Information[] Medication_Information;

        private String Medication_Category;

        private String Unit_Code;

        private String Data_Category;

        private String CommercialName;

        private String Specific_Equipment_Code;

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

        public String getAmount_Money() {
            return Amount_Money;
        }

        public void setAmount_Money(String Amount_Money) {
            this.Amount_Money = Amount_Money;
        }

        public String getContent_Amount_Money() {
            return Content_Amount_Money;
        }

        public void setContent_Amount_Money(String Content_Amount_Money) {
            this.Content_Amount_Money = Content_Amount_Money;
        }

        public String getTotal_Destination_Out() {
            return Total_Destination_Out;
        }

        public void setTotal_Destination_Out(String Total_Destination_Out) {
            this.Total_Destination_Out = Total_Destination_Out;
        }

        public String getTotal_Destination_In() {
            return Total_Destination_In;
        }

        public void setTotal_Destination_In(String Total_Destination_In) {
            this.Total_Destination_In = Total_Destination_In;
        }

        public String getLiability_Insurance_Total_Destination_Out() {
            return Liability_Insurance_Total_Destination_Out;
        }

        public void setLiability_Insurance_Total_Destination_Out(String Liability_Insurance_Total_Destination_Out) {
            this.Liability_Insurance_Total_Destination_Out = Liability_Insurance_Total_Destination_Out;
        }

        public String getLiability_Insurance_Total_Destination_In() {
            return Liability_Insurance_Total_Destination_In;
        }

        public void setLiability_Insurance_Total_Destination_In(String Liability_Insurance_Total_Destination_In) {
            this.Liability_Insurance_Total_Destination_In = Liability_Insurance_Total_Destination_In;
        }

        public String getLocation_Category() {
            return Location_Category;
        }

        public void setLocation_Category(String Location_Category) {
            this.Location_Category = Location_Category;
        }

        public String getLocation_Comment_Code() {
            return Location_Comment_Code;
        }

        public void setLocation_Comment_Code(String Location_Comment_Code) {
            this.Location_Comment_Code = Location_Comment_Code;
        }

        public Comment_Information[] getComment_Information() {
            return Comment_Information;
        }

        public void setComment_Information(Comment_Information[] Comment_Information) {
            this.Comment_Information = Comment_Information;
        }

        public Medication_Information[] getMedication_Information() {
            return Medication_Information;
        }

        public void setMedication_Information(Medication_Information[] Medication_Information) {
            this.Medication_Information = Medication_Information;
        }

        public String getMedication_Category() {
            return Medication_Category;
        }

        public void setMedication_Category(String Medication_Category) {
            this.Medication_Category = Medication_Category;
        }

        public String getUnit_Code() {
            return Unit_Code;
        }

        public void setUnit_Code(String Unit_Code) {
            this.Unit_Code = Unit_Code;
        }

        public String getData_Category() {
            return Data_Category;
        }

        public void setData_Category(String Data_Category) {
            this.Data_Category = Data_Category;
        }

        public String getCommercialName() {
            return CommercialName;
        }

        public void setCommercialName(String CommercialName) {
            this.CommercialName = CommercialName;
        }

        public String getSpecific_Equipment_Code() {
            return Specific_Equipment_Code;
        }

        public void setSpecific_Equipment_Code(String Specific_Equipment_Code) {
            this.Specific_Equipment_Code = Specific_Equipment_Code;
        }

    }

    public static class Comment_Information {

        private String Column_Position;

        private String Digit_Number;

        public String getColumn_Position() {
            return Column_Position;
        }

        public void setColumn_Position(String Column_Position) {
            this.Column_Position = Column_Position;
        }

        public String getDigit_Number() {
            return Digit_Number;
        }

        public void setDigit_Number(String Digit_Number) {
            this.Digit_Number = Digit_Number;
        }

    }

    public static class Medication_Information {

        private String Medication_Point;

        public String getMedication_Point() {
            return Medication_Point;
        }

        public void setMedication_Point(String Medication_Point) {
            this.Medication_Point = Medication_Point;
        }

    }

}
