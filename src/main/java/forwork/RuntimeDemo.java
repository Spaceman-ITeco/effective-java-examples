package forwork;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RuntimeDemo {
    public static void main(String[] args) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        /*int availableProcessors = runtime.availableProcessors();
        System.out.println("Number of availableProcessors " + availableProcessors);
        System.out.println("freeMemory " + runtime.freeMemory());
        System.out.println("totalMemory " + runtime.totalMemory());
        System.out.println("maxMemory " + runtime.maxMemory());*/
        //Process process1 = runtime.exec("ipconfig /release");
        //Process process = runtime.exec("notepad.exe", null);
      //  Process process1 = runtime.exec("systeminfo");
      //  printResults(process1);
      /*  Process process2 = runtime.exec("netstat -an");
        printResults(process2);*/
        //Process pro = runtime.exec("ls -l /");
        // System.exit(0);
       /* Process process3 = runtime.exec("pathping gazprombank.ru");
        printResults(process3);*/
       /* Process process3 = runtime.exec("tracert gazprombank.ru");
        printResults(process3);*/
        /*Process process3 = runtime.exec("powercfg /energy");
        printResults(process3);*/
        //Process process3 = runtime.exec("sfc /scannow");
        //Process process3 = runtime.exec("tasklist");
        //Process process3 = runtime.exec("tasklist -svc");
       // Process process3 = runtime.exec("tasklist -v");
        //  Process process3 = runtime.exec("tasklist -
        String[] startNotePadWithoutAdminPermissions = new String[] {"CMD.EXE", "/C",  "notepad" };
        Process process3 = runtime.exec(startNotePadWithoutAdminPermissions  );
        printResults(process3);

    }

    public static void printResults(Process process) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), "CP866"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            System.out.println(line);

        }

    }
}
