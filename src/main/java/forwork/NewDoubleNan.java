package forwork;

public class NewDoubleNan {
    public static void main(String[] args){

        double y = 0;
        double z = 1;
        double x = z/y;
        if(x==Double.NaN)
            System.out.println("true");
        else
            System.out.println("false");
    }
}
