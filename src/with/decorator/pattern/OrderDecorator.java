package with.decorator.pattern;

public abstract class OrderDecorator implements Order{

    protected Order order;

    public OrderDecorator(Order order) {
        this.order = order;
    }

    @Override
    public double getPrice() {
        return order.getPrice();
    }

    @Override
    public String getDescription() {
        return order.getDescription();
    }
}
