package forwork.lesson5.task1;

public class TShirt extends Clothes implements  MenClothes,WomenClothes{
    @Override
    public void toDressMan() {

    }

    public TShirt(Size size, double price, String colour,String sex) {
        super(size,price,colour,sex);

    }

    @Override
    public void toDressWoman() {

    }
    Size size;

    public Size getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public String getColour() {
        return colour;
    }

    double price;
    String colour;
}
