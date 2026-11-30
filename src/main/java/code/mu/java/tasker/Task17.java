package code.mu.java.tasker;

// Дано целое число, содержащее номер минуты от 0 до 60:
// byte num = 30;
//
// Определите, в какую четверть часа попадает это значение.
public class Task17 {
    public static void main(String[] args){
        byte n = 30;
        String r;

        if (n >= 1 && n <= 15) {
            r = "first";
        } else if (n >= 16 && n <= 30) {
            r = "second";
        }  else if (n >= 31 && n <= 45) {
            r = "second";
        } else if (n >= 46 && n <= 60) {
            r = "second";
        }
        else {
            r = "incorrect";
        }

        System.out.println("Part " + n + " — this " + r);
    }
}
