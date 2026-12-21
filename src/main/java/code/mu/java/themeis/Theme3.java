package code.mu.java.themeis;

public class Theme3 {
    public static void main(String[] args){

    int    n1 = 5;
    int    n2 = 5;
     int   n3 = 5;
        String  comparison = test(n1, n2, n3);
    System.out.println(comparison );
    }
    static String test(int aaa, int bbb, int ccc) { if (aaa == bbb && bbb == ccc) { return "all equal"; } return "not equal"; }
}
