package models.mobility;

import enums.vehicleType;

public class ElectricBike extends Vehicle implements IElectricChargingVehicle{

    public ElectricBike(String regNumber, String color, String owner){
        super(regNumber, color, owner, vehicleType.ELECTRIC_BIKE);
    }

    @Override
    public void chargeVehicle() {
        System.out.println("Charging Electric Bike...");
    }

    @Override
    public float getBatteryLevel() {
        return 0;
    }
}
