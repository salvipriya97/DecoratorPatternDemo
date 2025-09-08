package without.decorator.pattern;

public class GiftCardPlusFastShippingOrderWithoutDecoratorPattern extends OrderWithoutDecoratorPattern{

    @Override
    public double getCost() {
        return super.getCost() + 30;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " GiftCard + Fast shipping";
    }

}
