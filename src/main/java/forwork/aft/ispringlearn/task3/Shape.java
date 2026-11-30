package forwork.aft.ispringlearn.task3;

public interface Shape {
    public double area();
}

class Circle implements Shape{

    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return 3.142*getRadius()*getRadius();
    }

    public double getRadius() {
        return radius;
    }
}

class Rectangle implements Shape{

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    private double width;
    private double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height= height;
    }

    @Override
    public double area() {
        return getWidth()*getHeight();
    }
}