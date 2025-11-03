package open.dolphin.orca.pushapi;

/**
 * PushAPI subscription events.
 * "patient_infomation", not "information"
 *
 * @author pns
 * @author modified by masuda, Masudana Ika
 */
public interface SubscriptionEvent {

    // 受付通知
    public static final String ACCEPT = "patient_accept";           
    // 患者登録通知
    public static final String INFORMATION = "patient_infomation";
    // 診療行為通知
    public static final String ACCOUNT = "patient_account";
    // メモ登録通知
    public static final String MEMO = "patient_memo";
    // レセ電データ取得(一括)
    public static final String RECEIPTDATA_MAKE = "receiptdata_make";
    // 入退院登録通知
    public static final String PATIENT_HOSPITAL_STAY = "patient_hospital_stay";
    // 入院診療行為通知
    public static final String PATIENT_ADMISSION = "patient_admission"; 
    // マスタ取得
    public static final String MASTER_EXPORT = "master_export";
    // 中途終了データ受信通知
    public static final String MEDICALREQ = "receive_medicalreq";
    // 全イベント
    public static final String ALL = "*";
    
}
