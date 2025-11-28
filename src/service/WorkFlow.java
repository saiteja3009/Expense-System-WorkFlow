package service;

import domain.Approvals;
import domain.Request;
import domain.RequestStatus;
import repository.MemoryReqRepo;

import java.time.LocalTime;
import java.util.*;

public class WorkFlow {
    // service class and the main business logic class of the whole workflow
    private MemoryReqRepo repo;

    public WorkFlow(MemoryReqRepo repo) {
        this.repo = repo;
    }

    // maintaing the step by step roles for approving the request
    private List<String> approvalRoles = new ArrayList<>();

    // like mapping the role with the approval users in each role
    private Map<String,List<String>> approverUsers = new HashMap<>();

    // adding for now, can be removed later after testing and adding db repo
    public void addNewRole(String role){
        this.approvalRoles.add(role);
        this.approverUsers.put(role,new ArrayList<>());
    }

    public void addApprovers(String role,List<String> approvers){
        List<String> users = approverUsers.get(role);
        if(users==null){
            throw new RuntimeException("Role not found");
        }
        users.addAll(approvers);
        this.approverUsers.put(role,users);
    }

    public void approve(String tenantID, String requestID, String role, String approver,String comments) throws Exception {
        Request req=repo.find(tenantID,requestID);

        // checking in each step for each request
        int step=req.getCurStepApprove();
        String requiredRole=approvalRoles.get(step);
        if(!requiredRole.equals(role)){
            throw new Exception("Incorrect Role for this stage approval");
        }
        List<String> requiredUsers = approverUsers.get(role);
        if(!requiredUsers.contains(approver)){
            throw new Exception("Approver not assigned for this stage approval");
        }

        // in each step, it requires the approvals as added in the approver users - step by step
        // in review state
        req.getApprovedUsers().add(approver);
        req.getHistory().add(new Approvals(approver,role, RequestStatus.IN_REVIEW,comments, System.currentTimeMillis()));
        req.markINReview();

        // if all approvers approve this request, move to next step
        if(req.getApprovedUsers().containsAll(requiredUsers)){
            if(step+1==approvalRoles.size()){
                req.markApproved();
            }
            else{
                req.moveToNextApproval();
            }
        }
        repo.save(req);
    }

    public void reject(String tenantID, String requestID, String role, String approver,String comments) throws Exception {
        Request req=repo.find(tenantID,requestID);

        req.getHistory().add(new Approvals(approver,role,RequestStatus.REJECTED,comments, System.currentTimeMillis()));
        req.markRejected();
        repo.save(req);
    }



}
