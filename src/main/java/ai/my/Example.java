package ai.my;

public class Example {

    static int test(int xxx) {
        return xxx * 2;
    }

    public static void main(String[] args) {
        int aaa = 2;
        int res = test(aaa);
        System.out.println(res);   // 4
    }
}