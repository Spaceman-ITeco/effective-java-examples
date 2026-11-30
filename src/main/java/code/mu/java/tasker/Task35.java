package code.mu.java.tasker;

// Даны три символа:
// char chr1 = '1';
// char chr2 = '2';
// char chr3 = '3';
//
// Слейте эти символы в число:
// int 123
public class Task35 {
    public static void main(String[] args){
        char chr1 = '1';
        char chr2 = '2';
        char chr3 = '3';
int i = Integer.parseInt(chr1 + String.valueOf(chr2)+ chr3);
System.out.println(i);
    }
}
