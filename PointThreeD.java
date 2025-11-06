public class PointThreeD {
    private double xPoint, yPoint, zPoint;

    public PointThreeD() { this(0, 0, 0); }

    public PointThreeD(double x, double y, double z) {
        xPoint = x;
        yPoint = y;
        zPoint = z;
    }

    public double getxPoint() { return xPoint; }
    public double getyPoint() { return yPoint; }
    public double getzPoint() { return zPoint; }

    public String toString() {
        return "PointThreeD [xPoint=" + xPoint + ", yPoint=" + yPoint + ", zPoint=" + zPoint + "]";
    }
}


