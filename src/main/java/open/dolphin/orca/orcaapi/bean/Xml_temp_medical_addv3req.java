package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_temp_medical_addv3req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_temp_medical_addv3req {

    private Temp_medical_addv3req temp_medical_addv3req;

    public Temp_medical_addv3req getTemp_medical_addv3req() {
        return temp_medical_addv3req;
    }

    public void setTemp_medical_addv3req(Temp_medical_addv3req temp_medical_addv3req) {
        this.temp_medical_addv3req = temp_medical_addv3req;
    }

    public static class Temp_medical_addv3req {

        private String Request_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private Processing_Information[] Processing_Information;

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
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

        public Processing_Information[] getProcessing_Information() {
            return Processing_Information;
        }

        public void setProcessing_Information(Processing_Information[] Processing_Information) {
            this.Processing_Information = Processing_Information;
        }

    }

    public static class Processing_Information {

        private String Program_Name;

        private Parameter_Information[] Parameter_Information;

        public String getProgram_Name() {
            return Program_Name;
        }

        public void setProgram_Name(String Program_Name) {
            this.Program_Name = Program_Name;
        }

        public Parameter_Information[] getParameter_Information() {
            return Parameter_Information;
        }

        public void setParameter_Information(Parameter_Information[] Parameter_Information) {
            this.Parameter_Information = Parameter_Information;
        }

    }

    public static class Parameter_Information {

        private String Parm_No;

        private String Parm_Class;

        private String Parm_Value;

        public String getParm_No() {
            return Parm_No;
        }

        public void setParm_No(String Parm_No) {
            this.Parm_No = Parm_No;
        }

        public String getParm_Class() {
            return Parm_Class;
        }

        public void setParm_Class(String Parm_Class) {
            this.Parm_Class = Parm_Class;
        }

        public String getParm_Value() {
            return Parm_Value;
        }

        public void setParm_Value(String Parm_Value) {
            this.Parm_Value = Parm_Value;
        }

    }

}
