package forwork.lesson5.task1;

public class Tie extends Clothes implements  MenClothes{
    @Override
    public void toDressMan() {
System.out.println("Галстук мужской:" + getPrice()+ " " + getSize() +" " +  getColour());
    }

    public Tie(Size size, double price, String colour,String sex) {
        super(size,price,colour,sex);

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
