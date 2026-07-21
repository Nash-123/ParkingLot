package models.slots;

import enums.vehicleType;
import models.parking.ParkingFloor;
import models.parking.ParkingSlot;

import java.util.List;

public class BikeParkingSlot extends ParkingSlot {

    public BikeParkingSlot(String slotNumber, ParkingFloor floor){
        super(slotNumber,floor, List.of(vehicleType.BIKE));
    }
}
