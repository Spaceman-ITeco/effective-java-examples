package forwork.lesson5.task1;

import java.util.ArrayList;
import java.util.List;

public class Atelier {


    public static void main(String[] args){
        List<Clothes> clothes = new ArrayList<>();
    clothes.add(new TShirt(Size.L,40,"white","TShirt"));
    clothes.add(new Trousers(Size.S,20,"black","Trousers"));
    clothes.add(new Trousers(Size.S,20,"blue","Trousers"));
    clothes.add(new Skirt(Size.L, 28, "brown","Skirt"));
    clothes.add(new Tie(Size.M, 16, "orange","Tie"));
    clothes.add(new Tie(Size.XXS, 16, "orange","Tie"));
    Atelier atelier = new Atelier();

        atelier.toDressMan(clothes);
        atelier.toDressWoman(clothes);

    }

    public void toDressMan(List<Clothes> clothes ) {
        clothes
                .stream()
                .filter(c -> c.getSex().equals("Tie")||c.getSex().equals("TShirt")||c.getSex().equals("Trousers"))
                .forEach(c -> System.out.println("Men clothes: " + c.sex + " " +c.size + " " +c.colour + " "+c.price));

    }

    public void toDressWoman(List<Clothes> clothes ) {
        clothes
                .stream()
                .filter(c -> c.getSex().equals("Skirt")||c.getSex().equals("TShirt")||c.getSex().equals("Trousers"))
                .forEach(c -> System.out.println("Women clothes: " + c.sex + " " +c.size + " " +c.colour + " "+c.price));

    }
}
