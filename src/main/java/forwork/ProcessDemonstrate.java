package forwork;

import org.apache.commons.lang3.StringUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.spec.EncodedKeySpec;

public class ProcessDemonstrate {
    public static void main(String[] args) throws IOException {
        Process process = Runtime.getRuntime().exec("ping www.yahoo.com");
        printResults(process);
    }



    public static void printResults(Process process) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), "CP866"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            System.out.println(line);

        }
    }
}
