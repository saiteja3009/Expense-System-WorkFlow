package domain;

public class Approvals {
    private String approvalID;
    private String role;
    private RequestStatus status;
    private String comments;
    private long timestamp;

    public String getApprovalID() {
        return approvalID;
    }
    // used to record the approvals history and time of each request approval
    public Approvals(String approvalID, String role, RequestStatus status, String comments, long timestamp) {
        this.approvalID = approvalID;
        this.role = role;
        this.status = status;
        this.comments = comments;
        this.timestamp = timestamp;
    }
    public String getApprover(){
        return approvalID+" "+role+" "+status+" "+comments+" "+timestamp;
    }
}
