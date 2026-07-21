package models.mobility;

import enums.vehicleType;

public abstract class Vehicle {

    private String regNumber;
    private String color;
    private String owner;
    private vehicleType type;

    public Vehicle(String regNumber, String color, String owner, vehicleType type) {
        this.regNumber = regNumber;
        this.color = color;
        this.owner = owner;
        this.type = type;
    }

    // getters and setters

    public String getRegNumber(){
        return regNumber;
    }

    public void setRegNumber(String regNumber){
        this.regNumber = regNumber;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public String getOwner(){
        return owner;
    }

    public void setOwner(String owner){
        this.owner = owner;
    }

    public vehicleType getType(){
        return this.type;
    }

    public void setType(vehicleType type){
        this.type = type;
    }
}
