package OOPBasics;

class Shape{
    double area(){
        return 0;
    }
}
class Circle extends Shape{
    private final double r;

    public Circle(double r) {
        this.r = r;
    }
    
    @Override
    double area(){
        return Math.PI*r*r;
    }
}

class Square extends Shape{
    private final double side;

    public Square(double side) {
        this.side = side;
    }
    
    @Override
    double area(){
        return side * side;
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(7), new Square(6)};
        for(Shape s: shapes){
            System.out.printf("%.2f%n", s.area());
        }
    }
}
