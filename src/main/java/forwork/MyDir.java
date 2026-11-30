package forwork;

import java.io.IOException;

public class MyDir {
    public static void main(String[] args) throws IOException {
        //Process process = Runtime.getRuntime().exec("cmd /c mkdir C:\\mydir");
        Process process = Runtime.getRuntime().exec("cmd /c  SPACE");
        System.out.println(process);
    }
}
