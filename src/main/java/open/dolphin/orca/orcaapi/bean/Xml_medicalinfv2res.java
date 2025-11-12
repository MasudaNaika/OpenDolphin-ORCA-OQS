package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_medicalinfv2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_medicalinfv2res {

    private Medicalinfres medicalinfres;

    public Medicalinfres getMedicalinfres() {
        return medicalinfres;
    }

    public void setMedicalinfres(Medicalinfres medicalinfres) {
        this.medicalinfres = medicalinfres;
    }

    public static class Medicalinfres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private String Base_Date;

        private Medicalinf_Information[] Medicalinf_Information;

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

        public Medicalinf_Information[] getMedicalinf_Information() {
            return Medicalinf_Information;
        }

        public void setMedicalinf_Information(Medicalinf_Information[] Medicalinf_Information) {
            this.Medicalinf_Information = Medicalinf_Information;
        }

    }

    public static class Medicalinf_Information {

        private String Medical_Information;

        private String Medical_Information_Name;

        private String Medical_Information_Name2;

        public String getMedical_Information() {
            return Medical_Information;
        }

        public void setMedical_Information(String Medical_Information) {
            this.Medical_Information = Medical_Information;
        }

        public String getMedical_Information_Name() {
            return Medical_Information_Name;
        }

        public void setMedical_Information_Name(String Medical_Information_Name) {
            this.Medical_Information_Name = Medical_Information_Name;
        }

        public String getMedical_Information_Name2() {
            return Medical_Information_Name2;
        }

        public void setMedical_Information_Name2(String Medical_Information_Name2) {
            this.Medical_Information_Name2 = Medical_Information_Name2;
        }

    }

}
