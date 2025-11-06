public class Square {
    private double side;

    public Square() { this(0.0); }

    public Square(double side) { this.side = side; }

    public double getSide() { return side; }

    public void setSide(double side) { this.side = side; }

    public double getArea() { return side * side; }

    public String toString() {
        return "Square [side=" + side + ", area=" + getArea() + "]";
    }
}


