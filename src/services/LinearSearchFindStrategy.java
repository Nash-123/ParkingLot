package services;

import enums.ParkingSlotStatus;
import models.mobility.Vehicle;
import models.parking.ParkingFloor;
import models.parking.ParkingLot;
import models.parking.ParkingSlot;

import java.util.Optional;

public class LinearSearchFindStrategy implements ParkingSlotFindStrategy{
    @Override
    public Optional<ParkingSlot> findAvailableSlot(ParkingLot parkingLot, Vehicle vehicle) {
        for(ParkingFloor parkingFloor :  parkingLot.getParkingFloors()){
            for(ParkingSlot parkingSlot :  parkingFloor.getParkingSlots()){
                if(parkingSlot.getSlotStatus() && parkingSlot.getAllowedVehicleTypes().contains(vehicle.getType())){
                    parkingSlot.display();
                    return Optional.of(parkingSlot);
                }
            }
        }

        System.out.println("No Slot is Available");
        return Optional.empty();
    }
}
