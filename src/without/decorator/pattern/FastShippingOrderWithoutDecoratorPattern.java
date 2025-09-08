package without.decorator.pattern;

public class FastShippingOrderWithoutDecoratorPattern extends OrderWithoutDecoratorPattern{

    @Override
    public double getCost() {
        return super.getCost() + 20;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Fast shipping";
    }

}
