package controller;

import dataaccess.CropPlanDA;
import dataaccess.PlotDA;
import domain.LocalFarmer;
import domain.Ministry;
import domain.Notification;
import domain.Plot;
import domain.Season;

public class RegisterCropHandler {

    private LocalFarmer localFarmer;

    private Notification notification;

    private Season season;

    private Plot plot;

    private Ministry ministry;

    private PlotDA plotDA;

    private CropPlanDA cropPlanDA;

    /**
     * Default constructor
     */
    public RegisterCropHandler() {
    }

    public double registerCrop(String cropName, String cropType) {
        // TODO implement here
        return 0.0d;
    }

    public void registerPlot(double area, String soilType, String locationCanal, String locationGate) {
        // TODO implement here
    }
}
