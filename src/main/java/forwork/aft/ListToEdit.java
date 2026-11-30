package forwork.aft;

import java.util.ArrayList;
import java.util.List;

public class ListToEdit { public static void main(String[] args) {
    List<String> listToEdit = new ArrayList<>();
    listToEdit.add("num-1");
    listToEdit.add("num-2");
    listToEdit.add("num-3");
    listToEdit.add("num-4");
    List<String> editedList = removeDashes(listToEdit);
    for (int i = 0; i < editedList.size(); i++) {
        System.out.println(editedList.get(i));
    }
}

    static List<String> removeDashes(List<String> inputList) {
        List<String> outputList = new ArrayList<>();
        for (int i = 0; i < inputList.size(); i++) {
            outputList.add(inputList.get(i).replace("-", " "));
        }
        return outputList;
    }}
