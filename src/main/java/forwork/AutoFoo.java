package forwork;

public class AutoFoo {
    public static void main(String[] args) {
        boolean result = bar() && foo() ;
        System.out.println(result);
    }

    public static boolean foo() {
        System.out.println("foo");
        return false;
    }

    public static boolean bar() {
        System.out.println("bar");
        return true;
    }
    }

