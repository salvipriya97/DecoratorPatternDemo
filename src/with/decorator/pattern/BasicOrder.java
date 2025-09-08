package with.decorator.pattern;

public class BasicOrder implements Order{
    @Override
    public double getPrice() {
        return 100;
    }

    @Override
    public String getDescription() {
        return "Basic Order";
    }
}
