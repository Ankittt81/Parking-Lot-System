package main.java.ParkingLot.dtos;

public class IssueTicketResponse {
    private long ticketId;
    public String slotNumber;
    private ResponseStatus responseStatus;
    private String failureMessage;


    public IssueTicketResponse() {

    }

    public IssueTicketResponse(long ticketId, ResponseStatus responseStatus, String failureMessage, String slotNumber) {
        this.ticketId = ticketId;
        this.slotNumber = slotNumber;
        this.responseStatus = responseStatus;
        this.failureMessage = failureMessage;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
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
