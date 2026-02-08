interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Оплата Kaspi: " + amount + " тенге.");
    }
}

class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Оплата Halyk: " + amount + " тенге.");
    }
}