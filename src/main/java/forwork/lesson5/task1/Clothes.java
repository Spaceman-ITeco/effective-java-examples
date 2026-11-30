package forwork.lesson5.task1;

public abstract class Clothes {
    public Clothes(Size size, double price, String colour,String sex) {
        this.size = size;
        this.price = price;
        this.colour = colour;
        this.sex=sex;
    }

    String sex;

    public String getSex() {
        return sex;
    }

    Size size;
double price;
String colour;
}
