package without.decorator.pattern;

public class OrderWithoutDecoratorPattern {

    private double cost;
    private String description;

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = 100;
    }

    public String getDescription() {
        return "Basic Order";
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /*
    * Class explosion refers to a situation where the number of classes in your system grows rapidly and uncontrollably,
    making the codebase hard to navigate, maintain, and understand.
    This happens when every combination of additional behavior requires a new decorator class(if implemented in a
    naive way).
    * */
}
