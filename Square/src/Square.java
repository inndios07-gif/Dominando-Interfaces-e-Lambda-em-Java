public record Square(double side) implements GeometricFomr {

    @Override
    public double getArea() {
        return side * side;
    }

}
