package forwork.ccsp.chapter3;


import java.util.*;

public class WordSearchConstraint extends Constraint<String, List<GridLocation>> {

    private final List<String> words;

    public WordSearchConstraint(List<String> words) {
        super(words);
        this.words = words;
    }

    @Override
    public boolean satisfied(Map<String, List<GridLocation>> assignment) {
        return false;
    }

    @Override
    public boolean isValid(Map<String, List<GridLocation>> assignment) {
        // Карта: координата -> буква, которую туда положили.
        // Если два слова кладут в одну клетку разные буквы — конфликт.
        Map<GridLocation, Character> used = new HashMap<>();

        for (Map.Entry<String, List<GridLocation>> entry : assignment.entrySet()) {
            String word = entry.getKey();
            List<GridLocation> locations = entry.getValue();

            if (locations == null) continue; // слово ещё не размещено

            for (int i = 0; i < locations.size(); i++) {
                GridLocation loc = locations.get(i);
                char letter = word.charAt(i);

                Character existing = used.get(loc);
                if (existing == null) {
                    used.put(loc, letter);
                } else if (existing != letter) {
                    return false;           // разные буквы в одной клетке
                }
                // если буквы совпали — перекрытие допустимо
            }
        }
        return true;
    }
}