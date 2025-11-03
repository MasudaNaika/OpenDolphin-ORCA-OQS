package open.dolphin.oqs.bean;

import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.List;
import open.dolphin.common.util.AsItIsStrategy;

/**
 * 処方箋状況及び調剤結果リスト EPS-IF-214 EPSsiDIM04res.
 *
 * @author masuda, Masudana Ika
 */
@JsonRootName(value = "XmlMsg")
@JsonNaming(AsItIsStrategy.class)
public class EPS_IF_214 {

    public EPS_IF_214() {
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
         * DispensingResultList.
         * 調剤結果リスト
         * 調剤結果リストの配列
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

        public List<DispensingResultList> getDispensingResultList() {
            return DispensingResultList;
        }

        public void setDispensingResultList(List<DispensingResultList> DispensingResultList) {
            this.DispensingResultList = DispensingResultList;
        }

        /**
         * 調剤結果リスト.
         * 調剤結果リストの配列
         */
        public static class DispensingResultList {

            public DispensingResultList() {
            }

            /**
             * DispensingResultListType.
             * 調剤結果リスト種別
             * 調剤結果リストの種別を示す区分
             * （調剤結果（有効）／調剤結果（無効）／処方箋回収／調剤中）
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD006]を参照
             */
            private String DispensingResultListType;

            /**
             * DispensingResultId.
             * 調剤結果ID
             * 調剤結果を一意に決定する文字列（UUID)
             * 種別が調剤結果（有効）／調剤結果（無効）を示す場合のみ返却する。半角。
             */
            private String DispensingResultId;

            /**
             * MessageFlg.
             * 伝達事項フラグ
             * 次の診療までに医師に伝達したい事項があることを示すフラグ
             * 種別が調剤結果（有効）又は調剤結果（無効）の場合のみ返却する。
             * ※コード値は、別紙5-1_業務コード仕様（オン資格、電子処方箋、電カル情報共有）[EPSCD003]を参照
             */
            private String MessageFlg;

            /**
             * PrescriptionId.
             * 処方箋ID
             * 処方箋情報を一意に決定する文字列（UUID)
             * 種別が調剤結果（有効）／調剤結果（無効）の場合は参照処方箋IDを返却する。
             * 種別が処方箋回収の場合は回収された処方箋IDを返却する。
             * 種別が調剤中の場合は受付された処方箋IDを返却する。半角。
             */
            private String PrescriptionId;

            /**
             * CancelReason.
             * 回収理由
             * 処方箋回収の理由
             * 種別が処方箋回収を示す場合のみ返却する。全半角。
             */
            private String CancelReason;

            /**
             * UpdateDateTime (YYYYMMDDhhmmss).
             * 更新日時
             * 種別が調剤結果（有効）の場合は調剤結果の登録日時を返却する。
             * 種別が調剤結果（無効）の場合は調剤結果の更新日時を返却する。
             * 種別が処方箋回収の場合は処方箋情報の更新日時を返却する。
             * 種別が調剤中の場合は処方箋情報の受付日時を返却する。
             */
            private String UpdateDateTime;

            public String getDispensingResultListType() {
                return DispensingResultListType;
            }

            public void setDispensingResultListType(String DispensingResultListType) {
                this.DispensingResultListType = DispensingResultListType;
            }

            public String getDispensingResultId() {
                return DispensingResultId;
            }

            public void setDispensingResultId(String DispensingResultId) {
                this.DispensingResultId = DispensingResultId;
            }

            public String getMessageFlg() {
                return MessageFlg;
            }

            public void setMessageFlg(String MessageFlg) {
                this.MessageFlg = MessageFlg;
            }

            public String getPrescriptionId() {
                return PrescriptionId;
            }

            public void setPrescriptionId(String PrescriptionId) {
                this.PrescriptionId = PrescriptionId;
            }

            public String getCancelReason() {
                return CancelReason;
            }

            public void setCancelReason(String CancelReason) {
                this.CancelReason = CancelReason;
            }

            public String getUpdateDateTime() {
                return UpdateDateTime;
            }

            public void setUpdateDateTime(String UpdateDateTime) {
                this.UpdateDateTime = UpdateDateTime;
            }

        }

    }

}
