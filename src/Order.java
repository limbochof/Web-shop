import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();
    private IPayment paymentMethod;
    private IDelivery deliveryMethod;

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() { return products; }
    public void setPaymentMethod(IPayment paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setDeliveryMethod(IDelivery deliveryMethod) { this.deliveryMethod = deliveryMethod; }
    public IPayment getPaymentMethod() { return paymentMethod; }
    public IDelivery getDeliveryMethod() { return deliveryMethod; }

    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}