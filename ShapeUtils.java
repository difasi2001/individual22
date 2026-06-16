public class ShapeUtils {
    public static void printAreas(Shape[] shapes) {
        for (Shape s : shapes) {
            System.out.println(s + " Area=" + s.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape max = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > max.getArea()) {
                max = s;
            }
        }
        return max;
    }
}

    

