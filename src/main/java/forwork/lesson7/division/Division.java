package forwork.lesson7.division;

public class Division {

  public static void main(String[] args) {
      int a = 5;
      int b = 0;
      System.out.println(division(a,b));

  }

  public static int division(int a, int b) {
 int c = 0;

      try {
      c = a / b;

    } catch (ArithmeticException arithmetic) {
      System.out.println(arithmetic.getMessage());


    }
      return c;
  }
}
