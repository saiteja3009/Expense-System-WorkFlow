package test;

import domain.Request;
import repository.MemoryReqRepo;
import service.WorkFlow;

import java.util.List;

public class WorkFlowTests {
    public static void main(String[] args) throws Exception {
        MemoryReqRepo repo = new MemoryReqRepo();
        WorkFlow service = new WorkFlow(repo);

        // create a new request
        Request req = new Request("REQ123", "Tenant1", "User1");
        repo.save(req);

        Request req2 = new Request("REQ321", "Tenant2", "User2");
        repo.save(req2);

        // Assign roles and approvers
        service.addNewRole("MANAGER");
        service.addNewRole("DIRECTOR");

        service.addApprovers("MANAGER", List.of("M1","M2"));
        service.addApprovers("DIRECTOR", List.of("D1"));


        // Executing each approval command
        service.approve("Tenant1","REQ123","MANAGER","M1","OK APPROVED");
        service.approve("Tenant2","REQ321","MANAGER","M1","OK APPROVED");
        service.approve("Tenant2","REQ321","MANAGER","M2","OK APPROVED");
        service.approve("Tenant1","REQ123","MANAGER","M2","OK APPROVED");
        service.approve("Tenant1","REQ123","DIRECTOR","D1","FINAL APPROVAl");
        service.reject("Tenant2","REQ321","DIRECTOR","D1","REJECTED APPROVAl");

        System.out.println("FINAL STATUS: " + repo.find("Tenant1", "REQ123").getStatus());

        System.out.println("FINAL STATUS: " + repo.find("Tenant2", "REQ321").getStatus());
    }

}
