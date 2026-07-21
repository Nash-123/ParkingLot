package models.parking;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {

    private String floorNumber;

    private List<ParkingSlot> parkingSlots;

    public ParkingFloor(String floorNo){
        this.floorNumber = floorNo;
        this.parkingSlots = new ArrayList<>();
    }

    public boolean addParkingSlot(ParkingSlot slot){
        return this.parkingSlots.add(slot);
    }

    public String getFloorNumber(){
        return this.floorNumber;
    }

    public void setFloorNumber(String floorNumber){
        this.floorNumber = floorNumber;
    }

    public List<ParkingSlot> getParkingSlots(){
        return this.parkingSlots;
    }
}
