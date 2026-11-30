package forwork.aft.ispringlearn.task6;

public class MySQLOrderRepository implements OrderRepository{
    @Override
    public boolean save(Order order) {
        return true;
    }
}
