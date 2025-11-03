package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_data_check.
 *
 * @author masuda, Masudana Ika
 */
public class Xml_data_check {

    private Data_Check[] Data_Check;

    public Data_Check[] getData_Check() {
        return Data_Check;
    }

    public void setData_Check(Data_Check[] Data_Check) {
        this.Data_Check = Data_Check;
    }

    public static class Data_Check {

        private String Sequential_Number;

        private String Patient_ID;

        private String WholeName;

        private String WholeName_inKana;

        private String BirthDate;

        private String Sex;

        private String Insurance_Name;

        private String Error_Code;

        private String Error_Message;

        public String getSequential_Number() {
            return Sequential_Number;
        }

        public void setSequential_Number(String Sequential_Number) {
            this.Sequential_Number = Sequential_Number;
        }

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

        public String getInsurance_Name() {
            return Insurance_Name;
        }

        public void setInsurance_Name(String Insurance_Name) {
            this.Insurance_Name = Insurance_Name;
        }

        public String getError_Code() {
            return Error_Code;
        }

        public void setError_Code(String Error_Code) {
            this.Error_Code = Error_Code;
        }

        public String getError_Message() {
            return Error_Message;
        }

        public void setError_Message(String Error_Message) {
            this.Error_Message = Error_Message;
        }

    }

}
