package open.dolphin.orca.orcaapi;

/**
 *
 * @author masuda, Masudana Ika
 */
public class OrcaApiException extends Exception {
    
    private String apiResult;

    private String apiResultMessage;

    public OrcaApiException(String apiResult, String apiResultMessage, String message) {
        super(message);
        this.apiResult = apiResult;
        this.apiResultMessage = apiResultMessage;
    }

    public String getApiResult() {
        return apiResult;
    }

    public void setApiResult(String apiResult) {
        this.apiResult = apiResult;
    }

    public String getApiResultMessage() {
        return apiResultMessage;
    }

    public void setApiResultMessage(String apiResultMessage) {
        this.apiResultMessage = apiResultMessage;
    }
  
}
