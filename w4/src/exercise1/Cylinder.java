package exercise1;

public class Cylinder extends Circle { // Save as "excercise1.Cylinder.java"
    private double height; // private variable
    // Constructor with default color, radius and height
    public Cylinder() {
        super(); // call superclass no-arg constructor excercise1.Circle()
        height = 1.0;
    }

    // Constructor with default radius, color but given height
    public Cylinder(double height) {
        super(); // call superclass no-arg constructor excercise1.Circle()
        this.height = height;
    }

    // Constructor with default color, but given radius, height
    public Cylinder(double radius, double height) {
        super(radius); // call superclass constructor excercise1.Circle(r)
        this.height = height;
    }

    // A public method for retrieving the height
    public double getHeight() {
        return height;
    }

    @Override
    public double getArea(){
        return (2 * Math.PI * getRadius()) + (2 * super.getArea());
    }

    public double getVolume() {
        return super.getArea() * this.height;
    }

    @Override
    public String toString(){
        return "excercise1.Cylinder: subclass of " + super.toString() + " height = " + this.height;
    }
}