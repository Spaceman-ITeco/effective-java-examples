package forwork;

import java.util.Random;

public class RandomRegistryName {

    public static void main(String[] args) {
        String registryName="RegistryName";

        int min = 1000;
        int max = 999999;
        Random rand = new Random();
        int numberDoc = rand.nextInt((max - min) + 1) + min;
        String fileExtention=".xls";
        if(numberDoc % 2 == 0)
            fileExtention=".xml";

        registryName = registryName + numberDoc + fileExtention;


        System.out.println(registryName);
    }
}
