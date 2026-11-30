package forwork.aft.ispringlearn.task6;

public class Main {
    public static void main(String[] args){
        Order order = new Order("Test");
        OrderService service = new OrderService(new MySQLOrderRepository());
        service.process(order);
    }
}
