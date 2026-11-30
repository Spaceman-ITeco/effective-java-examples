package forwork;

import org.apache.commons.lang3.ArrayUtils;

import java.util.Arrays;
import java.util.Scanner;

public class MedianofTwoArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите длину первого массива: ");
        int length = scanner.nextInt();
        int[] array = new int[length];
        System.out.println("Введите элементы первого массива:");
        for (int i = 0; i < length; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.print("Введите длину второго массива: ");
        int length1 = scanner.nextInt();
        int[] array1 = new int[length1];
        System.out.println("Введите элементы второго массива:");
        for (int i = 0; i < length1; i++) {
            array1[i] = scanner.nextInt();
        }

        System.out.println("Массив 1: " + Arrays.toString(array));
        System.out.println("Массив 2: " + Arrays.toString(array1));
        int[] common = ArrayUtils.addAll(array,array1);
        common = sort(common);
        System.out.println("Массив общий отсортированный: " + Arrays.toString(common));
        int lengthCommon = common.length;
        double mediana=0;
        if(lengthCommon%2!=0)
            mediana = common[lengthCommon/2];
        if(lengthCommon%2==0)
            mediana = (double) (common[lengthCommon/2 - 1] + common[lengthCommon / 2 ]) /2;
        System.out.println(mediana);
    }
    public static int[] sort(int array[]){
        // Iterate through elements
        for ( int i = 1; i < array.length; i++){
            // Assign the key
            int key = array[i];
            int j = i - 1;
            // Place the element before all greater elements
            while (j >= 0 && array[j] > key){
                array[j+1] = array[j];
                j--;
            }
            array[j+1] = key;
        }
        return array;
    }
}
