package main.java.ParkingLot.repositories;

import main.java.ParkingLot.models.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class VehicleRepository {
    Map<String,Vehicle> vehicles;
    private static Long counter=0L;

    public VehicleRepository() {
        vehicles = new HashMap<>();
    }
    public Optional<Vehicle> findVehicleByLicensePlateNumber(String LicensePlateNumber){
        if(vehicles.containsKey(LicensePlateNumber)){
            return Optional.of(vehicles.get(LicensePlateNumber));
        }
        return Optional.empty();
    }

    public Vehicle saveVehicle(Vehicle vehicle){
        vehicle.setId(++counter);
        vehicles.put(vehicle.getLicensePlate(), vehicle);
        return vehicle;
    }

    public Optional<Vehicle> findVehicleById(Long id){
        List<Vehicle> vehicleList=vehicles.values().stream().toList();
        for(Vehicle vehicle:vehicleList){
            if(vehicle.getId()==id){
                return Optional.of(vehicle);
            }
        }
        return Optional.empty();
    }
}
