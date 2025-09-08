import with.decorator.pattern.BasicOrder;
import with.decorator.pattern.FastShippingOrder;
import with.decorator.pattern.GiftcardOrder;
import with.decorator.pattern.Order;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*
        * You can add as many more decorators like discounted order, etc
        * to the basic order without changing the other classes
        * */

        Order order = new BasicOrder();

        order = new GiftcardOrder(order);

        order = new FastShippingOrder(order);

        System.out.println(order.getDescription());
        System.out.println(order.getPrice());
    }
}