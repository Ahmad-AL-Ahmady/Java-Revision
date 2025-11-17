public class Triangle extends Shape {
    double ka3da;
    double ertefaa3;

    Triangle(double ka3da, double ertefaa3) {
        super();
        this.ka3da = ka3da;
        this.ertefaa3 = ertefaa3;
    }

    @Override
    public double area() {
        return (0.5 * this.ka3da * this.ertefaa3);
    }
}
