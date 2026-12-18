public record Rectangle(double base, double hight) implements Figure{

    @Override
    public double getArea() {
        return base * hight;
    }

}
