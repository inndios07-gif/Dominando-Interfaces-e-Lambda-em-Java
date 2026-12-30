public record Circle(double radius) implements GeometricFomr {

    private static final double pi = 3.14;

     @Override
    public double getArea() {
        return pi *(radius * radius);
    }
}

