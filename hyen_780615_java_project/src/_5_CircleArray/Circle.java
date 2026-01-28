package _5_CircleArray;

public class Circle {
    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public double getArea() {
        return radius*radius*3.14;
    }
}
