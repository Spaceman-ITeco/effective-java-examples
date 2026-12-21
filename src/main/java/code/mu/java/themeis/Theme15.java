package code.mu.java.themeis;

// Дана строка:
// String str = "Java";
//
// Проверьте, начинается ли строка с "Ko".
public class Theme15 {
    public static void main(String[] args){
        String str = "Java";
        System.out.println(str.substring(0,2));
        System.out.println(str.substring(0,2)=="Ko");
        System.out.println(str.startsWith("Ko"));
    }
}
