package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;
import open.dolphin.common.util.ToNumberSerializer;

/**
 * 院内処方等登録結果 EPS-IF-402 EPSsiPIR14res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_402 {

    public EPS_IF_402() {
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
         * NumberOfProcessingResult.
         * 総処理件数
         * 処理結果区分が正常終了を示す場合に、電子処方箋管理サービスの機能により実行された処理件数を返却する。
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String NumberOfProcessingResult;

        /**
         * NumberOfNormalProcessing.
         * 処理件数（正常）
         * 処理件数のうち、正常処理が完了した件数
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String NumberOfNormalProcessing;

        /**
         * NumberOfError.
         * 処理件数（エラー）
         * 処理件数のうち、エラーが発生した件数
         */
        @JsonSerialize(using = ToNumberSerializer.class)
        private String NumberOfError;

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

        public String getNumberOfProcessingResult() {
            return NumberOfProcessingResult;
        }

        public void setNumberOfProcessingResult(String NumberOfProcessingResult) {
            this.NumberOfProcessingResult = NumberOfProcessingResult;
        }

        public String getNumberOfNormalProcessing() {
            return NumberOfNormalProcessing;
        }

        public void setNumberOfNormalProcessing(String NumberOfNormalProcessing) {
            this.NumberOfNormalProcessing = NumberOfNormalProcessing;
        }

        public String getNumberOfError() {
            return NumberOfError;
        }

        public void setNumberOfError(String NumberOfError) {
            this.NumberOfError = NumberOfError;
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
         * ProcessingResultUnit.
         * 院内処方等登録単位
         * 院内処方等登録単位で複数件設定される。
         */
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<ProcessingResultUnit> ProcessingResultUnit;

        public List<ProcessingResultUnit> getProcessingResultUnit() {
            return ProcessingResultUnit;
        }

        public void setProcessingResultUnit(List<ProcessingResultUnit> ProcessingResultUnit) {
            this.ProcessingResultUnit = ProcessingResultUnit;
        }

        /**
         * 院内処方等登録単位.
         * 院内処方等登録単位で複数件設定される。
         */
        public static class ProcessingResultUnit {

            public ProcessingResultUnit() {
            }

            /**
             * IdentificationNumber.
             * 識別番号
             * 院内処方等情報と紐づく一意の番号を設定要求ファイルの情報をそのまま転記する。
             */
            private String IdentificationNumber;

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
             * ※処理結果状況がエラーを示す場合であっても、XML形式チェック結果、CSV形式チェック結果でエラー（失敗）となった場合（アラートは除く）は当該項目にはコードを設定しない。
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
             * InPrescriptionId.
             * 院内処方等ID
             * 登録した院内処方等情報を一意に決定する文字列（UUID)半角。
             */
            private String InPrescriptionId;

            /**
             * InPrescriptionInfo.
             * 院内処方等情報
             * 院内処方等情報ファイル（XML）をbase64エンコードした文字列エンコード前のレイアウト詳細は「電子処方箋管理サービスで取り扱うファイルの記録条件仕様（院内処方編）」を参照
             */
            private String InPrescriptionInfo;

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

            public String getIdentificationNumber() {
                return IdentificationNumber;
            }

            public void setIdentificationNumber(String IdentificationNumber) {
                this.IdentificationNumber = IdentificationNumber;
            }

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

            public String getInPrescriptionId() {
                return InPrescriptionId;
            }

            public void setInPrescriptionId(String InPrescriptionId) {
                this.InPrescriptionId = InPrescriptionId;
            }

            public String getInPrescriptionInfo() {
                return InPrescriptionInfo;
            }

            public void setInPrescriptionInfo(String InPrescriptionInfo) {
                this.InPrescriptionInfo = InPrescriptionInfo;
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

    }

}
