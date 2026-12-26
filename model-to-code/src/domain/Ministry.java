package domain;

import java.util.List;

public class Ministry {

    private String chosenSummerAllocationPolicy;

    private String chosenDryMonthPriorityPolicy;

    private List<String> approvedExceptions;

    /**
     * Default constructor
     */
    public Ministry() {
    }

    public boolean followsAllocationPolicy(String cropName) {
        // TODO implement here
        return false;
    }

    public void createPolicy(String dryMonthPriorityPolicy, String summerAllocationPolicy) {
        // TODO implement here
    }

    public List<String> getAllPolicies(String type) {
        // TODO implement here
        return null;
    }

    public void applyForNewSeason(int policyID) {
        // TODO implement here
    }

    public String createApprovalForm(int requestID, int farmerID, String cropName, String regard) {
        // TODO implement here
        return "";
    }

    public String recordWrittenApproval(String text) {
        // TODO implement here
        return "";
    }
}
