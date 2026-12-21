package code.mu.java.tasker;

// Дана переменная, содержащая радиус шара:
// float r = 10.3;
//
// Получите объем и площадь поверхности этого шара.

public class Task71 {
    public static void main(String[] args){
        float r = 10.3f;
        System.out.printf("Если у шара радиус %s его объем %s, а площадь поверхности %s", r, 4/3*Math.PI*Math.pow(r,3), 4*Math.PI*Math.pow(r,2));
    }
}
