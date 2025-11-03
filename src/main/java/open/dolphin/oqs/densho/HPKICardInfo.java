package open.dolphin.oqs.densho;

/**
 * 医籍番号・氏名・PIN・公開鍵を保持するクラス.
 *
 * @author Masudana Ika
 */
public class HPKICardInfo {

    private long cardId;
    private String doctorName;
    private String licenseId;
    private int allowedRetry;
    private String pin;
    private byte[] x509certs;

    public long getCardId() {
        return cardId;
    }

    public void setCardId(long cardId) {
        this.cardId = cardId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getLicenseId() {
        return licenseId;
    }

    public void setLicenseId(String licenseId) {
        this.licenseId = licenseId;
    }

    public int getAllowedRetry() {
        return allowedRetry;
    }

    public void setAllowedRetry(int allowedRetry) {
        this.allowedRetry = allowedRetry;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public byte[] getX509certs() {
        return x509certs;
    }

    public void setX509certs(byte[] x509certs) {
        this.x509certs = x509certs;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d", licenseId, doctorName, allowedRetry);
    }

}
