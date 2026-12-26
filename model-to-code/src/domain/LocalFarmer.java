package domain;

import java.util.List;

public class LocalFarmer {

    private int farmerID;

    private String name;

    private String nationalID;

    private String phoneNumber;

    private String smsOrApp;

    private String secondContact;

    private List<Plot> plots;

    private Quota quota;

    private List<SlotPreference> slotPreferences;

    private List<IrrigationTurn> irrigationTurns;

    private Notification notification;

    /**
     * Default constructor
     */
    public LocalFarmer() {
    }

    public Plot addPlot(double area, String soilType, String locationCanal, String locationGate) {
        // TODO implement here
        return null;
    }

    public Quota getQuota() {
        // TODO implement here
        return null;
    }

    public void setPreferences(List<String> preferredSlots, List<String> blockedSlots) {
        // TODO implement here
    }

    public void changePlot(int plotID, double area, String soilType, String locationCanal, String locationGate) {
        // TODO implement here
    }

    public void dropPlot(int plotID) {
        // TODO implement here
    }

    public void updateDetails(String name, String phoneNumber, String smsOrApp, String secondContact) {
        // TODO implement here
    }

    public int getFarmerID() {
        // TODO implement here
        return 0;
    }
}
