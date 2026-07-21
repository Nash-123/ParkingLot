package models.tickets;

import models.mobility.Vehicle;
import models.parking.ParkingSlot;
import models.payments.IPaymentStrategy;
import models.pricing.FixedPriceCalculationStrategy;
import models.pricing.IPriceCalculationStrategy;
import services.PricingService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Ticket {

    // entryTime of the vehicle
    // exitTime of the Vehicle
    // ticketId of the Ticket
    // Vehicle associated with the Ticket
    // List<IPriceCalculationStrategy>
    // Optional<IPaymentStrategy>

    private Long entryTime;

    private Optional<Long> exitTime;

    private String ticketId;

    private Vehicle vehicle;

    private ParkingSlot parkingSlot;

    private List<IPriceCalculationStrategy> priceCalculationStrategyList;

    private Optional<IPaymentStrategy> paymentStrategy;

    public Ticket(Long entryTime, Vehicle vehicle, ParkingSlot parkingSlot, List<IPriceCalculationStrategy> priceCalculationStrategyList){
        this.ticketId = UUID.randomUUID().toString() ;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.priceCalculationStrategyList = priceCalculationStrategyList;
        this.entryTime = entryTime;
        this.exitTime = Optional.empty();
        this.paymentStrategy = Optional.empty();
    }

    public String getTicketId(){
        return this.ticketId;
    }

    public Vehicle getVehicle(){
        return this.vehicle;
    }

    public ParkingSlot getParkingSlot(){
        return this.parkingSlot;
    }

    public Long getEntryTime(){
        return this.entryTime;
    }

    public Long getExitTime(){
        return this.exitTime.get();
    }

    public void setExitTime(Long exitTime){
        this.exitTime = Optional.of(exitTime);
    }

    public List<IPriceCalculationStrategy> getPriceCalculationStrategyList(){
        return this.priceCalculationStrategyList;
    }

    public Optional<IPaymentStrategy> getPaymentStrategy(){
        return this.paymentStrategy;
    }

    public void setPaymentStrategy(IPaymentStrategy paymentStrategy){
        this.paymentStrategy = Optional.of(paymentStrategy);
    }


    public void calculateAndPay(){
        // Check first what's the Pricing Strategy that set
        // lets keep it in service layer
        //long totalPrice = priceCalculationStrategyList.stream().mapToLong(IPriceCalculationStrategy::computePrice).sum();

        //System.out.println("Price Calculated is" + totalPrice);

        long price = PricingService.computeAndPay(this);

        System.out.println("Price Calculated is" + price);

        paymentStrategy.get().pay(price);
    }

    public void display(){
        System.out.println("Ticket id is " + this.ticketId);
        System.out.println("Vehicle Number is: " + this.vehicle.getRegNumber());
        System.out.println("Parking Slot Number is " + this.parkingSlot.getSlotNumber());
        System.out.println("Entry Time is " + this.entryTime);
        System.out.println("Exit Time is " + (this.exitTime.isPresent() ? this.exitTime.get() : "Not Exited yet"));
        System.out.println("Payment Strategy is " + ((this.paymentStrategy.isPresent()) ? this.paymentStrategy.get() : "Not Paid yet"));
    }
}
