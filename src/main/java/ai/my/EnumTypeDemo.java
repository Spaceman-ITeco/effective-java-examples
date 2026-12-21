package ai.my;

public class EnumTypeDemo {

    enum OrderStatus {
        NEW, PAID, SHIPPED, DELIVERED, CANCELLED
    }

    public static void main(String[] args) {
        var status = OrderStatus.NEW;
        OrderStatus explicit = OrderStatus.NEW;

        System.out.println(status);              // NEW
        System.out.println(status.name());       // NEW
        System.out.println(status.ordinal());    // 0
        System.out.println(status.getClass());   // class EnumTypeDemo$OrderStatus

        // Сравнение
        System.out.println(status == explicit);  // true — одна и та же константа
        System.out.println(status == OrderStatus.PAID);   // false
    }
}
