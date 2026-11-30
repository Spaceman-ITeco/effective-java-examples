package forwork;

import java.util.Arrays;

public class MedianOfArrays {
    public static void main(String[] args){

        int []array1= {1,2,3,4,14};
        int []array2= {5,6,7,8,9,10,11,12,13,15};
        int median;
        median=findMedian(array1,array2);
        System.out.println(median);
    }


    public static int findMedian(int []arr1,int []arr2) {
        int [] tempArr=new int[arr1.length+arr2.length]; //creating an array of the length ,equals to sum of arr1 and arr2
        int i=0;
        int j=0;
        int k=0;

        while(i<arr1.length&&j<arr2.length) { /*comparing elements of the two arrays and copying the smaller one into tempArr and
                 incrementing the index of the array from which value is copied */
            if(arr1[i]<=arr2[j]) {
                tempArr[k]=arr1[i];

                i++;
            }else {
                tempArr[k]=arr2[j];

                j++;
            }
            k++;
        }
        //copying the left over elements from both arrays
        if(i==arr1.length) {
            while(j<arr2.length) {
                tempArr[k]=arr2[j];
                j++;
                k++;
            }
        }else {
            while(i<arr1.length) {
                tempArr[k]=arr2[j];
                j++;
                k++;
            }

        }
        System.out.println(Arrays.toString(tempArr));
        return tempArr[tempArr.length/2];
    }
}
