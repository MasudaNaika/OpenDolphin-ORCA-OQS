package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 院内処方等登録要求 EPS-IF-401 EPSsiPIR14req.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_401 {

    public EPS_IF_401() {
    }

    /**
     * メッセージヘッダ部.
     */
    private MessageHeader MessageHeader;

    /**
     * メッセージボディ部.
     */
    private MessageBody MessageBody;

    public MessageHeader getMessageHeader() {
        if (MessageHeader == null) {
            MessageHeader = new MessageHeader();
        }
        return MessageHeader;
    }

    public void setMessageHeader(MessageHeader MessageHeader) {
        this.MessageHeader = MessageHeader;
    }

    public MessageBody getMessageBody() {
        if (MessageBody == null) {
            MessageBody = new MessageBody();
        }
        return MessageBody;
    }

    public void setMessageBody(MessageBody MessageBody) {
        this.MessageBody = MessageBody;
    }

    /**
     * メッセージヘッダ部.
     */
    public static class MessageHeader {

        public MessageHeader() {
        }

        /**
         * MedicalInstitutionCode.
         * 医療機関コード
         * 保険医療機関について定められた10桁のコード
         * （都道府県番号（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））半角。
         */
        private String MedicalInstitutionCode;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）要求ファイルに設定した値が結果ファイルで返却される。
         * 既存システムで固有に管理する項目で対となる要求ファイルと結果ファイルを紐付することが可能
         */
        private String ArbitraryFileIdentifier;

        public String getMedicalInstitutionCode() {
            return MedicalInstitutionCode;
        }

        public void setMedicalInstitutionCode(String MedicalInstitutionCode) {
            this.MedicalInstitutionCode = MedicalInstitutionCode;
        }

        public String getArbitraryFileIdentifier() {
            return ArbitraryFileIdentifier;
        }

        public void setArbitraryFileIdentifier(String ArbitraryFileIdentifier) {
            this.ArbitraryFileIdentifier = ArbitraryFileIdentifier;
        }

    }

    /**
     * メッセージボディ部.
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * ProcessingUnit.
         * 処理単位
         * 院内処方等情報登録単位
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<ProcessingUnit> ProcessingUnit;

        public List<ProcessingUnit> getProcessingUnit() {
            return ProcessingUnit;
        }

        public void setProcessingUnit(List<ProcessingUnit> ProcessingUnit) {
            this.ProcessingUnit = ProcessingUnit;
        }

        /**
         * 処理単位.
         * 院内処方等情報登録単位
         */
        public static class ProcessingUnit {

            public ProcessingUnit() {
            }

            /**
             * IdentificationNumber.
             * 識別番号
             * 院内処方等情報と紐づく一意の番号を設定1桁又は2桁の半角数字で記録する。
             * 01などの記録も可能
             */
            private String IdentificationNumber;

            /**
             * InPrescriptionInfo.
             * 院内処方等情報
             * 院内処方等情報ファイル（XML）をbase64エンコードした文字列エンコード前のレイアウト詳細は「電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）」を参照
             */
            private String InPrescriptionInfo;

            public String getIdentificationNumber() {
                return IdentificationNumber;
            }

            public void setIdentificationNumber(String IdentificationNumber) {
                this.IdentificationNumber = IdentificationNumber;
            }

            public String getInPrescriptionInfo() {
                return InPrescriptionInfo;
            }

            public void setInPrescriptionInfo(String InPrescriptionInfo) {
                this.InPrescriptionInfo = InPrescriptionInfo;
            }

        }

    }

}
