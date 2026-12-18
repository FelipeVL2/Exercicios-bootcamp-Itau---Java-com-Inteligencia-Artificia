public record Square(double side) implements Figure {

    @Override
    public double getArea() {
        return side * side;
    }

}
