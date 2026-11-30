package forwork.aft.ispringlearn.task7;

import java.util.List;

public class Main {
    public static void main(String[] args){
        ListIntegerNumbers listIntegerNumbers = new ListIntegerNumbers();
        List<Integer> integers= listIntegerNumbers.getNumbers();
        System.out.println("Raw list: " + integers.toString());
        System.out.println("Even imperative list: " + listIntegerNumbers.getEvenNumbersImperative(integers));
        System.out.println("Even functional list: " + listIntegerNumbers.getEvenNumbersFunctional(integers));
    }
}
