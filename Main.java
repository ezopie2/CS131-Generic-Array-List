public class Main {
    public static void main(String[] args) {
        FirstList<Integer> intList = new FirstList<>();
        for (int i = 0; i < 10; i++) intList.addItem(i);
        intList.addItem(6, 2);
        System.out.println("New Size is: 20");
        System.out.print("Item number 3 is: ");
        System.out.print(intList.getItem(2));
        System.out.println(" and should be a 6");
        
        System.out.println("The first four items in the list are:");
        for (int i = 0; i < 3; i++) {
            System.out.print(intList.getItem(i) + " ");
        }
        System.out.println(intList.getItem(4) + " ");


        System.out.println("Squares:");
        FirstList<Square> squareList = new FirstList<>();
        for (int i = 0; i < 20; i++) squareList.addItem(new Square(i));
        System.out.println(squareList.getItem(1));
        System.out.println(squareList.getItem(15));

        FirstList<PointThreeD> pointList = new FirstList<>();
        for (int i = 0; i < 20; i++) pointList.addItem(new PointThreeD(i, i, i));

        PointThreeD p3 = pointList.getItem(3), p12 = pointList.getItem(12);
        double d = Math.sqrt(Math.pow(p12.getxPoint() - p3.getxPoint(), 2)
                           + Math.pow(p12.getyPoint() - p3.getyPoint(), 2)
                           + Math.pow(p12.getzPoint() - p3.getzPoint(), 2));
        System.out.printf("Point Distance: %.2f%n", d);

        System.out.println("ShapeList contents:");
        FirstList<Object> shapeList = new FirstList<>();
        shapeList.addItem(new PointThreeD(2, 3, 5));
        shapeList.addItem(new Square(2));
        System.out.println(shapeList.getItem(0));
        System.out.println(shapeList.getItem(1));
    }
}

