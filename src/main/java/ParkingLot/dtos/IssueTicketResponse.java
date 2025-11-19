package main.java.ParkingLot.dtos;

public class IssueTicketResponse {
    private long ticketId;
    private ResponseStatus responseStatus;
    private String failureMessage;


    public IssueTicketResponse() {

    }

    public IssueTicketResponse(long ticketId, ResponseStatus responseStatus, String failureMessage) {
        this.ticketId = ticketId;
        this.responseStatus = responseStatus;
        this.failureMessage = failureMessage;
    }

    public long getTicketId() {
        return ticketId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public ResponseStatus getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(ResponseStatus responseStatus) {
        this.responseStatus = responseStatus;
    }

    public String getFailureMessage() {
        return failureMessage;
    }

    public void setFailureMessage(String failureMessage) {
        this.failureMessage = failureMessage;
    }
}
