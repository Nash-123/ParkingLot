package models.mobility;

import enums.vehicleType;

public class ElectricCar extends Vehicle implements IElectricChargingVehicle{

    public ElectricCar(String regNumber, String color, String owner){
        super(regNumber, color, owner, vehicleType.ELECTRIC_CAR);
    }


    @Override
    public void chargeVehicle(){
        System.out.println("Charging Electric Car...");
    }

    @Override
    public float getBatteryLevel(){
        return 100.0f;
    }

}
