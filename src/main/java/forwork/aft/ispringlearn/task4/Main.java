package forwork.aft.ispringlearn.task4;

public class Main {
    public static void main(String[] args){
        Order order = new Order("Cherry",true);
        Order order1 = new Order("Blackberry",true, true);
        Order order2 = new Order("Raspberry",true, false);

        OrderValidator orderValidator = new OrderValidator();
        OrderStockAndPackValidator orderStockAndPackValidator = new OrderStockAndPackValidator();

        System.out.println("Order: " + order.getItemName() + "exists: " + orderValidator.isValid(order));
        System.out.println("Order: " + order1.getItemName() + "exists and packed: " + orderStockAndPackValidator.isValid(order1));
        System.out.println("Order: " + order2.getItemName() + "exists and packed: " + orderStockAndPackValidator.isValid(order2));
    }
}
