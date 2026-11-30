package forwork;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MainPet {
    public static void main(String[] args) {
Pet<List<String>> pets = new Pet<>();
pets.collection = new ArrayList<>();
pets.collection.add("DOG");
System.out.println(pets.collection.toString());
    }
}
class Pet <T extends Collection>
{T collection;
}