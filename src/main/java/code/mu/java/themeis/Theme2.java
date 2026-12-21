package code.mu.java.themeis;

//static ??? test(??? aaa) { if (aaa > 100) { return "large"; } else if (aaa > 50) { return "medium"; } else { return "small"; } }
public class Theme2 {
    public static void main(String[] args){
     int   size = 75;
      String  category = test(size);
      System.out.println(category);
    }
    static String test(int aaa) { if (aaa > 100) { return "large"; } else if (aaa > 50) { return "medium"; } else { return "small"; } }
}
