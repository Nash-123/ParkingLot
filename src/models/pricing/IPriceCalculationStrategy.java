package models.pricing;

import enums.PricingStrategyType;

public interface IPriceCalculationStrategy {
    public long computePrice();

    public PricingStrategyType getPricingStrategyType();
}
