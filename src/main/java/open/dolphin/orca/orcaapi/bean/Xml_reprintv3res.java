package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_reprintv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_reprintv3res {

    private Reprintv3res reprintv3res;

    public Reprintv3res getReprintv3res() {
        return reprintv3res;
    }

    public void setReprintv3res(Reprintv3res reprintv3res) {
        this.reprintv3res = reprintv3res;
    }

    public static class Reprintv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Reprint_Mode;

        private String Reprint_Select;

        private String Reprint_Select_Name;

        private String Reprint_Create_Date;

        private Reprint_Information Reprint_Information;

        private String Reprint_List_Information_Overflow;

        private Reprint_List_Information[] Reprint_List_Information;

        private String All_Number_Of_Sheets;

        private Data_Id_Information[] Data_Id_Information;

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

        public String getReprint_Mode() {
            return Reprint_Mode;
        }

        public void setReprint_Mode(String Reprint_Mode) {
            this.Reprint_Mode = Reprint_Mode;
        }

        public String getReprint_Select() {
            return Reprint_Select;
        }

        public void setReprint_Select(String Reprint_Select) {
            this.Reprint_Select = Reprint_Select;
        }

        public String getReprint_Select_Name() {
            return Reprint_Select_Name;
        }

        public void setReprint_Select_Name(String Reprint_Select_Name) {
            this.Reprint_Select_Name = Reprint_Select_Name;
        }

        public String getReprint_Create_Date() {
            return Reprint_Create_Date;
        }

        public void setReprint_Create_Date(String Reprint_Create_Date) {
            this.Reprint_Create_Date = Reprint_Create_Date;
        }

        public Reprint_Information getReprint_Information() {
            return Reprint_Information;
        }

        public void setReprint_Information(Reprint_Information Reprint_Information) {
            this.Reprint_Information = Reprint_Information;
        }

        public String getReprint_List_Information_Overflow() {
            return Reprint_List_Information_Overflow;
        }

        public void setReprint_List_Information_Overflow(String Reprint_List_Information_Overflow) {
            this.Reprint_List_Information_Overflow = Reprint_List_Information_Overflow;
        }

        public Reprint_List_Information[] getReprint_List_Information() {
            return Reprint_List_Information;
        }

        public void setReprint_List_Information(Reprint_List_Information[] Reprint_List_Information) {
            this.Reprint_List_Information = Reprint_List_Information;
        }

        public String getAll_Number_Of_Sheets() {
            return All_Number_Of_Sheets;
        }

        public void setAll_Number_Of_Sheets(String All_Number_Of_Sheets) {
            this.All_Number_Of_Sheets = All_Number_Of_Sheets;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Reprint_Information {

        private String Reprint_Group_No;

        private String Reprint_Uuid;

        private String Reprint_Patient_ID;

        private String Reprint_Proccessing_Number;

        private String Reprint_Serial_Number;

        private String Reprint_Start_Page;

        private String Reprint_End_Page;

        public String getReprint_Group_No() {
            return Reprint_Group_No;
        }

        public void setReprint_Group_No(String Reprint_Group_No) {
            this.Reprint_Group_No = Reprint_Group_No;
        }

        public String getReprint_Uuid() {
            return Reprint_Uuid;
        }

        public void setReprint_Uuid(String Reprint_Uuid) {
            this.Reprint_Uuid = Reprint_Uuid;
        }

        public String getReprint_Patient_ID() {
            return Reprint_Patient_ID;
        }

        public void setReprint_Patient_ID(String Reprint_Patient_ID) {
            this.Reprint_Patient_ID = Reprint_Patient_ID;
        }

        public String getReprint_Proccessing_Number() {
            return Reprint_Proccessing_Number;
        }

        public void setReprint_Proccessing_Number(String Reprint_Proccessing_Number) {
            this.Reprint_Proccessing_Number = Reprint_Proccessing_Number;
        }

        public String getReprint_Serial_Number() {
            return Reprint_Serial_Number;
        }

        public void setReprint_Serial_Number(String Reprint_Serial_Number) {
            this.Reprint_Serial_Number = Reprint_Serial_Number;
        }

        public String getReprint_Start_Page() {
            return Reprint_Start_Page;
        }

        public void setReprint_Start_Page(String Reprint_Start_Page) {
            this.Reprint_Start_Page = Reprint_Start_Page;
        }

        public String getReprint_End_Page() {
            return Reprint_End_Page;
        }

        public void setReprint_End_Page(String Reprint_End_Page) {
            this.Reprint_End_Page = Reprint_End_Page;
        }

    }

    public static class Reprint_List_Information {

        private String Reprint_Group_No;

        private String Reprint_Uuid;

        private String Reprint_Patient_ID;

        private String Reprint_WholeName;

        private String Reprint_Proccessing_Number;

        private String Reprint_Serial_Number;

        private String Reprint_Page;

        private String Reprint_Perform_Month;

        private String Reprint_Ac_Date;

        private String Reprint_Create_Date;

        private String Reprint_Perform_Date;

        private String Reprint_Form_Title;

        private String Reprint_Print_Still;

        public String getReprint_Group_No() {
            return Reprint_Group_No;
        }

        public void setReprint_Group_No(String Reprint_Group_No) {
            this.Reprint_Group_No = Reprint_Group_No;
        }

        public String getReprint_Uuid() {
            return Reprint_Uuid;
        }

        public void setReprint_Uuid(String Reprint_Uuid) {
            this.Reprint_Uuid = Reprint_Uuid;
        }

        public String getReprint_Patient_ID() {
            return Reprint_Patient_ID;
        }

        public void setReprint_Patient_ID(String Reprint_Patient_ID) {
            this.Reprint_Patient_ID = Reprint_Patient_ID;
        }

        public String getReprint_WholeName() {
            return Reprint_WholeName;
        }

        public void setReprint_WholeName(String Reprint_WholeName) {
            this.Reprint_WholeName = Reprint_WholeName;
        }

        public String getReprint_Proccessing_Number() {
            return Reprint_Proccessing_Number;
        }

        public void setReprint_Proccessing_Number(String Reprint_Proccessing_Number) {
            this.Reprint_Proccessing_Number = Reprint_Proccessing_Number;
        }

        public String getReprint_Serial_Number() {
            return Reprint_Serial_Number;
        }

        public void setReprint_Serial_Number(String Reprint_Serial_Number) {
            this.Reprint_Serial_Number = Reprint_Serial_Number;
        }

        public String getReprint_Page() {
            return Reprint_Page;
        }

        public void setReprint_Page(String Reprint_Page) {
            this.Reprint_Page = Reprint_Page;
        }

        public String getReprint_Perform_Month() {
            return Reprint_Perform_Month;
        }

        public void setReprint_Perform_Month(String Reprint_Perform_Month) {
            this.Reprint_Perform_Month = Reprint_Perform_Month;
        }

        public String getReprint_Ac_Date() {
            return Reprint_Ac_Date;
        }

        public void setReprint_Ac_Date(String Reprint_Ac_Date) {
            this.Reprint_Ac_Date = Reprint_Ac_Date;
        }

        public String getReprint_Create_Date() {
            return Reprint_Create_Date;
        }

        public void setReprint_Create_Date(String Reprint_Create_Date) {
            this.Reprint_Create_Date = Reprint_Create_Date;
        }

        public String getReprint_Perform_Date() {
            return Reprint_Perform_Date;
        }

        public void setReprint_Perform_Date(String Reprint_Perform_Date) {
            this.Reprint_Perform_Date = Reprint_Perform_Date;
        }

        public String getReprint_Form_Title() {
            return Reprint_Form_Title;
        }

        public void setReprint_Form_Title(String Reprint_Form_Title) {
            this.Reprint_Form_Title = Reprint_Form_Title;
        }

        public String getReprint_Print_Still() {
            return Reprint_Print_Still;
        }

        public void setReprint_Print_Still(String Reprint_Print_Still) {
            this.Reprint_Print_Still = Reprint_Print_Still;
        }

    }

    public static class Data_Id_Information {

        private String Print_Id;

        public String getPrint_Id() {
            return Print_Id;
        }

        public void setPrint_Id(String Print_Id) {
            this.Print_Id = Print_Id;
        }

    }

}
