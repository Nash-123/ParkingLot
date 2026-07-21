package models.payments;

public class CardPaymentStrategy implements IPaymentStrategy{

    @Override
    public void pay(float amount){
        System.out.println("Paying with card..." + amount);
    }

}
