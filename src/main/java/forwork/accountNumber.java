package forwork;

import java.util.Arrays;
import java.util.Random;

public class accountNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        String accountNumber="40817810099910004312";
        String bic= "044525823";//"040349781";//Ф-Л БАНКА ГПБ (АО) "ЮЖНЫЙ" — Краснодар, Краснодарский край// "044525225";-sberbank
        int currency = 810; // рубли
        int firstGroup = 40820; //
        //int firstGroupUnres = 40820;
        int controlNumber = 0;
        int branchCode = 2020;
        int number = 0004312;
        String bicEnd = bic.substring(bic.length() - 3);
        int maxbranchCode = 9999;
        int minbranchCode = 1000;
        branchCode = rand.nextInt((maxbranchCode - minbranchCode) + 1) + minbranchCode;
        String branchCodeString = String.valueOf(branchCode);
        if (branchCodeString.length()==3)
            branchCodeString = "0"+branchCodeString;
        else if (branchCodeString.length()==2)
            branchCodeString = "00"+branchCodeString;
        int maxNumber = 9999999;
        int minNumber = 1000000;
        number = rand.nextInt((maxNumber - minNumber) + 1) + minNumber;
        String numberPartString = String.valueOf(number);
        while (numberPartString.length()<7)
        {
            numberPartString="0"+numberPartString;
        }
       String  draftAccountNumber= bicEnd + firstGroup + currency
                + controlNumber + branchCodeString + numberPartString+"0";
        int[] arr = Arrays.stream(draftAccountNumber.split("")).mapToInt(Integer::parseInt).toArray();
       for (int i = 0;i<arr.length;i=i+3)
       {
           arr[i] = arr[i] *7;
           arr[i+1] = arr[i+1];
           arr[i+2] = arr[i+2]*3;
       }
       int[] arr23 = new int [arr.length-1];
       for (int i =0; i<arr23.length;i++)
       {
           arr23[i] = arr[i];
       }

       int sum=0;
        for (int j : arr23) {
            sum = sum + j;
        }
        String sumEnd = String.valueOf(sum).substring(String.valueOf(sum).length() - 1);

        Integer sumEnd3 = Integer.valueOf(sumEnd);
        String controlSurplus = String.valueOf(sumEnd3 * 3).substring(String.valueOf(sumEnd3 * 3).length() - 1);
        controlNumber = Integer.valueOf(controlSurplus);
        branchCode = 2020;
        accountNumber = String.valueOf(firstGroup) + String.valueOf(currency) + String.valueOf(controlNumber) + String.valueOf(branchCode) + String.valueOf(number);
        System.out.print(accountNumber +" "+ accountNumber.length());
    }
}
