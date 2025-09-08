package without.decorator.pattern;

public class GiftWrapOrderWithoutDecoratorPattern extends OrderWithoutDecoratorPattern{

    @Override
    public double getCost() {
        return super.getCost() + 10;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Gift wrap";
    }

}
