package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_manageusersv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_manageusersv2req {

    private Manageusersreq manageusersreq;

    public Manageusersreq getManageusersreq() {
        return manageusersreq;
    }

    public void setManageusersreq(Manageusersreq manageusersreq) {
        this.manageusersreq = manageusersreq;
    }

    public static class Manageusersreq {

        private String Request_Number;

        private String Base_Date;

        private User_Information User_Information;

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

        public User_Information getUser_Information() {
            return User_Information;
        }

        public void setUser_Information(User_Information User_Information) {
            this.User_Information = User_Information;
        }

    }

    public static class User_Information {

        private String User_Id;

        private String User_Password;

        private String Group_Number;

        private String Full_Name;

        private String Kana_Name;

        private String New_User_Id;

        private String New_User_Password;

        private String New_Full_Name;

        private String New_Kana_Name;

        private String Administrator_Privilege;

        private Menu_Item_Information[] Menu_Item_Information;

        public String getUser_Id() {
            return User_Id;
        }

        public void setUser_Id(String User_Id) {
            this.User_Id = User_Id;
        }

        public String getUser_Password() {
            return User_Password;
        }

        public void setUser_Password(String User_Password) {
            this.User_Password = User_Password;
        }

        public String getGroup_Number() {
            return Group_Number;
        }

        public void setGroup_Number(String Group_Number) {
            this.Group_Number = Group_Number;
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

        public String getNew_User_Id() {
            return New_User_Id;
        }

        public void setNew_User_Id(String New_User_Id) {
            this.New_User_Id = New_User_Id;
        }

        public String getNew_User_Password() {
            return New_User_Password;
        }

        public void setNew_User_Password(String New_User_Password) {
            this.New_User_Password = New_User_Password;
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

    public static class Menu_Item_Information {

        private String Menu_Item_Number;

        private String Menu_Item_Privilege;

        public String getMenu_Item_Number() {
            return Menu_Item_Number;
        }

        public void setMenu_Item_Number(String Menu_Item_Number) {
            this.Menu_Item_Number = Menu_Item_Number;
        }

        public String getMenu_Item_Privilege() {
            return Menu_Item_Privilege;
        }

        public void setMenu_Item_Privilege(String Menu_Item_Privilege) {
            this.Menu_Item_Privilege = Menu_Item_Privilege;
        }

    }

}
