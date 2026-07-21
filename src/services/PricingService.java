package services;

import config.ServerConfig;
import enums.PricingStrategyType;
import factory.PricingServiceFactory;
import helpers.TimeHelpers;
import models.pricing.HourlyPricingStrategy;
import models.pricing.IPriceCalculationStrategy;
import models.tickets.Ticket;

public class PricingService {
    public static long computeAndPay(Ticket ticket){

        // If the strategy is Hourly then we need to set that strategy
        for(IPriceCalculationStrategy strategy : ticket.getPriceCalculationStrategyList()){
            //lets add this logic to factory as we'll keep creating instance everytime
            if(strategy.getPricingStrategyType().equals(PricingStrategyType.HOURLY)){
//                Long totalHours = ticket.getExitTime() - ticket.getEntryTime();
//                long totalNoOfHours =  TimeHelpers.getCurrentTimeInMillis(totalHours);
//                strategy = new HourlyPricingStrategy(ServerConfig.PRICE_PER_HOUR, totalNoOfHours);

                  strategy = PricingServiceFactory.findPricingStrategy(ticket);
            }
        }

        return ticket.getPriceCalculationStrategyList().stream().mapToLong(IPriceCalculationStrategy::computePrice).sum();
    }
}
