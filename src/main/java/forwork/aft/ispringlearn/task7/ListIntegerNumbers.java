package forwork.aft.ispringlearn.task7;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ListIntegerNumbers {

    public List<Integer> getEvenNumbersFunctional(List<Integer> numbers)

    {
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        return evens;
    }


    public List<Integer> getEvenNumbersImperative(List<Integer> numbers)

    { List<Integer> evenNumbers = new ArrayList<>();

      for (int i = 0; i < numbers.size(); i++)
          if ((numbers.get(i) %2)==0)
              evenNumbers.add(numbers.get(i));

    return evenNumbers;}

    public List<Integer> getNumbers() {

    List<Integer> numbers = new ArrayList<>();

    Random random = new Random();
    for (int i = 0; i < 10; i++) {
        numbers.add(random.nextInt(10) + 1);
    }

    return numbers;
    }
}
