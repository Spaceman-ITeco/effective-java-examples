package forwork;
import java.lang.Error;
public class Main1 {
    public static void main(String... args) {
        printInfo();
        int[]ints = new int[3];
        int i=0;
        for (;i<3;){
            i++;
            if(i==3)break;
            ints[i]=i;
        }
    }
    static void printInfo(){}
}
