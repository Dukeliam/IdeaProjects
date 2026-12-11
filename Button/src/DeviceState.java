public enum DeviceState {
    OFF,
    AUTO_OFF,
    ON,
    AUTO_ON;


    public DeviceState changeState() {
        switch (this) {
            case OFF -> {
                return AUTO_OFF;
            }
            case AUTO_OFF -> {
                return ON;
            }
            case ON -> {
                return AUTO_ON;
            }
            case AUTO_ON -> {
                return OFF;
            }
            default -> {
                return null;
            }
        }
    }
}
