package domain;

import java.util.*;

public class Request {
    private String requestID;
    // to support different tenants
    private String tenantID;
    // user requestID
    private String requesterID;
    private RequestStatus status;
    // To maintain the levels of current approval
    private int curStepApprove=0;
    private List<Approvals> history = new ArrayList<>();
    private Set<String> approvedUsers = new HashSet<>();

    public Request(String requestID, String tenantID, String requesterID) {
        this.requestID = requestID;
        this.tenantID = tenantID;
        this.requesterID = requesterID;
        this.status = RequestStatus.PENDING;
    }

    public String getRequestID() {
        return requestID;
    }
    public RequestStatus getStatus() {return this.status;}
    public String getTenantID() {return tenantID;}
    public String getRequesterID() {return requesterID;}
    public int getCurStepApprove() {return curStepApprove;}
    public List<Approvals> getHistory() {return history;}
    public Set<String> getApprovedUsers() {return approvedUsers;}

    public void markApproved(){
        status=RequestStatus.APPROVED;
    }
    public void markRejected(){
        status=RequestStatus.REJECTED;
    }
    public void moveToNextApproval(){
        curStepApprove++;
        approvedUsers.clear();
    }
    public void markINReview(){
        status=RequestStatus.IN_REVIEW;
    }

}
