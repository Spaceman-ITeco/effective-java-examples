package forwork;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class FluxStatistics {
    public static void main(String[] args) throws IOException {

        String string="";

        try(FileReader reader = new FileReader("src/main/java/forwork/Flux.txt"))
        {
            // читаем посимвольно
            int c;
            while((c=reader.read())!=-1){

                string += (char)c;

              //  System.out.print((char)c);
            }
        }
        catch(IOException ex){

            System.out.println(ex.getMessage());
        }
    string = string.replaceAll("[^a-zA-Zа-яёА-ЯЁ \n']", "").replace("\n"," ");

      // System.out.println(string);

    LinkedHashSet<String> hashSet = new LinkedHashSet<>();
        ArrayList<String> arrayList = new ArrayList<>();

        String[] words = string.split(" ");

        hashSet.addAll(Arrays.asList(words));
        arrayList.addAll(Arrays.asList(words));

        System.out.println(hashSet);
        System.out.println("Unique words: " + hashSet.size());
        System.out.println("All words: " + arrayList.size());
    }
}
