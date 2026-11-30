package forwork.aft;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListToEditStream {
    public static void main(String[] args) {
        List<String> listToEdit = Arrays.asList("num-1", "num-2", "num-3", "num-4");
        removeDashes(listToEdit).forEach(System.out::println);
    }

    static List<String> removeDashes(List<String> inputList) {
        return inputList.stream().map(e -> e.replace("-", " ")).collect(Collectors.toList());
    }
}
