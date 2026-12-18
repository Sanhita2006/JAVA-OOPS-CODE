public class Shape {
    public double area() {
        return 0;
    }

    public static void main(String[] args) {
        Circle c = new Circle(5.0);
        System.out.println("Circle Area: " + c.area());

        Triangle t = new Triangle(4.0, 6.0);
        System.out.println("Triangle Area: " + t.area());

        Triangle.Rectangle r = t.new Rectangle(4.0, 5.0);
        System.out.println("Rectangle Area: " + r.area());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    class Rectangle {
        private double length;
        private double width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        public double area() {
            return length * width;
        }
    }
}