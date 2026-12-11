import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OneButtonTest {

    @BeforeEach
    public void setup() {
        OneButton button = new OneButton();
    }

    @Test
    public void testThatDevicestateIsOff() {
        OneButton button = new OneButton();

        Assertions.assertEquals(DeviceState.OFF, button.getCurrentState());
    }

    public void testThatButtonChangeStateFromOff_To_Auto_Off() {
        OneButton button = new OneButton();

        button.click();
        Assertions.assertEquals(DeviceState.AUTO_OFF, button.getCurrentState());
    }

    public void testThatButtonChangeStateFromAuto_Off_To_On() {
        OneButton button = new OneButton();

        button.click();
        button.click();
        Assertions.assertEquals(DeviceState.ON, button.getCurrentState());
    }

    @Test
    public void testThatButtonChangesStateFromOnToAutoOn() {
        OneButton button = new OneButton();

        button.click();
        button.click();
        button.click();

        Assertions.assertEquals(DeviceState.AUTO_ON, button.getCurrentState());
    }

    @Test
    public void testThatButtonChangesStateFromAutoOnToOff() {
        OneButton button = new OneButton();

        button.click();
        button.click();
        button.click();
        button.click();

        Assertions.assertEquals(DeviceState.OFF, button.getCurrentState());
    }
}
