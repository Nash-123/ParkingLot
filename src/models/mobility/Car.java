package models.mobility;

import enums.vehicleType;

public class Car extends Vehicle{
    public Car(String regNumber, String color, String owner){
        super(regNumber, color, owner, vehicleType.CAR);
    }
}
