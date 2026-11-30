package code.mu.java.tasker;

// Дано дробное число, содержащее количество гигабайт:
// float gb = 35.24;
//
// Переведите это значение в мегабайты, килобайты и байты.
public class Task29 {
    public static void main(String[] args){

        float  gb = 35.24f;

        System.out.printf("В %f гигабайт содержится %f мегабайт, %f килобайт, %f байт", gb, gb*1024,gb*1024*1024,gb*1024*1024*1024 );

}
}
