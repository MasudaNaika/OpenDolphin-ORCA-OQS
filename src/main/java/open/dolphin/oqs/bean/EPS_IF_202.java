package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋登録結果 EPS-IF-202 EPSsiPIR01res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_202 {

    public EPS_IF_202() {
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
         * ※処理結果状況がエラーを示す場合であっても、XML形式チェック結果、CSV形式チェック結果、署名検証結果ステータスでエラー（失敗）となった場合（アラートは除く）は当該項目にはコードを設定しない。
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
         * PrescriptionId.
         * 処方箋ID
         * 登録した処方箋情報を一意に決定する文字列（UUID)半角。
         */
        private String PrescriptionId;

        /**
         * AccessCode.
         * 引換番号
         * 処方箋を取得するための番号半角。
         */
        private String AccessCode;

        /**
         * XmlCheckResultList.
         * XML形式チェック結果
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<XmlCheckResultList> XmlCheckResultList;

        /**
         * CsvCheckResultList.
         * CSV形式チェック結果
         * XML形式チェックでエラーが発生した場合（アラートは除く）、CSVチェックは行わないため、返却しない。
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<CsvCheckResultList> CsvCheckResultList;

        /**
         * VerifyResultList.
         * 署名検証結果リスト
         * 処方箋発行形態が電子の場合、PrescriptionSignの署名検証結果リストを返却する。
         * 処方箋発行形態が紙の場合、署名検証結果リストは返却しない。
         * XML形式チェック、CSV形式チェックでエラーとなった場合（アラートは除く）、署名検証を行わないため、返却しない。
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<VerifyResultList> VerifyResultList;

        /**
         * GenerateSignResult.
         * 署名生成結果
         * 署名生成（タイムスタンプ・検証情報付与）の結果
         * 処方箋発行形態が電子の場合で、かつ署名検証結果リストのステータスが
         * 「0:成功」の場合のみ、署名生成結果を返却する。
         * 処方箋発行形態が紙の場合、署名生成結果は返却しない。
         */
        private GenerateSignResult GenerateSignResult;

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

        public String getPrescriptionId() {
            return PrescriptionId;
        }

        public void setPrescriptionId(String PrescriptionId) {
            this.PrescriptionId = PrescriptionId;
        }

        public String getAccessCode() {
            return AccessCode;
        }

        public void setAccessCode(String AccessCode) {
            this.AccessCode = AccessCode;
        }

        public List<XmlCheckResultList> getXmlCheckResultList() {
            return XmlCheckResultList;
        }

        public void setXmlCheckResultList(List<XmlCheckResultList> XmlCheckResultList) {
            this.XmlCheckResultList = XmlCheckResultList;
        }

        public List<CsvCheckResultList> getCsvCheckResultList() {
            return CsvCheckResultList;
        }

        public void setCsvCheckResultList(List<CsvCheckResultList> CsvCheckResultList) {
            this.CsvCheckResultList = CsvCheckResultList;
        }

        public List<VerifyResultList> getVerifyResultList() {
            return VerifyResultList;
        }

        public void setVerifyResultList(List<VerifyResultList> VerifyResultList) {
            this.VerifyResultList = VerifyResultList;
        }

        public GenerateSignResult getGenerateSignResult() {
            return GenerateSignResult;
        }

        public void setGenerateSignResult(GenerateSignResult GenerateSignResult) {
            this.GenerateSignResult = GenerateSignResult;
        }

        /**
         * XML形式チェック結果.
         */
        public static class XmlCheckResultList {

            public XmlCheckResultList() {
            }

            /**
             * ResultCode.
             * 結果コード
             * XML形式チェックでエラーが発生した場合、エラー内容に準ずるコードを返却する。
             * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
             */
            private String ResultCode;

            /**
             * ResultMessage.
             * 結果メッセージ
             * 上記の結果コードに対応するエラーメッセージ全半角。
             */
            private String ResultMessage;

            public String getResultCode() {
                return ResultCode;
            }

            public void setResultCode(String ResultCode) {
                this.ResultCode = ResultCode;
            }

            public String getResultMessage() {
                return ResultMessage;
            }

            public void setResultMessage(String ResultMessage) {
                this.ResultMessage = ResultMessage;
            }

        }

        /**
         * CSV形式チェック結果.
         * XML形式チェックでエラーが発生した場合（アラートは除く）、CSVチェックは行わないため、返却しない。
         */
        public static class CsvCheckResultList {

            public CsvCheckResultList() {
            }

            /**
             * ResultCode.
             * 結果コード
             * CSV形式チェックでエラーが発生した場合、エラー内容に準ずるコードを返却する。
             * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
             */
            private String ResultCode;

            /**
             * ResultMessage.
             * 結果メッセージ
             * 上記の結果コードに対応するエラーメッセージ全半角。
             */
            private String ResultMessage;

            public String getResultCode() {
                return ResultCode;
            }

            public void setResultCode(String ResultCode) {
                this.ResultCode = ResultCode;
            }

            public String getResultMessage() {
                return ResultMessage;
            }

            public void setResultMessage(String ResultMessage) {
                this.ResultMessage = ResultMessage;
            }

        }

        /**
         * 署名検証結果リスト.
         * 処方箋発行形態が電子の場合、PrescriptionSignの署名検証結果リストを返却する。
         * 処方箋発行形態が紙の場合、署名検証結果リストは返却しない。
         * XML形式チェック、CSV形式チェックでエラーとなった場合（アラートは除く）、署名検証を行わないため、返却しない。
         */
        public static class VerifyResultList {

            public VerifyResultList() {
            }

            /**
             * Status.
             * ステータス
             * 署名検証ステータス
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD002]を参照
             */
            private String Status;

            /**
             * Message.
             * メッセージ
             * 署名検証の結果メッセージ全半角。
             */
            private String Message;

            /**
             * SignId.
             * 署名ID
             * 署名検証対象の署名ID(PrescriptionSignまたはDispensingSign)
             */
            private String SignId;

            /**
             * FailureReasons.
             * 署名検証失敗理由リスト
             * 署名検証失敗理由リスト
             * 署名検証結果リストのステータスが「3:失敗」の場合のみ、署名検証失敗理由リストを返却する。ただし署名検証結果リストのステータスが「3:失敗」でもロール確認に失敗、またはOID判定に失敗した場合は署名検証失敗理由リストは返却しない。
             */
            @JacksonXmlElementWrapper(useWrapping = false)
            private List<FailureReasons> FailureReasons;

            public String getStatus() {
                return Status;
            }

            public void setStatus(String Status) {
                this.Status = Status;
            }

            public String getMessage() {
                return Message;
            }

            public void setMessage(String Message) {
                this.Message = Message;
            }

            public String getSignId() {
                return SignId;
            }

            public void setSignId(String SignId) {
                this.SignId = SignId;
            }

            public List<FailureReasons> getFailureReasons() {
                return FailureReasons;
            }

            public void setFailureReasons(List<FailureReasons> FailureReasons) {
                this.FailureReasons = FailureReasons;
            }

        }

        /**
         * 署名検証失敗理由リスト.
         * 署名検証失敗理由リスト
         * 署名検証結果リストのステータスが「3:失敗」の場合のみ、署名検証失敗理由リストを返却する。ただし署名検証結果リストのステータスが「3:失敗」でもロール確認に失敗、またはOID判定に失敗した場合は署名検証失敗理由リストは返却しない。
         */
        public static class FailureReasons {

            public FailureReasons() {
            }

            /**
             * MessageKey.
             * メッセージキー
             * 検証結果コード値
             */
            private String MessageKey;

            /**
             * MessageCode.
             * メッセージコード
             * 署名検証が失敗した場合、失敗理由に準ずるコードを返却する。
             * ※コード値は、別紙6-1_処理結果コード（オン資格、電子処方箋、電カル情報共有）を参照
             */
            private String MessageCode;

            /**
             * Message.
             * メッセージ
             * 検証結果メッセージ全半角。
             */
            private String Message;

            public String getMessageKey() {
                return MessageKey;
            }

            public void setMessageKey(String MessageKey) {
                this.MessageKey = MessageKey;
            }

            public String getMessageCode() {
                return MessageCode;
            }

            public void setMessageCode(String MessageCode) {
                this.MessageCode = MessageCode;
            }

            public String getMessage() {
                return Message;
            }

            public void setMessage(String Message) {
                this.Message = Message;
            }

        }

        /**
         * 署名生成結果.
         * 署名生成（タイムスタンプ・検証情報付与）の結果
         * 処方箋発行形態が電子の場合で、かつ署名検証結果リストのステータスが
         * 「0:成功」の場合のみ、署名生成結果を返却する。
         * 処方箋発行形態が紙の場合、署名生成結果は返却しない。
         */
        public static class GenerateSignResult {

            public GenerateSignResult() {
            }

            /**
             * GenerateSignStatus.
             * 結果ステータス
             * 署名生成（タイムスタンプ・検証情報付与）の結果ステータス
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD004]を参照
             */
            private String GenerateSignStatus;

            /**
             * GenerateSignMessage.
             * 結果メッセージ
             * 署名生成（タイムスタンプ・検証情報付与）の結果メッセージ全半角。
             */
            private String GenerateSignMessage;

            public String getGenerateSignStatus() {
                return GenerateSignStatus;
            }

            public void setGenerateSignStatus(String GenerateSignStatus) {
                this.GenerateSignStatus = GenerateSignStatus;
            }

            public String getGenerateSignMessage() {
                return GenerateSignMessage;
            }

            public void setGenerateSignMessage(String GenerateSignMessage) {
                this.GenerateSignMessage = GenerateSignMessage;
            }

        }

    }

}
