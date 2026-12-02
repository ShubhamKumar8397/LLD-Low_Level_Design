

interface PaymentStrategy{
    void pay(double amount);
}


class UpiPayment implements  PaymentStrategy{
    @Override
    public void pay(double amount){
        System.out.println("Payment Done By Upi Gateway is of " + amount );
    }
}

class creditCardpayment implements  PaymentStrategy{
    @Override 
    public void pay(double amount){
        System.out.println("Payment of amount " + amount + " done by Credit Card");
    }
}


class PaymentProcessor{
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentMethod){
        this.paymentStrategy = paymentMethod;
    }

    public void makePayment(double amount){
        paymentStrategy.pay(amount);
    }

}

class Payment_Method{
    public static void main(String [] args){

        PaymentStrategy paymentMethod = new creditCardpayment();

        PaymentProcessor processor = new PaymentProcessor(paymentMethod);
        processor.makePayment(500);
    }
}