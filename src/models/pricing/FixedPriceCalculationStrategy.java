package models.pricing;

import enums.PricingStrategyType;

public class FixedPriceCalculationStrategy implements IPriceCalculationStrategy {

    private final long price;

    public FixedPriceCalculationStrategy(long price){
        this.price = price;
    }

    @Override
    public long computePrice(){
        return this.price;
    }

    @Override
    public PricingStrategyType getPricingStrategyType(){
        return PricingStrategyType.CONSTANT;
    }


}

