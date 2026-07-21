package factory;

import config.ServerConfig;
import enums.PricingStrategyType;
import helpers.TimeHelpers;
import models.pricing.HourlyPricingStrategy;
import models.pricing.IPriceCalculationStrategy;
import models.tickets.Ticket;

public class PricingServiceFactory {
    public static IPriceCalculationStrategy findPricingStrategy(Ticket ticket){

            Long totalHours = ticket.getExitTime() - ticket.getEntryTime();
            long totalNoOfHours =  TimeHelpers.getCurrentTimeInMillis(totalHours);

            return new HourlyPricingStrategy(ServerConfig.PRICE_PER_HOUR, totalNoOfHours);

    }
}
