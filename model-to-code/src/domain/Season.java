package domain;

import java.util.List;

public class Season {

    private double totalAvailableWater;

    private List<String> dryMonths;

    private List<CropPlan> cropPlans;

    private List<Violation> violations;

    /**
     * Default constructor
     */
    public Season() {
    }

    public void addCropPlan(CropPlan cropPlan) {
        // TODO implement here
    }

    public boolean isDryMonth() {
        // TODO implement here
        return false;
    }

    public void recordViolation(int farmerID, String name, double penalty) {
        // TODO implement here
    }
}
