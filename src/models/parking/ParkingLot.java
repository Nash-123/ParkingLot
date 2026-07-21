package models.parking;

import models.pricing.IPriceCalculationStrategy;

import java.util.List;

public class ParkingLot {

    private List<ParkingFloor> parkingFloors;
    private List<IPriceCalculationStrategy> priceCalculationStrategyList;

    public ParkingLot(List<ParkingFloor> parkingFloors, List<IPriceCalculationStrategy> priceCalculationStrategyList){
        this.parkingFloors = parkingFloors;
        this.priceCalculationStrategyList = priceCalculationStrategyList;
    }

    public List<ParkingFloor> getParkingFloors(){
        return this.parkingFloors;
    }

    public List<IPriceCalculationStrategy> getPriceCalculationStrategyList(){
        return this.priceCalculationStrategyList;
    }

    public void addParkingFloor(ParkingFloor parkingFLoor){
        this.parkingFloors.add(parkingFLoor);
    }

    public void removeParkingFloor(ParkingFloor parkingFloor){
        this.parkingFloors.remove(parkingFloor);
    }
}
