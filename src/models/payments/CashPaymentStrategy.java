package models.payments;

public class CashPaymentStrategy implements IPaymentStrategy{
    @Override
    public void pay(float amount) {
        System.out.println("Paying with cash..." + amount);
    }
}
