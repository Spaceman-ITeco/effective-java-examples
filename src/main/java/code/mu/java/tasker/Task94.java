package code.mu.java.tasker;

//Дан текст со словами. Запишите в массив все слова, начинающиеся на букву "a".

import java.util.Arrays;

public class Task94 {
    public static void main(String[] args){
        String string = "Однажды, в студеную зимнюю пору\n" +
                "Я из лесу вышел; был сильный мороз.\n" +
                "Гляжу, поднимается медленно в гору\n" +
                "Лошадка, везущая хворосту воз.\n" +
                "И шествуя важно, в спокойствии чинном,\n" +
                "Лошадку ведет под уздцы мужичок\n" +
                "В больших сапогах, в полушубке овчинном,\n" +
                "В больших рукавицах... а сам с ноготок!\n" +
                "«Здорово, парнище!» — Ступай себе мимо! —\n" +
                "«Уж больно ты грозен, как я погляжу!\n" +
                "Откуда дровишки?» — Из лесу, вестимо;\n" +
                "Отец, слышишь, рубит, а я отвожу.\n" +
                "(В лесу раздавался топор дровосека.) —\n" +
                "«А что, у отца-то большая семья?»\n" +
                "— Семья-то большая, да два человека\n" +
                "Всего мужиков-то: отец мой да я... —\n" +
                "«Так вон оно что! А как звать тебя?»\n" +
                "— Власом. —\n" +
                "«А кой тебе годик?» — Шестой миновал...\n" +
                "Ну, мертвая! — крикнул малюточка басом,\n" +
                "Рванул под уздцы и быстрей зашагал.";
        String string1 = string.replaceAll("[^\\p{L} \\n]", "").replace('\n', ' ');
        System.out.println(string1);

        String [] aString = Arrays.stream(string1.split(" ")) .filter(s -> s.startsWith("а") || s.startsWith("А") )
                .toArray(String[]::new);

        System.out.println(Arrays.toString(aString));

        String[] aString1 = Arrays.stream(string1.split(" "))
                .filter(s -> s.regionMatches(true, 0, "а", 0, 1))
                .toArray(String[]::new);
        System.out.println(Arrays.toString(aString1));
        String[] aString2 = Arrays.stream(string1.split(" "))
                .filter(s -> !s.isEmpty() && s.charAt(0) == 'а' ||!s.isEmpty() && s.charAt(0) == 'А')
                .toArray(String[]::new);
        System.out.println(Arrays.toString(aString2));
    }
}
