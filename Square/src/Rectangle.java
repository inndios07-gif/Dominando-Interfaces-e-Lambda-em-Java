public record Rectangle(double height, double base) implements GeometricFomr {

    @Override
    public double getArea() {
        return height * base;
    }
}
