public class TestRectangle {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle(3, 6);

        int result = r1.compareTo(r2);

        if (result > 0)
            System.out.println("r1 is larger");
        else if (result < 0)
            System.out.println("r2 is larger");
        else
            System.out.println("Both rectangles are equal");
    }
}
