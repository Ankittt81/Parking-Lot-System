package main.java.ParkingLot.strategies;

import main.java.ParkingLot.models.ParkingLot;
import main.java.ParkingLot.models.ParkingSlot;
import main.java.ParkingLot.models.VehicleType;

public interface SlotAssignmentStrategy {
    public ParkingSlot assignSlot(ParkingLot parkingLot, VehicleType vehicleType);
}
