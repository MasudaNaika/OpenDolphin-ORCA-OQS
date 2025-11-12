package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_ptconditionv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_ptconditionv2res {

    private Ptconditionres ptconditionres;

    public Ptconditionres getPtconditionres() {
        return ptconditionres;
    }

    public void setPtconditionres(Ptconditionres ptconditionres) {
        this.ptconditionres = ptconditionres;
    }

    public static class Ptconditionres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Condition1_Information[] Condition1_Information;

        private Condition2_Information[] Condition2_Information;

        private Condition3_Information[] Condition3_Information;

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

        public Condition1_Information[] getCondition1_Information() {
            return Condition1_Information;
        }

        public void setCondition1_Information(Condition1_Information[] Condition1_Information) {
            this.Condition1_Information = Condition1_Information;
        }

        public Condition2_Information[] getCondition2_Information() {
            return Condition2_Information;
        }

        public void setCondition2_Information(Condition2_Information[] Condition2_Information) {
            this.Condition2_Information = Condition2_Information;
        }

        public Condition3_Information[] getCondition3_Information() {
            return Condition3_Information;
        }

        public void setCondition3_Information(Condition3_Information[] Condition3_Information) {
            this.Condition3_Information = Condition3_Information;
        }

    }

    public static class Condition1_Information {

        private String Condition1;

        private String Condition1_Name;

        private String Condition1_Word;

        private String Condition1_Icon;

        public String getCondition1() {
            return Condition1;
        }

        public void setCondition1(String Condition1) {
            this.Condition1 = Condition1;
        }

        public String getCondition1_Name() {
            return Condition1_Name;
        }

        public void setCondition1_Name(String Condition1_Name) {
            this.Condition1_Name = Condition1_Name;
        }

        public String getCondition1_Word() {
            return Condition1_Word;
        }

        public void setCondition1_Word(String Condition1_Word) {
            this.Condition1_Word = Condition1_Word;
        }

        public String getCondition1_Icon() {
            return Condition1_Icon;
        }

        public void setCondition1_Icon(String Condition1_Icon) {
            this.Condition1_Icon = Condition1_Icon;
        }

    }

    public static class Condition2_Information {

        private String Condition2;

        private String Condition2_Name;

        private String Condition2_Word;

        private String Condition2_Icon;

        public String getCondition2() {
            return Condition2;
        }

        public void setCondition2(String Condition2) {
            this.Condition2 = Condition2;
        }

        public String getCondition2_Name() {
            return Condition2_Name;
        }

        public void setCondition2_Name(String Condition2_Name) {
            this.Condition2_Name = Condition2_Name;
        }

        public String getCondition2_Word() {
            return Condition2_Word;
        }

        public void setCondition2_Word(String Condition2_Word) {
            this.Condition2_Word = Condition2_Word;
        }

        public String getCondition2_Icon() {
            return Condition2_Icon;
        }

        public void setCondition2_Icon(String Condition2_Icon) {
            this.Condition2_Icon = Condition2_Icon;
        }

    }

    public static class Condition3_Information {

        private String Condition3;

        private String Condition3_Name;

        private String Condition3_Word;

        private String Condition3_Icon;

        public String getCondition3() {
            return Condition3;
        }

        public void setCondition3(String Condition3) {
            this.Condition3 = Condition3;
        }

        public String getCondition3_Name() {
            return Condition3_Name;
        }

        public void setCondition3_Name(String Condition3_Name) {
            this.Condition3_Name = Condition3_Name;
        }

        public String getCondition3_Word() {
            return Condition3_Word;
        }

        public void setCondition3_Word(String Condition3_Word) {
            this.Condition3_Word = Condition3_Word;
        }

        public String getCondition3_Icon() {
            return Condition3_Icon;
        }

        public void setCondition3_Icon(String Condition3_Icon) {
            this.Condition3_Icon = Condition3_Icon;
        }

    }

}
