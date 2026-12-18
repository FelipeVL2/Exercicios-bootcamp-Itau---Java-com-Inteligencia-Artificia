public record Circle(double radius)implements Figure {

    private static final double pi = 3.14;

    @Override
    public double getArea() {
       return pi * Math.pow(radius, 2);
    }

}
