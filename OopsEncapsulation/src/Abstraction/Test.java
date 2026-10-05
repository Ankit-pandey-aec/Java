package Abstraction;

public class Test {
    public static void main(String[] args) {
        Square sq = new Square(5.5);
        System.out.println(sq.calculateArea());
        Circle cir  = new Circle(7.5);
        System.out.println(cir.calculateArea());

        Eagle eagle = new Eagle();
        eagle.fly();
        eagle.commute();
        Flyable.speed(12.5);
        System.out.println( eagle.getBreed());


    }
}
