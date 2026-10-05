package polymorphism;

public class Car extends Vehicle {
    public void drive(){
        System.out.println("Car Drive");
    }
    @Override
    public void service() {
        super.service();
        System.out.println("Car Service ");
    }
}
