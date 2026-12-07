
package shapes;

public class Square extends Shape {

    private double side;

    public Square(double side) {
        super(4);

        if (side <= 0) {
            throw new IllegalArgumentException(
                    "Side length must be positive"
            );
        }

        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException(
                    "Side length must be positive"
            );
        }

        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }
}
