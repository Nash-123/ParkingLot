package models.slots;

import enums.vehicleType;
import models.parking.ParkingFloor;
import models.parking.ParkingSlot;

import java.util.List;

public class ElectricCarParkingSlot extends ParkingSlot implements IElectricSlot, ICarSlot {

    public ElectricCarParkingSlot(String slotNumber, ParkingFloor parkingFloor) {
        super(slotNumber,parkingFloor, List.of(vehicleType.ELECTRIC_BIKE, vehicleType.ELECTRIC_CAR));
    }

    public ElectricCarParkingSlot(String slotNumber, ParkingFloor parkingFloor, List<vehicleType> allowedVehicleTypes) {
        super(slotNumber, parkingFloor, allowedVehicleTypes);
    }

    @Override
    public void chargeCar() {
        System.out.println("Charging electric car at slot: " + getSlotNumber());
    }

    @Override
    public void chargeVehicle() {
        chargeCar();
    }


}
