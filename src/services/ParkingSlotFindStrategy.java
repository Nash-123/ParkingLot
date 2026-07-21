package services;

import models.mobility.Vehicle;
import models.parking.ParkingLot;
import models.parking.ParkingSlot;

import java.util.Optional;

public interface ParkingSlotFindStrategy {
    public Optional<ParkingSlot> findAvailableSlot(ParkingLot parkingLot, Vehicle vehicle);
}
