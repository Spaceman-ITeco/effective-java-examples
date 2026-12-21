package stepik.org.java.aft;

import java.util.Random;

public class WhiteBox {
    String classify(int x) {
        if (x < 0) return "negative";
        if (x == 0) return "zero";
        return "positive";
    }
    int safeDivide(int a, int b) {
        if (b == 0) throw new ArithmeticException();
        return a / b;
    }
    boolean whiteBox(boolean isAdmin, boolean hasAccess,  boolean isSuperUser)
    {
        return (isAdmin && hasAccess) || isSuperUser;

    }
}
