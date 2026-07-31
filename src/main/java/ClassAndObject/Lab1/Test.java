package ClassAndObject.Lab1;

public class Test {
    public static void main(String[] args){

        Circle circle = new Circle();
        circle.radius = 2;

        System.out.println(String.format("Area of the circle %.2f", circle.getArea()));
    }
}
