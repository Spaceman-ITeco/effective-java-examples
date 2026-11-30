package forwork;

import java.util.Scanner;

public class SPRCalculation {
    public static void main(String[] args) {

        int Tzaprosh=0;
        int TELmin=0;
        int TprodcatMAX=0;
        int TELmax=0;
        System.out.println("Введите Tzaprosh: ");
        Scanner scanner = new Scanner(System.in);
        Tzaprosh=Integer.parseInt(scanner.nextLine());
        System.out.println("Введите TELmin: ");
        Scanner scanner1 = new Scanner(System.in);
        TELmin=Integer.parseInt(scanner1.nextLine());
        System.out.println("Введите TprodcatMAX: ");
        Scanner scanner2 = new Scanner(System.in);
        TprodcatMAX=Integer.parseInt(scanner2.nextLine());
        System.out.println("Введите TELmax: ");
        Scanner scanner3 = new Scanner(System.in);
        TELmax=Integer.parseInt(scanner3.nextLine());
        int  T1 = Math.min(Math.max(Tzaprosh,TELmin), Math.min(TELmax,TprodcatMAX)) ;
        double T = T1-1;
        System.out.println("T1 равно: " + T1 + " T равно: " + T);
        double AVG_OFFER_INCOME=0;
        double MAX_IDB=0;
        double CONS_LOAN_DEBT=0;
        System.out.println("Введите AVG_OFFER_INCOME: ");
        Scanner scanner4 = new Scanner(System.in);
        AVG_OFFER_INCOME=Double.parseDouble(scanner4.nextLine());
        System.out.println("Введите MAX_IDB: ");
        Scanner scanner5 = new Scanner(System.in);
        MAX_IDB=Double.parseDouble(scanner5.nextLine());
        System.out.println("Введите CONS_LOAN_DEBT: ");
        Scanner scanner6 = new Scanner(System.in);
        CONS_LOAN_DEBT=Double.parseDouble(scanner6.nextLine());
        double MP = AVG_OFFER_INCOME*MAX_IDB-CONS_LOAN_DEBT;
        System.out.println("MP равно: " + MP);
        System.out.println("Введите rate: ");
        Scanner scanner7 = new Scanner(System.in);
        double rate=Double.parseDouble(scanner7.nextLine());
        double MIR= rate/1200;
        double  MSK = MP*((1-Math.pow((1+MIR),-T))/MIR); // maxQty
        System.out.println("MSK равно: " + MSK);
        System.out.println("Введите AVG_PURE_INCOME: ");
        Scanner scanner8 = new Scanner(System.in);
        double AVG_PURE_INCOME=Double.parseDouble(scanner8.nextLine());
        double MP_PTI85=AVG_PURE_INCOME*0.8-CONS_LOAN_DEBT;
        System.out.println("MP(ПДН85)равно: " + MP_PTI85);
        double  MSK_PTI85 = MP_PTI85*((1-Math.pow((1+MIR),-T))/MIR);
        System.out.println("MSK(ПДН85) равно: " + MSK_PTI85);
        System.out.println("Введите remainingQty(L-ОСЗ-Остаток суммы задолженности:) ");
        Scanner scanner9 = new Scanner(System.in);
        double remainingQty=Double.parseDouble(scanner9.nextLine());
        double KZ = remainingQty * (MIR/(1-Math.pow((1+MIR),-T)));
        System.out.println("КЗ равно: " + KZ);
    }
}
