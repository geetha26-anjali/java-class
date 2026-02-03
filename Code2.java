class Rectangle {
    double length;
    double width;
    double Area() {
        return length * width;
    }
    double Perimeter() {
        return 2 * (length + width);
    }
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.length = 10;
        rect.width = 5;
        System.out.println("Area of Rectangle: " + rect.Area());
        System.out.println("Perimeter of Rectangle: " + rect.Perimeter());
    }
}
