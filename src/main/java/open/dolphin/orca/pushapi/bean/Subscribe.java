package open.dolphin.orca.pushapi.bean;

/**
 * Subscribe Command.
 *
 * @author pns
 */
public final class Subscribe extends PushCommand {
    
    public Subscribe(String event) {
        setCommand(SUBSCRIBE);
        setEvent(event);
    }

}
