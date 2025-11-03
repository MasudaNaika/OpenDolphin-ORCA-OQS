package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 重複投薬等チェック事前処理結果 EPS-IF-102 EPSsiDMP01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_102 {

    public EPS_IF_102() {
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
         * 保険医療機関・薬局について定められた10桁のコード
         * （都道府県コード（2桁）＋点数表番号（1桁）＋医療機関（薬局）コード（7桁））半角。
         */
        private String MedicalInstitutionCode;

        /**
         * ArbitraryFileIdentifier.
         * 任意のファイル識別子（医療機関固有項目）
         * 医療機関ごとに使用できる項目（使用は任意）要求ファイルの情報をそのまま転記する。
         */
        private String ArbitraryFileIdentifier;

        /**
         * CharacterCodeIdentifier.
         * 文字コード識別
         * 結果ファイル出力用の文字コードを指定する識別コード。0（UTF-8）固定とする。
         * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[OQSCD005]を参照
         */
        private String CharacterCodeIdentifier;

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

        public String getCharacterCodeIdentifier() {
            return CharacterCodeIdentifier;
        }

        public void setCharacterCodeIdentifier(String CharacterCodeIdentifier) {
            this.CharacterCodeIdentifier = CharacterCodeIdentifier;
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

    }

}
