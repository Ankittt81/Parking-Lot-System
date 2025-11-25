package main.java.ParkingLot.controllers;

import main.java.ParkingLot.dtos.IssueTicketRequest;
import main.java.ParkingLot.dtos.IssueTicketResponse;
import main.java.ParkingLot.dtos.ResponseStatus;
import main.java.ParkingLot.models.Ticket;
import main.java.ParkingLot.services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }
    public IssueTicketResponse issueTicket(IssueTicketRequest request){
        IssueTicketResponse response = new IssueTicketResponse();
        try{
            Ticket ticket=ticketService.issueTicket(
                    request.getGateId(),
                    request.getLicensePlateNumber(),
                    request.getOwnerName(),
                    request.getVehicleType(),
                    request.getParkingLotId()
            );
            response.setTicketId(ticket.getId());
            response.setSlotNumber(ticket.getParkingSlot().getParkingSlotNumber());
            response.setResponseStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            response.setResponseStatus(ResponseStatus.FAILURE);
            response.setFailureMessage(e.getMessage());
        }
        return response;
    }
}
