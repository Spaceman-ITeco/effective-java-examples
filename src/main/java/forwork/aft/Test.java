package forwork.aft;

public class Test {
    public static void main(String[] args) {
    try {
        System.out.print("A");
        throw new RuntimeException();
    } catch (Exception e) {
        System.out.print("B");
        return;
    } finally {
        System.out.print("C");
    }
}
}
