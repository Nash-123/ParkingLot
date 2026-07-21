package models.slots;

import enums.vehicleType;
import models.parking.ParkingFloor;
import models.parking.ParkingSlot;

import java.util.List;

public class CarParkingSlot extends ParkingSlot implements ICarSlot, IElectricSlot {

    public CarParkingSlot(String slotNumber, ParkingFloor floor){
        super(slotNumber,floor, List.of(vehicleType.CAR,vehicleType.ELECTRIC_CAR, vehicleType.BIKE));
    }

    @Override
    public void chargeCar() {
        System.out.println("Charging car...");
    }

    @Override
    public void chargeVehicle() {
        System.out.println("Charging vehicle...");
    }
}
