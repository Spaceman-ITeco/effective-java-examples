package forwork;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoubleElements {
    public static void main(String[] args){
        List<String> lst = new ArrayList<String>();

        lst.add("Test");
        lst.add("Test");
        lst.add("Hello");
        lst.add("Wat");

        Map<String, Integer> mp = new HashMap<String, Integer>();

        for (String string : lst) {
            // если уже есть ключ, то прибавляем единицу
            if(mp.keySet().contains(string)) {
                mp.put(string, mp.get(string) + 1);
                // Если нет, то кладем ключ и присваиваем значение 1
            } else {
                mp.put(string, 1);
            }
        }

        System.out.println(mp);


    }
}
