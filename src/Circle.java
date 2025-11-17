public class Circle extends Shape {
    double radius;
    Circle(double radius) {
        super();
        this.radius = radius;
    }

    @Override
    public double area() {
        return this.radius * this.radius * Math.PI;
    }
}
