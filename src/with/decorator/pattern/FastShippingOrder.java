package with.decorator.pattern;

public class FastShippingOrder extends OrderDecorator{
    public FastShippingOrder(Order order) {
        super(order);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 20;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Fast shipping ";
    }
}
