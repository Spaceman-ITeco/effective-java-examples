package forwork;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class OsName {
    public static void main(String[] args) {
        String osName =  System.getProperty ("os.name");
        System.out.println(osName);
    }


}
