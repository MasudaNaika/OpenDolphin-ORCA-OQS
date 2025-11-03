package open.dolphin.orca.orcaapi.bean;

/**
 * Xml_hsacctmodv2req.
 *
 * @author masuda, Masudana Ika
 */
@OrcaXml2RootElement(name = "data")
public class Xml_hsacctmodv2req {

    private Hsacctmodv2req private_objects;

    public Hsacctmodv2req getPrivate_objects() {
        return private_objects;
    }

    public void setPrivate_objects(Hsacctmodv2req private_objects) {
        this.private_objects = private_objects;
    }

    public static class Hsacctmodv2req {

        private String Save_Request;

        private String Request_Number;

        private String Patient_ID;

        private String Admission_Date;

        private String End_Month;

        private String Perform_Date;

        private String End_Date;

        private Meal_Information[] Meal_Information;

        private String Patient_Status;

        private String Room_Charge;

        public String getSave_Request() {
            return Save_Request;
        }

        public void setSave_Request(String Save_Request) {
            this.Save_Request = Save_Request;
        }

        public String getRequest_Number() {
            return Request_Number;
        }

        public void setRequest_Number(String Request_Number) {
            this.Request_Number = Request_Number;
        }

        public String getPatient_ID() {
            return Patient_ID;
        }

        public void setPatient_ID(String Patient_ID) {
            this.Patient_ID = Patient_ID;
        }

        public String getAdmission_Date() {
            return Admission_Date;
        }

        public void setAdmission_Date(String Admission_Date) {
            this.Admission_Date = Admission_Date;
        }

        public String getEnd_Month() {
            return End_Month;
        }

        public void setEnd_Month(String End_Month) {
            this.End_Month = End_Month;
        }

        public String getPerform_Date() {
            return Perform_Date;
        }

        public void setPerform_Date(String Perform_Date) {
            this.Perform_Date = Perform_Date;
        }

        public String getEnd_Date() {
            return End_Date;
        }

        public void setEnd_Date(String End_Date) {
            this.End_Date = End_Date;
        }

        public Meal_Information[] getMeal_Information() {
            return Meal_Information;
        }

        public void setMeal_Information(Meal_Information[] Meal_Information) {
            this.Meal_Information = Meal_Information;
        }

        public String getPatient_Status() {
            return Patient_Status;
        }

        public void setPatient_Status(String Patient_Status) {
            this.Patient_Status = Patient_Status;
        }

        public String getRoom_Charge() {
            return Room_Charge;
        }

        public void setRoom_Charge(String Room_Charge) {
            this.Room_Charge = Room_Charge;
        }

    }

    public static class Meal_Information {

        private String Meal_Time;

        private String Meal_Type;

        private String Meal_Dates;

        private String Meal_SameAfter;

        public String getMeal_Time() {
            return Meal_Time;
        }

        public void setMeal_Time(String Meal_Time) {
            this.Meal_Time = Meal_Time;
        }

        public String getMeal_Type() {
            return Meal_Type;
        }

        public void setMeal_Type(String Meal_Type) {
            this.Meal_Type = Meal_Type;
        }

        public String getMeal_Dates() {
            return Meal_Dates;
        }

        public void setMeal_Dates(String Meal_Dates) {
            this.Meal_Dates = Meal_Dates;
        }

        public String getMeal_SameAfter() {
            return Meal_SameAfter;
        }

        public void setMeal_SameAfter(String Meal_SameAfter) {
            this.Meal_SameAfter = Meal_SameAfter;
        }

    }

}
