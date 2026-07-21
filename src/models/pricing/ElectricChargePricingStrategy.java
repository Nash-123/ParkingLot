package models.pricing;

import enums.PricingStrategyType;

public class ElectricChargePricingStrategy implements IPriceCalculationStrategy {

    private int pricePerKWh;

    public ElectricChargePricingStrategy(int pricePerKWh){
        this.pricePerKWh = pricePerKWh;
    }

    @Override
    public long computePrice() {
        return this.pricePerKWh;
    }

    @Override
    public PricingStrategyType getPricingStrategyType(){
        return PricingStrategyType.Electric;
    }


}
