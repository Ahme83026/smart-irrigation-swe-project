package domain;

public class SmartGate {

    private boolean gateState;

    private String illegalFlowSuspicion;

    private java.time.LocalDateTime stateChangeTime;

    private double canalCapacity;

    private double openingLimit;

    private SmartDevices device;

    /**
     * Default constructor
     */
    public SmartGate() {
    }

    public void reportMalfunction(int deviceID) {
        // TODO implement here
    }
}
