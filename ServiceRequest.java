package HotelSystem;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class ServiceRequest {

    private String requestID;
    private String guestID;
    private String serviceType;
    private Date requestDate;
    private String status;


    private static List<ServiceRequest> allRequests = new ArrayList<>();


    public ServiceRequest(String requestID, String guestID, String serviceType, Date requestDate) {
        this.requestID = requestID;
        this.guestID = guestID;
        this.serviceType = serviceType;
        this.requestDate = requestDate;
        this.status = "Pending"; // Default status
    }


    public String getRequestID() {
        return requestID;
    }

    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public String getGuestID() {
        return guestID;
    }

    public void setGuestID(String guestID) {
        this.guestID = guestID;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }





    public void completeRequest() {
        this.status = "Completed";
        System.out.println("Service request " + requestID + " has been completed.");
    }


    public void updateRequestStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Service request " + requestID + " status updated to: " + newStatus);
    }



    public static ServiceRequest findRequestById(String requestID) {
        for (ServiceRequest request : allRequests) {
            if (request.getRequestID().equals(requestID)) {
                return request;
            }
        }
        return null;
    }


    public static List<ServiceRequest> getRequestsByGuest(String guestID) {
        List<ServiceRequest> guestRequests = new ArrayList<>();
        for (ServiceRequest request : allRequests) {
            if (request.getGuestID().equals(guestID)) {
                guestRequests.add(request);
            }
        }
        return guestRequests;
    }

    public static List<ServiceRequest> getAllRequests() {
        return new ArrayList<>(allRequests);
    }
}