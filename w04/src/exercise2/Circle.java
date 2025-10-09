package exercise2;

public class Circle extends Shape{
    private double radius;

    public Circle() {
        super();
        radius = 1.0;
    }

    public Circle(double r) {
        super();
        radius = r;
    }

    public Circle(double r, String color, boolean filled){
        super(color, filled);
        this.radius = r;
    }

    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return radius*radius*Math.PI;
    }
    public double getPerimeter() {return 2 * Math.PI * this.radius;}
    public String toString() {
        return "Circle[" + super.toString() + "]";
    }
}