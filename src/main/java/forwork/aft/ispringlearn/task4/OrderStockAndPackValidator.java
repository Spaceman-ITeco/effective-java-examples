package forwork.aft.ispringlearn.task4;

public class OrderStockAndPackValidator extends OrderValidator{
    @Override
    boolean isValid(Order order) {
        if (order.isExist() && order.isPacked())
        return true;
        else return false;
    }
}
