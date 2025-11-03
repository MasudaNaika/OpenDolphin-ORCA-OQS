package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_address_masterlst.
 *
 * @author masuda, Masudana Ika
 */
public class Xml_address_masterlst {

    private Address_masterlst[] address_masterlst;

    public Address_masterlst[] getAddress_masterlst() {
        return address_masterlst;
    }

    public void setAddress_masterlst(Address_masterlst[] address_masterlst) {
        this.address_masterlst = address_masterlst;
    }

    public static class Address_masterlst {

        private String Local_Public_Organization_Code;

        private String Zip_Code;

        private String Branch_Number;

        private String Prefectures_Name_inKana;

        private String City_Name_inKana;

        private String Town_Area_Name_inKana;

        private String Prefectures_Name;

        private String City_Name;

        private String Town_Area_Name;

        private String Edit_address_inKana;

        private String Edit_address;

        private String Town_Area_Division_Flag;

        private String Multiple_Town_Area_Flag;

        private String Common_Name;

        public String getLocal_Public_Organization_Code() {
            return Local_Public_Organization_Code;
        }

        public void setLocal_Public_Organization_Code(String Local_Public_Organization_Code) {
            this.Local_Public_Organization_Code = Local_Public_Organization_Code;
        }

        public String getZip_Code() {
            return Zip_Code;
        }

        public void setZip_Code(String Zip_Code) {
            this.Zip_Code = Zip_Code;
        }

        public String getBranch_Number() {
            return Branch_Number;
        }

        public void setBranch_Number(String Branch_Number) {
            this.Branch_Number = Branch_Number;
        }

        public String getPrefectures_Name_inKana() {
            return Prefectures_Name_inKana;
        }

        public void setPrefectures_Name_inKana(String Prefectures_Name_inKana) {
            this.Prefectures_Name_inKana = Prefectures_Name_inKana;
        }

        public String getCity_Name_inKana() {
            return City_Name_inKana;
        }

        public void setCity_Name_inKana(String City_Name_inKana) {
            this.City_Name_inKana = City_Name_inKana;
        }

        public String getTown_Area_Name_inKana() {
            return Town_Area_Name_inKana;
        }

        public void setTown_Area_Name_inKana(String Town_Area_Name_inKana) {
            this.Town_Area_Name_inKana = Town_Area_Name_inKana;
        }

        public String getPrefectures_Name() {
            return Prefectures_Name;
        }

        public void setPrefectures_Name(String Prefectures_Name) {
            this.Prefectures_Name = Prefectures_Name;
        }

        public String getCity_Name() {
            return City_Name;
        }

        public void setCity_Name(String City_Name) {
            this.City_Name = City_Name;
        }

        public String getTown_Area_Name() {
            return Town_Area_Name;
        }

        public void setTown_Area_Name(String Town_Area_Name) {
            this.Town_Area_Name = Town_Area_Name;
        }

        public String getEdit_address_inKana() {
            return Edit_address_inKana;
        }

        public void setEdit_address_inKana(String Edit_address_inKana) {
            this.Edit_address_inKana = Edit_address_inKana;
        }

        public String getEdit_address() {
            return Edit_address;
        }

        public void setEdit_address(String Edit_address) {
            this.Edit_address = Edit_address;
        }

        public String getTown_Area_Division_Flag() {
            return Town_Area_Division_Flag;
        }

        public void setTown_Area_Division_Flag(String Town_Area_Division_Flag) {
            this.Town_Area_Division_Flag = Town_Area_Division_Flag;
        }

        public String getMultiple_Town_Area_Flag() {
            return Multiple_Town_Area_Flag;
        }

        public void setMultiple_Town_Area_Flag(String Multiple_Town_Area_Flag) {
            this.Multiple_Town_Area_Flag = Multiple_Town_Area_Flag;
        }

        public String getCommon_Name() {
            return Common_Name;
        }

        public void setCommon_Name(String Common_Name) {
            this.Common_Name = Common_Name;
        }

    }

}
