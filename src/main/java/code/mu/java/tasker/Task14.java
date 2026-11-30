package code.mu.java.tasker;

//Дано целое число, содержащее номер месяца от 1 до 12:
public class Task14 {
    public static void main(String[] args){

        byte num = 12;

        String season = switch (num) {
            case 12, 1, 2  -> "зима";
            case 3, 4, 5   -> "весна";
            case 6, 7, 8   -> "лето";
            case 9, 10, 11 -> "осень";
            default -> throw new IllegalArgumentException("Некорректный месяц: " + num);
        };

        System.out.println("Месяц " + num + " — это " + season);


    }
}
