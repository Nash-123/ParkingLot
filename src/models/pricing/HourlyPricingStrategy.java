package models.pricing;

import enums.PricingStrategyType;

public class HourlyPricingStrategy implements IPriceCalculationStrategy {

    private final int pricePerHour;
    private long numberOfHours;

    public HourlyPricingStrategy(int pricePerHour, long numberOfHours){
        this.pricePerHour = pricePerHour;
        this.numberOfHours = numberOfHours;
    }

    @Override
    public long computePrice() {
        return (long)pricePerHour * numberOfHours;
    }

    public void setNumberOfHours(long numberOfHours){
        this.numberOfHours = numberOfHours;
    }

    @Override
    public PricingStrategyType getPricingStrategyType(){
        return PricingStrategyType.HOURLY;
    }

}
