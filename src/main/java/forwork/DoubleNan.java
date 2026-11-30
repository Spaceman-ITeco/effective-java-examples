package forwork;

public class DoubleNan {
    public static void main(String[] args){
        double x = 1;
        System.out.println(x + " is NaN = " + (x != x));
        System.out.println(x + " is NaN = " + (Double.isNaN(x)));

        x = Double.NaN;
        System.out.println(x + " is NaN = " + (x != x));
        System.out.println(x + " is NaN = " + (Double.isNaN(x)));
        int count = 1;
        count--;
        System.out.println(count);
        count -= 10;
        System.out.println(count);
        int mod = 23 / 4;
        System.out.println(mod);
        String str = String.join("! ", "Hi", "World");

        System.out.println(str);
        String jacoco = "Jacoco";
        System.out.println(jacoco.substring(1,4));
        StringBuilder builder = new StringBuilder();

        builder.append("Используйте ");
        builder.append("StringBuilder, ");
        builder.append("чтобы сцеплять строки эффективнее");

        String result = builder.toString();

        System.out.println(result);
        count = 1;

        if (count < 5) {
            if (count > 1) {
                count = 3;
            } else {
                count = 2;
            }
        }

        System.out.println(count);
        count = 1;

        if (count < 5) {
            count = 5;
            if (count > 5) {
                count = 2;
            } else if (count > 4) {
                count = 3;
            }
        }

        System.out.println(count);
        int a = 30;
        int b = 23;
        count = a == b ? 2 : 1;

        System.out.println(count);

        count = 1;

        while (count < 5) {
            count += 2;
        }

        System.out.println(count);

        for (count = 1; count < 5; count++) {
            System.out.println("Итерация " + count);
        }

        System.out.println("Circle");
        // Цикл 1
        count = 1;
        while (count < 5) {
            count += 2;
            System.out.println(count);
        }

// Цикл 2
        count = 1;
        do {
            count += 2;
            System.out.println(count);
        } while (count < 5);


// Цикл 3

        for (count = 1; count < 6; count++) {
            System.out.println(count);
        }

// Цикл 4

        for (count = 1; count < 5; count += 2) {
            System.out.println(count);
        }
    }
}
