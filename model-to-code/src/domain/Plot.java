package domain;

import java.util.List;

public class Plot {

    private int plotID;

    private double area;

    private String soilType;

    private String locationCanal;

    private String locationGate;

    private CropPlan cropPlan;

    private Crop crop;

    private List<IrrigationTurn> irrigationTurns;

    public Plot(double area, String soilType, String locationCanal, String locationGate) {
        // TODO implement here
    }

    public CropPlan addCropPlan(String cropName, String cropType) {
        // TODO implement here
        return null;
    }

    public double calculateWaterNeed() {
        // TODO implement here
        return 0.0d;
    }

    public void updateDetails(double area, String soilType, String locationCanal, String locationGate) {
        // TODO implement here
    }

    public String getLocationCanal() {
        // TODO implement here
        return "";
    }

    public void skipTurn() {
        // TODO implement here
    }
}
