package forwork.aft.ispringlearn.task3;

public class Main {
    public static void main(String[] args){
        Circle circle = new Circle(6.25);
        System.out.println("Square of circle with radius " + circle.getRadius() + " is " + circle.area());
        Rectangle rectangle = new Rectangle(7.67, 8.24);
        System.out.println("Square of rectangle with width " + rectangle.getWidth() + " and height " + rectangle.getHeight() + " is " + rectangle.area());
    }
}
