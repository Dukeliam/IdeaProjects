
public class OneButton {

    private DeviceState currentState;

    public OneButton() {
        currentState = DeviceState.OFF;
    }

    public DeviceState getCurrentState() {
        return currentState;
    }

    public void click() {
        currentState = currentState.changeState();
    }
}
