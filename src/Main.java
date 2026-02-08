public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.addProduct(new Product("Ноутбук", 1200.0));
        order.addProduct(new Product("Мышь", 50.0));

        order.setPaymentMethod(new CreditCardPayment());
        order.setDeliveryMethod(new CourierDelivery());

        DiscountCalculator calculator = new DiscountCalculator();
        double finalPrice = calculator.calculateTotalWithDiscount(order);

        order.getPaymentMethod().processPayment(finalPrice);
        order.getDeliveryMethod().deliverOrder(order);

        INotification notifier = new EmailNotification();
        notifier.sendNotification("Ваш заказ на сумму " + finalPrice + " успешно оформлен!");
    }
}