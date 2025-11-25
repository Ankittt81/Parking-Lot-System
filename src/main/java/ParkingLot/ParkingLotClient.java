package main.java.ParkingLot;

import main.java.ParkingLot.controllers.TicketController;
import main.java.ParkingLot.dtos.IssueTicketRequest;
import main.java.ParkingLot.dtos.IssueTicketResponse;
import main.java.ParkingLot.dtos.ResponseStatus;
import main.java.ParkingLot.models.VehicleType;
import main.java.ParkingLot.repositories.GateRepository;
import main.java.ParkingLot.repositories.ParkingLotRepository;
import main.java.ParkingLot.repositories.TicketRepository;
import main.java.ParkingLot.repositories.VehicleRepository;
import main.java.ParkingLot.services.TicketService;

public class ParkingLotClient {
    public static void main(String[] args) {

        GateRepository gateRepository = new GateRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        TicketRepository ticketRepository = new TicketRepository();

        TicketService ticketService = new TicketService(
                gateRepository,
                vehicleRepository,
                parkingLotRepository,
                ticketRepository
        );

        TicketController ticketController = new TicketController(ticketService);

        IssueTicketRequest issueTicketRequest=new IssueTicketRequest(
                "DL1VC2456",
                "Jai",
                1L,
                VehicleType.THREE_WHEELER,
                1L
        );

        IssueTicketResponse response=ticketController.issueTicket(issueTicketRequest);
        if(response.getResponseStatus()== ResponseStatus.SUCCESS){
            System.out.println("Ticket generated successfully"+response.getTicketId());
            System.out.println("Please park the car at"+response.getSlotNumber());
        } else if (response.getResponseStatus().equals(ResponseStatus.FAILURE)) {
            System.out.println("Failed to generate ticket:"+response.getFailureMessage());
        }
    }
}
