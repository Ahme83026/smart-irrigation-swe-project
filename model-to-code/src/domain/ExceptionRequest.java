package domain;

public class ExceptionRequest {

    private int requestID;

    private String farmerNationalID;

    private String cropName;

    private String regard;

    private LocalFarmer localFarmer;

    private Crop crop;

    /**
     * Default constructor
     */
    public ExceptionRequest() {
    }

    public boolean isPending() {
        // TODO implement here
        return false;
    }

    public String getDetails() {
        // TODO implement here
        return "";
    }

    public void markApproved() {
        // TODO implement here
    }
}
