public class DiscountCalculator {
    public double calculateTotalWithDiscount(Order order) {
        double total = order.getTotalPrice();
        if (total > 1000) {
            return total * 0.9;
        }
        return total;
    }
}