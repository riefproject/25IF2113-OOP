package exercise2;

public class Xcercise2Test {
    public static void main(String[] args) {
        Shape shape = new Shape();
        Rectangle rect = new Rectangle(10, 20);
        Circle circle = new Circle(10);
        Square square = new Square(10);

        System.out.println(shape.toString());
        System.out.println(rect.toString());
        System.out.println(circle.toString());
        System.out.println(square.toString());
    }
}
