package with.decorator.pattern;

public class GiftcardOrder extends OrderDecorator{
    public GiftcardOrder(Order order) {
        super(order);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 10;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Giftcard";
    }
}
