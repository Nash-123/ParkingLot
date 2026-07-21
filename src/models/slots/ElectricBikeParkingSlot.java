package models.slots;

import enums.vehicleType;
import models.parking.ParkingFloor;
import models.parking.ParkingSlot;

import java.util.List;

public class ElectricBikeParkingSlot extends ParkingSlot implements IElectricBikeSlot {

    public ElectricBikeParkingSlot(String parkingSlotNumber, ParkingFloor parkingFloor){
        super(parkingSlotNumber, parkingFloor, List.of(vehicleType.ELECTRIC_BIKE, vehicleType.BIKE));
    }

    @Override
    public void chargeBike() {
        System.out.println("Charging electric bike at slot: " + getSlotNumber());
    }
}
