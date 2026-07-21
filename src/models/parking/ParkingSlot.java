package models.parking;

import enums.ParkingSlotStatus;
import enums.vehicleType;
import models.mobility.Vehicle;

import java.util.List;
import java.util.Optional;

public abstract class ParkingSlot {

    private final List<vehicleType> allowedVehicleTypes;

    private final String slotNumber;

    private ParkingFloor parkingFloor;

    private ParkingSlotStatus status;

    private Optional<Vehicle> vehicle;

    public ParkingSlot(String slotNumber, ParkingFloor parkingFloor, List<vehicleType> allowedVehicleTypes){
        this.slotNumber = slotNumber;
        this.parkingFloor = parkingFloor;
        this.status = ParkingSlotStatus.AVAILABLE;
        this.vehicle = Optional.empty();
        this.parkingFloor.addParkingSlot(this);
        this.allowedVehicleTypes = allowedVehicleTypes;
    }

    public List<vehicleType> getAllowedVehicleTypes(){
        return this.allowedVehicleTypes;
    }


    public String getSlotNumber(){
        return this.slotNumber;
    }

    public ParkingFloor getParkingFloor(){
        return this.parkingFloor;
    }

    public void setParkingFloor(ParkingFloor parkingFloor){
        this.parkingFloor = parkingFloor;
    }

    public boolean getSlotStatus(){
        return this.status == ParkingSlotStatus.AVAILABLE;
    }


    public void setParkingLotStatus(ParkingSlotStatus status){
        this.status = status;
    }

    public Optional<Vehicle> getVehicle(){
        return this.vehicle;
    }

    public void setVehicle(Vehicle vehicle){

        // First check if the vehicle type is allowed for this parking slot
        if(allowedVehicleTypes.contains(vehicle.getType())){
            this.vehicle = Optional.of(vehicle);
            this.status = ParkingSlotStatus.RESERVED;
        }
    }


    public void removeVehicle(Vehicle vehicle){
        this.vehicle = Optional.empty();
        this.status = ParkingSlotStatus.AVAILABLE;
    }

    public void display(){
        System.out.println("Slot Number is" + slotNumber);
        System.out.println("Slot Status is " + status);
        System.out.println("Supported Vehicle Types are" + allowedVehicleTypes.toString());
        if(vehicle.isPresent()){
            System.out.println("Parked Vehicle is" + vehicle.get().getRegNumber());
        }
    }

}
