interface Shape{
    double getArea();
}

class Rectangle implements Shape{
    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    public double getArea(){
        return width * height;
    }
}


class Circle implements Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public double getArea(){
        return Math.PI * radius * radius;
    }
}

class AreaCalculator{
    public double sumareas(Shape[] shapes){
        double totalarea = 0;
        for(Shape shape: shapes){
            totalarea += shape.getArea();
        }
        return totalarea;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes  = new Shape[2];
        shapes[0] = new Rectangle(5, 7);
        shapes[1] = new Circle(3);
    
    AreaCalculator calculator = new AreaCalculator();
    double totalarea = calculator.sumareas(shapes);
    System.out.println("Total Area: " + totalarea );
}
}