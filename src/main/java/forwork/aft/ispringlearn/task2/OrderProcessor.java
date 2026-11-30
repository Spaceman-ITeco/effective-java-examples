package forwork.aft.ispringlearn.task2;

public class OrderProcessor {
    public static void main(String[] args)
    {
        Order order1 = new Order();
        order1.setItemName("Pizza");
        MySQLOrderRepository mySQLOrderRepository = new MySQLOrderRepository(order1);
        mySQLOrderRepository.save(order1);
        EmailSender emailSender = new EmailSender(order1);
        emailSender.sendConfirmationEmail(order1);
    }
}

class Order {
    private String itemName;

    public String getItemName() { return itemName; }
    public void setItemName(String itemName)
    {
        this.itemName = itemName;
    }
}

class MySQLOrderRepository{
    private Order order;
    public MySQLOrderRepository (Order order)
    {this.order=order;}
    public void save(Order order)
    {System.out.println("Order " + order.getItemName() + " written to database");}
}

class EmailSender {
    private Order order;
    public EmailSender (Order order)
    {this.order=order;}

    public void sendConfirmationEmail(Order order)
    {System.out.println("Order " + order.getItemName() +  " the confirmation email has been sent");}
}
