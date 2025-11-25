package main.java.ParkingLot.services;

import main.java.ParkingLot.models.*;
import main.java.ParkingLot.repositories.GateRepository;
import main.java.ParkingLot.repositories.ParkingLotRepository;
import main.java.ParkingLot.repositories.TicketRepository;
import main.java.ParkingLot.repositories.VehicleRepository;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingLotRepository parkingLotRepository;
    private TicketRepository ticketRepository;
    public TicketService(
            GateRepository gateRepository,
            VehicleRepository vehicleRepository,
            ParkingLotRepository parkingLotRepository,
            TicketRepository ticketRepository
            ) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.ticketRepository = ticketRepository;
    }
    public Ticket issueTicket(
            Long gateId,
            String licensePlateNumber,
            String ownerName,
            VehicleType vehicleType,
            Long parkingLotId
            ){
        //1. Get the Gate details using gateId
        Optional<Gate> gateOptional= gateRepository.findGateByGateId(gateId);
        if(gateOptional.isEmpty()){
            throw new RuntimeException("Gate not found");
        }
        Gate gate=gateOptional.get();

        //2. Get the Vehicle details,if not present create a new vehicle
        Optional<Vehicle> vehicleOptional=vehicleRepository.findVehicleByLicensePlateNumber(licensePlateNumber);
        Vehicle vehicleInfo=null;
        if(vehicleOptional.isEmpty()){
            vehicleInfo=new Vehicle();
            vehicleInfo.setVehicleType(vehicleType);
            vehicleInfo.setLicensePlate(licensePlateNumber);
            vehicleInfo.setOwnerName(ownerName);
            //save the vehicle info
        }else{
            vehicleInfo=vehicleOptional.get();
        }
        Optional<ParkingLot> parkingLotOptional= parkingLotRepository.findParkingLotById(parkingLotId);
        if(parkingLotOptional.isEmpty()){
            throw new RuntimeException("Parking Lot not found");
        }
        ParkingLot parkingLot=parkingLotOptional.get();
        //3. Assign a slot
        ParkingSlot parkingSlot=
                parkingLot
                .getSlotAssignmentStrategy()
                .assignSlot(parkingLot,vehicleType);
        parkingSlot.setParkingSlotStatus(ParkingSlotStatus.FILLED);

        //4. create a new ticket Object,set attributes
        Ticket ticket=new Ticket();
        ticket.setEntryTime(new Date());
        ticket.setOperator(gate.getCurrentOperator());
        ticket.setParkingSlot(parkingSlot);
        ticket.setVehicle(vehicleInfo);
        ticket.setEntryGate(gate);
        ticket.getFeeCalculationStrategyType(parkingLot.getFeeCalculationStrategyType());
        ticket.setParkingFloor(parkingSlot.getParkingFloor());

        //5. Return the Object
        return  ticketRepository.save(ticket);
    }
}
