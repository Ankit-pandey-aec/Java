package encapsulation.kgcoding.geometry;

import java.util.Scanner;

public class Circle {
    private double radiusInCm;
    public Circle(double radiusInCm) {
        if (radiusInCm <= 0) {
            System.out.println("invalid input");
        } else{
            this.radiusInCm = radiusInCm;
    }
    }
    public double getRadiusInCm(){
        return  radiusInCm;
    }
    public void setRadiusInCm(double radiusInCm){
        if(radiusInCm <= 0){
            System.out.println("Invalid input");
        }else {
            this.radiusInCm = radiusInCm;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name : ");
        String name = scanner.next();
        System.out.println(name);

    }
}
