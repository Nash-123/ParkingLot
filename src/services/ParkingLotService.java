package services;

import models.mobility.Vehicle;
import models.parking.ParkingFloor;
import models.parking.ParkingLot;
import models.parking.ParkingSlot;
import models.payments.CashPaymentStrategy;
import models.tickets.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class ParkingLotService {

    private final ParkingLot parkingLot;
    private final ParkingSlotFindStrategy parkingSlotFindStrategy;
    // Store -> Vehcile No, Slot
    // Store -> Vehicle No, Ticket
    HashMap<String, ParkingSlot> vehicleSlotMap = new HashMap<>();
    HashMap<String, Ticket> vehicleTicketMap = new HashMap<>();


    public ParkingLotService(ParkingLot parkingLot, ParkingSlotFindStrategy parkingSlotfindStrategy){
        this.parkingLot = parkingLot;
        this.parkingSlotFindStrategy = parkingSlotfindStrategy;
    }


    public void parkVehicle(Vehicle vehicle){
        // First search for slot
        // Assign Slot
        // Assign a ticket

       Optional<ParkingSlot> slot =  parkingSlotFindStrategy.findAvailableSlot(parkingLot,vehicle);

       if(!slot.isPresent()){
           System.out.println("Parking Slot is full");
           return;
       }
       slot.get().setVehicle(vehicle);
       vehicleSlotMap.put(slot.get().getSlotNumber(),slot.get());
       System.out.println("Vehicle Parked at slot");
       //slot.get().display();

       // Assign the ticket
        Ticket ticket = new Ticket(System.currentTimeMillis(), vehicle, slot.get(), parkingLot.getPriceCalculationStrategyList());
        vehicleTicketMap.put(vehicle.getRegNumber(),ticket);
        System.out.println("Ticket Created");
        //ticket.display();

    }

    public void removeVehicle(Vehicle vehicle){
        // Remove Vehicle from slot
        // Pay Ticket Price

          ParkingSlot slot = vehicleSlotMap.get(vehicle.getRegNumber());

          if(slot == null){
              System.out.println("Vehicle not found in slot");
              return;
          }

          slot.removeVehicle(vehicle);
          vehicleSlotMap.remove(vehicle.getRegNumber());

          //Pay Before Leaving
          // Fetch Ticket
          Ticket ticket = vehicleTicketMap.get(vehicle.getRegNumber());
          if(ticket != null){
              ticket.setExitTime(System.currentTimeMillis());
              ticket.setPaymentStrategy(new CashPaymentStrategy());
              ticket.calculateAndPay();
              vehicleTicketMap.remove(vehicle.getRegNumber());
          }


           System.out.println("Slot Number" + slot + "is Free");

    }

    public void leaveSlot(String slotNumber){
        for(ParkingFloor floor : parkingLot.getParkingFloors()){
            for(ParkingSlot pslot  : floor.getParkingSlots()){
                if(pslot.getSlotNumber().equals(slotNumber)){
                    Vehicle vehicle = pslot.getVehicle().get();
                        removeVehicle(vehicle);
                        return;
                }
            }
        }
        System.out.println("Not Found");
    }

    public void status(){
        System.out.println("Slot No. Registration Number Color");
        for(ParkingFloor floor : parkingLot.getParkingFloors()){
            for(ParkingSlot slot :  floor.getParkingSlots()){
               Vehicle vehicle =  slot.getVehicle().get();
                System.out.println("Slot is" + slot.getSlotNumber() + " registration no is " + vehicle.getRegNumber() + " Color is " + vehicle.getColor());
            }
        }
    }

    public void regNumbersForCarsWithColor(String color){
        List<String> regNumbers = new ArrayList<>();

        for(ParkingFloor parkingFloor : parkingLot.getParkingFloors()){
            for(ParkingSlot parkingSlot : parkingFloor.getParkingSlots()){
                if(parkingSlot.getVehicle().isPresent() && parkingSlot.getVehicle().get().getColor().equalsIgnoreCase(color)){
                    regNumbers.add(parkingSlot.getVehicle().get().getColor());
                }
            }
            if(regNumbers.isEmpty()){
                System.out.println("Not Found");
            }else{
                System.out.println(String.join(",",regNumbers));
            }
        }
    }

    public void slotNumbersForCarsWithColor(String color){

        List<String> slotNumbers = new ArrayList<>();

        for(ParkingFloor parkingFloor : parkingLot.getParkingFloors()){
            for(ParkingSlot parkingSlot : parkingFloor.getParkingSlots()){
                if(parkingSlot.getVehicle().isPresent() && parkingSlot.getVehicle().get().getColor().equalsIgnoreCase(color)){
                    slotNumbers.add(parkingSlot.getSlotNumber());
                }
            }
            if(slotNumbers.isEmpty()){
                System.out.println("Not Found");
            }else{
                System.out.println(String.join(",",slotNumbers));
            }
        }


    }

    public void slotNumberForRegistrationNumber(String regNumber){

        ParkingSlot slot = vehicleSlotMap.get(regNumber);
        if(slot == null){
            System.out.println("Not found");
        }else{
            System.out.println(slot.getSlotNumber());
        }
    }

    public Vehicle getVehicleParked(ParkingSlot parkingSlot){
        return parkingSlot.getVehicle().get();
    }

    public ParkingSlot getVehicleSlot(Vehicle vehicle){
        return vehicleSlotMap.get(vehicle.getRegNumber());
    }

    public ParkingLot getParkingLot(){
        return parkingLot;
    }
}
