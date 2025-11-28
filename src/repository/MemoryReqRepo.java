package repository;
import domain.Request;

import java.util.*;

public class MemoryReqRepo {
    // storing all the data in the map as of now
    // key is tenant, value is map of each request  ID and the request
    private Map<String,Map<String, Request>> data = new HashMap<>();

    public void save(Request req){
        data.computeIfAbsent(req.getTenantID(), k -> new HashMap<>()).put(req.getRequestID(),req);
    }
    public Request find(String tenantID, String requestID){
        return data.getOrDefault(tenantID,Map.of()).get(requestID);
    }
}
