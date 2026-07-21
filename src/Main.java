import controllers.ParkingLotController;
import models.mobility.Car;
import models.mobility.Vehicle;
import models.parking.ParkingFloor;
import models.parking.ParkingLot;
import models.pricing.FixedPriceCalculationStrategy;
import models.pricing.HourlyPricingStrategy;
import models.pricing.IPriceCalculationStrategy;
import models.slots.CarParkingSlot;
import services.LinearSearchFindStrategy;
import services.ParkingLotService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Created a Parking Floor
        ParkingFloor floor = new ParkingFloor("1");

        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor);

        // Creating a CarParkingSlot
        CarParkingSlot carParkingSlot1
                = new CarParkingSlot("1",floor);
        CarParkingSlot carParkingSlot2
                = new CarParkingSlot("2",floor);
        CarParkingSlot carParkingSlot3
                = new CarParkingSlot("3",floor);
        CarParkingSlot carParkingSlot4
                = new CarParkingSlot("4",floor);
        CarParkingSlot carParkingSlot5
                = new CarParkingSlot("5",floor);
        CarParkingSlot carParkingSlot6
                = new CarParkingSlot("6",floor);

        List<IPriceCalculationStrategy> pricingStrategiesList =
                Arrays.asList(new FixedPriceCalculationStrategy(80));

        ParkingLot parkingLot = new ParkingLot(floors,pricingStrategiesList);

        ParkingLotService parkingLotsvc = new ParkingLotService(parkingLot, new LinearSearchFindStrategy());

        ParkingLotController controller = new ParkingLotController(parkingLotsvc);

        Vehicle car1 = new Car("KA-01-HH-1234","White","Owner1");
        Vehicle car2 = new Car("KA-01-HH-9999", "White", "Owner2");
        Vehicle car3 = new Car("KA-01-BB-0001", "Black", "Owner3");
        Vehicle car4 = new Car("KA-01-HH-7777", "Red", "Owner4");
        Vehicle car5 = new Car("KA-01-HH-2701", "Blue", "Owner5");
        Vehicle car6 = new Car("KA-01-HH-3141", "Black", "Owner6");


        controller.parkVehicle(car1);
        controller.parkVehicle(car2);
        controller.parkVehicle(car3);
        controller.parkVehicle(car4);
        controller.parkVehicle(car5);
        controller.parkVehicle(car6);

        controller.unParkVehicle(car3);

        controller.status();

        // Park again
        Vehicle car7 = new Car("KA-01-P-333", "White", "Owner7");
        Vehicle car8 = new Car("DL-12-AA-9999", "White", "Owner8");

        controller.parkVehicle(car7);
        controller.parkVehicle(car8);


        //queries
        controller.regNumbersForCarsWithColor("White");
        controller.slotNumberForRegistrationNumber("KA-01-HH-2701");
        controller.slotNumbersForCarsWithColor("White");
        controller.slotNumberForRegistrationNumber("MH-04-AY-1111");

    }
}

//Slot Number is1
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Slot Number is2
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Slot Number is3
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Slot Number is4
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Slot Number is5
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Slot Number is6
//Slot Status is AVAILABLE
//Supported Vehicle Types are[CAR, ELECTRIC_CAR, BIKE]
//Vehicle Parked at slot
//Ticket Created
//Vehicle not found in slot
//Slot No. Registration Number Color
//Slot is1 registration no is KA-01-HH-1234 Color is White
//Slot is2 registration no is KA-01-HH-9999 Color is White
//Slot is3 registration no is KA-01-BB-0001 Color is Black
//Slot is4 registration no is KA-01-HH-7777 Color is Red
//Slot is5 registration no is KA-01-HH-2701 Color is Blue
//Slot is6 registration no is KA-01-HH-3141 Color is Black
//No Slot is Available
//Parking Slot is full
//No Slot is Available
//Parking Slot is full
//White,White
//Not found
//1,2
//Not found