package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋状況及び調剤結果（処方箋単位）※リフィル対応済みの場合 EPS-IF-218-2 EPSsiDIM06res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_218_2 {

    public EPS_IF_218_2() {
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
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）要求ファイルの情報をそのまま転記する。
         */
        private String ArbitraryFileIdentifier;

        /**
         * SegmentOfResult.
         * 処理結果区分
         * ファイル単位で電子処方箋管理サービスの処理結果を表す区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD003]を参照処理結果区分が正常終了を示す場合のみ、メッセージボディ部を返却する。
         */
        private String SegmentOfResult;

        /**
         * ErrorCode.
         * エラーコード
         * 処理結果区分が正常終了以外を示す場合、エラー内容に準ずるコードを設定する。
         * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
         */
        private String ErrorCode;

        /**
         * ErrorMessage.
         * エラーメッセージ
         * 処理結果区分が正常終了以外を示す場合、エラー内容を設定する。全半角。
         */
        private String ErrorMessage;

        /**
         * CharacterCodeIdentifier.
         * 文字コード識別
         * 結果ファイル出力用の文字コードを指定する識別コード。0（UTF-8）固定とする。
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD005]を参照
         */
        private String CharacterCodeIdentifier;

        public String getArbitraryFileIdentifier() {
            return ArbitraryFileIdentifier;
        }

        public void setArbitraryFileIdentifier(String ArbitraryFileIdentifier) {
            this.ArbitraryFileIdentifier = ArbitraryFileIdentifier;
        }

        public String getSegmentOfResult() {
            return SegmentOfResult;
        }

        public void setSegmentOfResult(String SegmentOfResult) {
            this.SegmentOfResult = SegmentOfResult;
        }

        public String getErrorCode() {
            return ErrorCode;
        }

        public void setErrorCode(String ErrorCode) {
            this.ErrorCode = ErrorCode;
        }

        public String getErrorMessage() {
            return ErrorMessage;
        }

        public void setErrorMessage(String ErrorMessage) {
            this.ErrorMessage = ErrorMessage;
        }

        public String getCharacterCodeIdentifier() {
            return CharacterCodeIdentifier;
        }

        public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
            this.CharacterCodeIdentifier = CharacterCodeIdentifier;
        }

    }

    /**
     * メッセージボディ部.
     */
    public static class MessageBody {

        public MessageBody() {
        }

        /**
         * ProcessingResultStatus.
         * 処理結果状況
         * 電子処方箋管理サービスシステムの処理結果を表す区分
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD004]を参照
         */
        private String ProcessingResultStatus;

        /**
         * ProcessingResultCode.
         * 処理結果コード
         * 処理結果状況がエラーを示す場合、エラー内容に準ずるコードを返却する。正常処理を示すコードが設定された場合は、処理状況に付帯情報が存在する時のみコードを返却する。
         * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
         */
        private String ProcessingResultCode;

        /**
         * ProcessingResultMessage.
         * 処理結果メッセージ
         * 処理結果状況がエラーを示す場合、エラー内容を返却する。
         * 処理状況に付帯情報が存在する時のみ、処理結果メッセージを返却する。全半角。
         */
        private String ProcessingResultMessage;

        /**
         * PrescriptionStatus.
         * 電子処方箋管理サービスステータス
         * 該当処方箋の状態に応じて以下のいずれかのメッセージを返却する。
         * ・当該処方箋は処方箋取消されています。
         * ・薬局にて受付されていません。
         * ・薬局にて調剤中です。
         * ・薬局にて調剤済です。
         * ・薬局にて回収済です。
         */
        private String PrescriptionStatus;

        /**
         * ReceptionPharmacyCode.
         * 受付薬局コード
         * 受付した薬局コードを設定。
         */
        private String ReceptionPharmacyCode;

        /**
         * ReceptionPharmacyName.
         * 受付薬局名称
         * 受付した薬局名称を設定。
         */
        private String ReceptionPharmacyName;

        /**
         * DispensingResultList.
         * 調剤結果リスト
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<DispensingResultList> DispensingResultList;

        public String getProcessingResultStatus() {
            return ProcessingResultStatus;
        }

        public void setProcessingResultStatus(String ProcessingResultStatus) {
            this.ProcessingResultStatus = ProcessingResultStatus;
        }

        public String getProcessingResultCode() {
            return ProcessingResultCode;
        }

        public void setProcessingResultCode(String ProcessingResultCode) {
            this.ProcessingResultCode = ProcessingResultCode;
        }

        public String getProcessingResultMessage() {
            return ProcessingResultMessage;
        }

        public void setProcessingResultMessage(String ProcessingResultMessage) {
            this.ProcessingResultMessage = ProcessingResultMessage;
        }

        public String getPrescriptionStatus() {
            return PrescriptionStatus;
        }

        public void setPrescriptionStatus(String PrescriptionStatus) {
            this.PrescriptionStatus = PrescriptionStatus;
        }

        public String getReceptionPharmacyCode() {
            return ReceptionPharmacyCode;
        }

        public void setReceptionPharmacyCode(String ReceptionPharmacyCode) {
            this.ReceptionPharmacyCode = ReceptionPharmacyCode;
        }

        public String getReceptionPharmacyName() {
            return ReceptionPharmacyName;
        }

        public void setReceptionPharmacyName(String ReceptionPharmacyName) {
            this.ReceptionPharmacyName = ReceptionPharmacyName;
        }

        public List<DispensingResultList> getDispensingResultList() {
            return DispensingResultList;
        }

        public void setDispensingResultList(List<DispensingResultList> DispensingResultList) {
            this.DispensingResultList = DispensingResultList;
        }

        /**
         * 調剤結果リスト.
         */
        public static class DispensingResultList {

            public DispensingResultList() {
            }

            /**
             * DispensingTimes.
             * 調剤回数
             * リフィル処方箋以外の調剤結果の場合は「1」のみ
             * リフィル処方箋の調剤結果の場合は「1」～「3」
             */
            private String DispensingTimes;

            /**
             * MessageFlg.
             * 伝達事項フラグ
             * 次の診療までに医師に伝達したい事項があることを示すフラグ
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD003]を参照
             */
            private String MessageFlg;

            /**
             * DispensingResult.
             * 調剤結果
             * 調剤結果（XML）をbase64エンコードした文字列デコード後のレイアウト詳細は「電子処方箋管理サービスで取り扱うファイルの記録条件仕様（調剤編）」を参照
             */
            private String DispensingResult;

            public String getDispensingTimes() {
                return DispensingTimes;
            }

            public void setDispensingTimes(String DispensingTimes) {
                this.DispensingTimes = DispensingTimes;
            }

            public String getMessageFlg() {
                return MessageFlg;
            }

            public void setMessageFlg(String MessageFlg) {
                this.MessageFlg = MessageFlg;
            }

            public String getDispensingResult() {
                return DispensingResult;
            }

            public void setDispensingResult(String DispensingResult) {
                this.DispensingResult = DispensingResult;
            }

        }

    }

}
