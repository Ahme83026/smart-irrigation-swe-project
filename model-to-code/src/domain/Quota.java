package domain;

public class Quota {

    private double allocatedVolume;

    private double volumeUsed;

    private String usedAllocationPolicy;

    private double credit;

    private double fee;

    private Season season;

    /**
     * Default constructor
     */
    public Quota() {
    }

    public double getAllocatedVolume() {
        // TODO implement here
        return 0.0d;
    }

    public void recordViolation(int farmerID, String name, double penalty) {
        // TODO implement here
    }
}
