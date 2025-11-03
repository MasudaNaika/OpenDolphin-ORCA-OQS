package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_insuranceinf1v2res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_insuranceinf1v2res {

    private Insuranceinfres insuranceinfres;

    public Insuranceinfres getInsuranceinfres() {
        return insuranceinfres;
    }

    public void setInsuranceinfres(Insuranceinfres insuranceinfres) {
        this.insuranceinfres = insuranceinfres;
    }

    public static class Insuranceinfres {

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Insurance_Information Insurance_Information;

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

        public Insurance_Information getInsurance_Information() {
            return Insurance_Information;
        }

        public void setInsurance_Information(Insurance_Information Insurance_Information) {
            this.Insurance_Information = Insurance_Information;
        }

    }

    public static class Insurance_Information {

        private String Base_Date;

        /**
         * 保険情報
         */
        private HealthInsurance_Information[] HealthInsurance_Information;

        /**
         * 公費情報
         */
        private PublicInsurance_Information[] PublicInsurance_Information;

        public String getBase_Date() {
            return Base_Date;
        }

        public void setBase_Date(String Base_Date) {
            this.Base_Date = Base_Date;
        }

        public HealthInsurance_Information[] getHealthInsurance_Information() {
            return HealthInsurance_Information;
        }

        public void setHealthInsurance_Information(HealthInsurance_Information[] HealthInsurance_Information) {
            this.HealthInsurance_Information = HealthInsurance_Information;
        }

        public PublicInsurance_Information[] getPublicInsurance_Information() {
            return PublicInsurance_Information;
        }

        public void setPublicInsurance_Information(PublicInsurance_Information[] PublicInsurance_Information) {
            this.PublicInsurance_Information = PublicInsurance_Information;
        }

    }

    public static class HealthInsurance_Information {

        /**
         * 保険の種類
         */
        private String InsuranceProvider_Class;

        private String InsuranceProvider_WholeName;

        /**
         * 法別区分
         */
        private String InsuranceProvider_Identification_Number;

        /**
         * 補助区分
         */
        private HealthInsuredPerson_Assistance_Info[] HealthInsuredPerson_Assistance_Info;

        public String getInsuranceProvider_Class() {
            return InsuranceProvider_Class;
        }

        public void setInsuranceProvider_Class(String InsuranceProvider_Class) {
            this.InsuranceProvider_Class = InsuranceProvider_Class;
        }

        public String getInsuranceProvider_WholeName() {
            return InsuranceProvider_WholeName;
        }

        public void setInsuranceProvider_WholeName(String InsuranceProvider_WholeName) {
            this.InsuranceProvider_WholeName = InsuranceProvider_WholeName;
        }

        public String getInsuranceProvider_Identification_Number() {
            return InsuranceProvider_Identification_Number;
        }

        public void setInsuranceProvider_Identification_Number(String InsuranceProvider_Identification_Number) {
            this.InsuranceProvider_Identification_Number = InsuranceProvider_Identification_Number;
        }

        public HealthInsuredPerson_Assistance_Info[] getHealthInsuredPerson_Assistance_Info() {
            return HealthInsuredPerson_Assistance_Info;
        }

        public void setHealthInsuredPerson_Assistance_Info(HealthInsuredPerson_Assistance_Info[] HealthInsuredPerson_Assistance_Info) {
            this.HealthInsuredPerson_Assistance_Info = HealthInsuredPerson_Assistance_Info;
        }

    }

    public static class PublicInsurance_Information {

        private String PublicInsurance_Class;

        private String PublicInsurance_Name;

        /**
         * 法別区分
         */
        private String PublicInsurance_Identification_Number;

        /**
         * 支払区分(未使用　老人公費用）
         */
        private String PublicInsurance_Paykbn_Number;

        public String getPublicInsurance_Class() {
            return PublicInsurance_Class;
        }

        public void setPublicInsurance_Class(String PublicInsurance_Class) {
            this.PublicInsurance_Class = PublicInsurance_Class;
        }

        public String getPublicInsurance_Name() {
            return PublicInsurance_Name;
        }

        public void setPublicInsurance_Name(String PublicInsurance_Name) {
            this.PublicInsurance_Name = PublicInsurance_Name;
        }

        public String getPublicInsurance_Identification_Number() {
            return PublicInsurance_Identification_Number;
        }

        public void setPublicInsurance_Identification_Number(String PublicInsurance_Identification_Number) {
            this.PublicInsurance_Identification_Number = PublicInsurance_Identification_Number;
        }

        public String getPublicInsurance_Paykbn_Number() {
            return PublicInsurance_Paykbn_Number;
        }

        public void setPublicInsurance_Paykbn_Number(String PublicInsurance_Paykbn_Number) {
            this.PublicInsurance_Paykbn_Number = PublicInsurance_Paykbn_Number;
        }

    }

    public static class HealthInsuredPerson_Assistance_Info {

        private String HealthInsuredPerson_Assistance;

        private String HealthInsuredPerson_Assistance_Name;

        private String HealthInsuredPerson_Assistance_Mode;

        public String getHealthInsuredPerson_Assistance() {
            return HealthInsuredPerson_Assistance;
        }

        public void setHealthInsuredPerson_Assistance(String HealthInsuredPerson_Assistance) {
            this.HealthInsuredPerson_Assistance = HealthInsuredPerson_Assistance;
        }

        public String getHealthInsuredPerson_Assistance_Name() {
            return HealthInsuredPerson_Assistance_Name;
        }

        public void setHealthInsuredPerson_Assistance_Name(String HealthInsuredPerson_Assistance_Name) {
            this.HealthInsuredPerson_Assistance_Name = HealthInsuredPerson_Assistance_Name;
        }

        public String getHealthInsuredPerson_Assistance_Mode() {
            return HealthInsuredPerson_Assistance_Mode;
        }

        public void setHealthInsuredPerson_Assistance_Mode(String HealthInsuredPerson_Assistance_Mode) {
            this.HealthInsuredPerson_Assistance_Mode = HealthInsuredPerson_Assistance_Mode;
        }

    }

}
