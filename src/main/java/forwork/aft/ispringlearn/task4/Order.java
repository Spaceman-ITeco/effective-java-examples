package forwork.aft.ispringlearn.task4;

public class Order {
    private String itemName;
    public boolean isExist() {
        return exist;
    }

    public boolean isPacked() {
        return packed;
    }

    private boolean exist;
    private boolean packed;
    public String getItemName()
    { return itemName; }

    Order (String itemName, boolean exist, boolean packed)
    {
        this.itemName = itemName;
        this.exist=exist;
        this.packed=packed;
    }

    Order (String itemName, boolean exist)
    {
        this.itemName = itemName;
        this.exist=exist;
    }

}
