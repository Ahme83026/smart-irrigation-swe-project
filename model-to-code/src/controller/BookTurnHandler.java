package controller;

import dataaccess.SlotPreferenceDA;
import domain.IrrigationTurn;
import domain.LocalFarmer;
import java.util.List;

public class BookTurnHandler {

    private LocalFarmer localFarmer;

    private IrrigationTurn irrigationTurn;

    private SlotPreferenceDA slotPreferenceDA;

    /**
     * Default constructor
     */
    public BookTurnHandler() {
    }

    public void choosePreference(List<String> preferredSlots, List<String> blockedSlots) {
        // TODO implement here
    }
}
