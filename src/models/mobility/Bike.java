package models.mobility;

import enums.vehicleType;

public class Bike extends Vehicle{

    public Bike(String regNumber, String color, String owner){
        super(regNumber, color, owner, vehicleType.BIKE);
    }

}
