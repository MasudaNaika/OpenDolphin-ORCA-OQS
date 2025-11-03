package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_manageusersv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_manageusersv2res {

    private Manageusersres manageusersres;

    public Manageusersres getManageusersres() {
        return manageusersres;
    }

    public void setManageusersres(Manageusersres manageusersres) {
        this.manageusersres = manageusersres;
    }

    public static class Manageusersres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Request_Number;

        private String Base_Date;

        private User_Information[] User_Information;

        private Menu_Item_Name_Information[] Menu_Item_Name_Information;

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

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public User_Information[] getUser_Information() {
            return User_Information;
        }

        public void setUser_Information(User_Information[] User_Information) {
            this.User_Information = User_Information;
        }

        public Menu_Item_Name_Information[] getMenu_Item_Name_Information() {
            return Menu_Item_Name_Information;
        }

        public void setMenu_Item_Name_Information(Menu_Item_Name_Information[] Menu_Item_Name_Information) {
            this.Menu_Item_Name_Information = Menu_Item_Name_Information;
        }

    }

    public static class User_Information {

        private String User_Id;

        private String Hospital_Id_Number;

        private String Group_Number;

        private String User_Number;

        private String Full_Name;

        private String Kana_Name;

        private String Start_Date;

        private String Expiry_Date;

        private String New_User_Id;

        private String New_Hospital_Id_Number;

        private String New_Group_Number;

        private String New_User_Number;

        private String New_Full_Name;

        private String New_Kana_Name;

        private String New_Start_Date;

        private String New_Expiry_Date;

        private String Administrator_Privilege;

        private Menu_Item_Information[] Menu_Item_Information;

        public String getUser_Id() {
            return User_Id;
        }

        public void setUser_Id(String User_Id) {
            this.User_Id = User_Id;
        }

        public String getHospital_Id_Number() {
            return Hospital_Id_Number;
        }

        public void setHospital_Id_Number(String Hospital_Id_Number) {
            this.Hospital_Id_Number = Hospital_Id_Number;
        }

        public String getGroup_Number() {
            return Group_Number;
        }

        public void setGroup_Number(String Group_Number) {
            this.Group_Number = Group_Number;
        }

        public String getUser_Number() {
            return User_Number;
        }

        public void setUser_Number(String User_Number) {
            this.User_Number = User_Number;
        }

        public String getFull_Name() {
            return Full_Name;
        }

        public void setFull_Name(String Full_Name) {
            this.Full_Name = Full_Name;
        }

        public String getKana_Name() {
            return Kana_Name;
        }

        public void setKana_Name(String Kana_Name) {
            this.Kana_Name = Kana_Name;
        }

        public String getStart_Date() {
            return Start_Date;
        }

        public void setStart_Date(String Start_Date) {
            this.Start_Date = Start_Date;
        }

        public String getExpiry_Date() {
            return Expiry_Date;
        }

        public void setExpiry_Date(String Expiry_Date) {
            this.Expiry_Date = Expiry_Date;
        }

        public String getNew_User_Id() {
            return New_User_Id;
        }

        public void setNew_User_Id(String New_User_Id) {
            this.New_User_Id = New_User_Id;
        }

        public String getNew_Hospital_Id_Number() {
            return New_Hospital_Id_Number;
        }

        public void setNew_Hospital_Id_Number(String New_Hospital_Id_Number) {
            this.New_Hospital_Id_Number = New_Hospital_Id_Number;
        }

        public String getNew_Group_Number() {
            return New_Group_Number;
        }

        public void setNew_Group_Number(String New_Group_Number) {
            this.New_Group_Number = New_Group_Number;
        }

        public String getNew_User_Number() {
            return New_User_Number;
        }

        public void setNew_User_Number(String New_User_Number) {
            this.New_User_Number = New_User_Number;
        }

        public String getNew_Full_Name() {
            return New_Full_Name;
        }

        public void setNew_Full_Name(String New_Full_Name) {
            this.New_Full_Name = New_Full_Name;
        }

        public String getNew_Kana_Name() {
            return New_Kana_Name;
        }

        public void setNew_Kana_Name(String New_Kana_Name) {
            this.New_Kana_Name = New_Kana_Name;
        }

        public String getNew_Start_Date() {
            return New_Start_Date;
        }

        public void setNew_Start_Date(String New_Start_Date) {
            this.New_Start_Date = New_Start_Date;
        }

        public String getNew_Expiry_Date() {
            return New_Expiry_Date;
        }

        public void setNew_Expiry_Date(String New_Expiry_Date) {
            this.New_Expiry_Date = New_Expiry_Date;
        }

        public String getAdministrator_Privilege() {
            return Administrator_Privilege;
        }

        public void setAdministrator_Privilege(String Administrator_Privilege) {
            this.Administrator_Privilege = Administrator_Privilege;
        }

        public Menu_Item_Information[] getMenu_Item_Information() {
            return Menu_Item_Information;
        }

        public void setMenu_Item_Information(Menu_Item_Information[] Menu_Item_Information) {
            this.Menu_Item_Information = Menu_Item_Information;
        }

    }

    public static class Menu_Item_Name_Information {

        private String Menu_Item_Number;

        private String Menu_Item_Name;

        public String getMenu_Item_Number() {
            return Menu_Item_Number;
        }

        public void setMenu_Item_Number(String Menu_Item_Number) {
            this.Menu_Item_Number = Menu_Item_Number;
        }

        public String getMenu_Item_Name() {
            return Menu_Item_Name;
        }

        public void setMenu_Item_Name(String Menu_Item_Name) {
            this.Menu_Item_Name = Menu_Item_Name;
        }

    }

    public static class Menu_Item_Information {

        private String Menu_Item_Number;

        private String Menu_Item_Name;

        private String Menu_Item_Privilege;

        public String getMenu_Item_Number() {
            return Menu_Item_Number;
        }

        public void setMenu_Item_Number(String Menu_Item_Number) {
            this.Menu_Item_Number = Menu_Item_Number;
        }

        public String getMenu_Item_Name() {
            return Menu_Item_Name;
        }

        public void setMenu_Item_Name(String Menu_Item_Name) {
            this.Menu_Item_Name = Menu_Item_Name;
        }

        public String getMenu_Item_Privilege() {
            return Menu_Item_Privilege;
        }

        public void setMenu_Item_Privilege(String Menu_Item_Privilege) {
            this.Menu_Item_Privilege = Menu_Item_Privilege;
        }

    }

}
