package exercise2;

public class Shape {
    private String color;
    private boolean filled;

    public Shape(){
        this("green", true);
    }

    public Shape(String color){
        this(color, true);
    }

    public Shape(String color, boolean filled){
        this.filled = filled;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    @Override
    public String toString() {
        return "Shape[color=" + this.color + ",filled=" + (filled ? "true]" : "false]");
    }
}
