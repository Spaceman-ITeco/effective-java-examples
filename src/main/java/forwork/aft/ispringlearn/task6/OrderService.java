package forwork.aft.ispringlearn.task6;

public class OrderService {
    private OrderRepository orderRepository;
    OrderService (OrderRepository orderRepository)
    {this.orderRepository=orderRepository;}

    public void process (Order order)
    {orderRepository.save(order);
        System.out.println("You saved order with name " + order.getItemName());}
}
