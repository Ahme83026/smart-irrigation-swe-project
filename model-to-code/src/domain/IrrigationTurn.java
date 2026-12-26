package domain;

import java.util.List;

public class IrrigationTurn {

    private int turnID;

    private java.time.LocalDate day;

    private String timeSlot;

    private String status;

    private double volume;

    private LocalFarmer localFarmer;

    private Plot plot;

    /**
     * Default constructor
     */
    public IrrigationTurn() {
    }

    public IrrigationTurn reserveTurn(String slot, Plot plot) {
        // TODO implement here
        return null;
    }

    public boolean isBooked(List<String> preferredSlots) {
        // TODO implement here
        return false;
    }

    public void skipTurn() {
        // TODO implement here
    }
}
