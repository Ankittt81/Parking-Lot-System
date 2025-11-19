package main.java.ParkingLot.controllers;

import main.java.ParkingLot.dtos.IssueTicketResponse;
import main.java.ParkingLot.dtos.ResponseStatus;
import main.java.ParkingLot.models.Ticket;
import main.java.ParkingLot.services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }
    public IssueTicketResponse issueTicket(IssueTicketResponse request){
        IssueTicketResponse response = new IssueTicketResponse();
        try{
            Ticket ticket=ticketService.issueTicket();
            response.setTicketId(ticket.getId());
            response.setResponseStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            response.setResponseStatus(ResponseStatus.FAILURE);
            response.setFailureMessage(e.getMessage());
        }
        return response;
    }
}
