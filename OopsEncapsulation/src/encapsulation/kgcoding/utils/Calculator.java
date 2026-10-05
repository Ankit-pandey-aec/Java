package encapsulation.kgcoding.utils;

import encapsulation.kgcoding.geometry.Circle;
import encapsulation.kgcoding.geometry.Rectangle;

public class Calculator {
    public double areaOfCircle(double radius){
        return Math.PI * Math.pow(radius, 2);
    }
    public double areaOfRectangle(double length , double width){
        return length * width;
    }

    public static void main(String[] args) {
        Circle circle = new Circle(20.5);
        System.out.println(circle.getRadiusInCm());
        Rectangle rect = new Rectangle(10.8,11.5);
        Calculator calci = new Calculator();
        System.out.println(calci.areaOfCircle(circle.getRadiusInCm()));
        System.out.println(calci.areaOfRectangle(rect.getLengthInCm(), rect.getWidthInCm()));
    }
}
