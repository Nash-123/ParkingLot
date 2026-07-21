package models.pricing;

import enums.PricingStrategyType;

public class ValetPricingStrategy implements IPriceCalculationStrategy {

    private final long valetPrice;

    public ValetPricingStrategy(long valetPrice){
        this.valetPrice = valetPrice;
    }

    @Override
    public long computePrice() {
        return valetPrice;
    }

    @Override
    public PricingStrategyType getPricingStrategyType(){
        return PricingStrategyType.VALET;
    }
}
