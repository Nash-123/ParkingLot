package models.payments;

public class FashtagPaymentStrategy implements IPaymentStrategy{
    @Override
    public void pay(float amount) {
        System.out.println("Paid with Fashtag ..." + amount);
    }
}
