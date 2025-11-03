package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_temp_medical_addv3res.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "xmlio2")
public class Xml_temp_medical_addv3res {

    private Temp_medical_addv3res temp_medical_addv3res;

    public Temp_medical_addv3res getTemp_medical_addv3res() {
        return temp_medical_addv3res;
    }

    public void setTemp_medical_addv3res(Temp_medical_addv3res temp_medical_addv3res) {
        this.temp_medical_addv3res = temp_medical_addv3res;
    }

    public static class Temp_medical_addv3res {

        private String Request_Number;

        private String Response_Number;

        private String Karte_Uid;

        private String Orca_Uid;

        private String Information_Date;

        private String Information_Time;

        private String Api_Result;

        private String Api_Result_Message;

        private String Reskey;

        private Err_Processing_Information[] Err_Processing_Information;

        private Processing_Information[] Processing_Information;

        private String Output_Count;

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

        public Err_Processing_Information[] getErr_Processing_Information() {
            return Err_Processing_Information;
        }

        public void setErr_Processing_Information(Err_Processing_Information[] Err_Processing_Information) {
            this.Err_Processing_Information = Err_Processing_Information;
        }

        public Processing_Information[] getProcessing_Information() {
            return Processing_Information;
        }

        public void setProcessing_Information(Processing_Information[] Processing_Information) {
            this.Processing_Information = Processing_Information;
        }

        public String getOutput_Count() {
            return Output_Count;
        }

        public void setOutput_Count(String Output_Count) {
            this.Output_Count = Output_Count;
        }

        public Data_Id_Information[] getData_Id_Information() {
            return Data_Id_Information;
        }

        public void setData_Id_Information(Data_Id_Information[] Data_Id_Information) {
            this.Data_Id_Information = Data_Id_Information;
        }

    }

    public static class Err_Processing_Information {

        private String Err_Program_Name;

        private String Err_Program_Label;

        private Err_Parameter_Information[] Err_Parameter_Information;

        private String Error_Code;

        private String Error_Message;

        public String getErr_Program_Name() {
            return Err_Program_Name;
        }

        public void setErr_Program_Name(String Err_Program_Name) {
            this.Err_Program_Name = Err_Program_Name;
        }

        public String getErr_Program_Label() {
            return Err_Program_Label;
        }

        public void setErr_Program_Label(String Err_Program_Label) {
            this.Err_Program_Label = Err_Program_Label;
        }

        public Err_Parameter_Information[] getErr_Parameter_Information() {
            return Err_Parameter_Information;
        }

        public void setErr_Parameter_Information(Err_Parameter_Information[] Err_Parameter_Information) {
            this.Err_Parameter_Information = Err_Parameter_Information;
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

    public static class Processing_Information {

        private String Program_Name;

        private String Program_Label;

        public String getProgram_Name() {
            return Program_Name;
        }

        public void setProgram_Name(String Program_Name) {
            this.Program_Name = Program_Name;
        }

        public String getProgram_Label() {
            return Program_Label;
        }

        public void setProgram_Label(String Program_Label) {
            this.Program_Label = Program_Label;
        }

    }

    public static class Data_Id_Information {

        private String Data_Id;

        private String Print_Id;

        public String getData_Id() {
            return Data_Id;
        }

        public void setData_Id(String Data_Id) {
            this.Data_Id = Data_Id;
        }

        public String getPrint_Id() {
            return Print_Id;
        }

        public void setPrint_Id(String Print_Id) {
            this.Print_Id = Print_Id;
        }

    }

    public static class Err_Parameter_Information {

        private String Err_Parm_No;

        private String Err_Parm_Class;

        private String Err_Parm_Value;

        public String getErr_Parm_No() {
            return Err_Parm_No;
        }

        public void setErr_Parm_No(String Err_Parm_No) {
            this.Err_Parm_No = Err_Parm_No;
        }

        public String getErr_Parm_Class() {
            return Err_Parm_Class;
        }

        public void setErr_Parm_Class(String Err_Parm_Class) {
            this.Err_Parm_Class = Err_Parm_Class;
        }

        public String getErr_Parm_Value() {
            return Err_Parm_Value;
        }

        public void setErr_Parm_Value(String Err_Parm_Value) {
            this.Err_Parm_Value = Err_Parm_Value;
        }

    }

}
