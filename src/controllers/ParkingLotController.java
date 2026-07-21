package controllers;

import models.mobility.Vehicle;
import models.parking.ParkingSlot;
import services.ParkingLotService;

public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    public ParkingLotController(ParkingLotService parkingLotService){
        this.parkingLotService = parkingLotService;
    }

    public void parkVehicle(Vehicle vehicle){
        parkingLotService.parkVehicle(vehicle);
    }

    public void unParkVehicle(Vehicle vehicle){
        parkingLotService.removeVehicle(vehicle);
    }

    public Vehicle getVehicleParked(ParkingSlot parkingSlot){
        return parkingLotService.getVehicleParked(parkingSlot);
    }

    public ParkingSlot getVehicleSlot(Vehicle vehicle){
        return parkingLotService.getVehicleSlot(vehicle);
    }

    public void status(){
        parkingLotService.status();
    }

    public void regNumbersForCarsWithColor(String color){
        parkingLotService.regNumbersForCarsWithColor(color);
    }

    public void slotNumbersForCarsWithColor(String color){
        parkingLotService.slotNumbersForCarsWithColor(color);
    }

    public void slotNumberForRegistrationNumber(String regNumber){
        parkingLotService.slotNumberForRegistrationNumber(regNumber);
    }




}
