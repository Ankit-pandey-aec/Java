package Abstraction;

public interface Flyable {
    void fly();

    default void commute() {
        System.out.println("Can commute using wings by flying in the air.");
    }
    static void speed(double speed) {
        System.out.println("Speed is: " + speed);
    }
}
