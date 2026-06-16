
public class ShapeDriver {
    public static void main(String[] args) {
        try {
            Shape badTriangle = new Triangle(1, 2, 10, "red", true);
        } catch (InvalidShapeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        Shape[] shapes = {
            new Circle(5, "blue", true),
            new Rectangle(4, 6, "green", false),
            new Triangle(3, 4, 5, "yellow", true)
        };

        ShapeUtils.printAreas(shapes);
        Shape largestShape = ShapeUtils.largest(shapes);
        System.out.println("Largest shape: " + largestShape);
    }
}
