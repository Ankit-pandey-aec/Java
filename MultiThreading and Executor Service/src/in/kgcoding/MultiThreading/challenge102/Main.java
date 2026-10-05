package in.kgcoding.MultiThreading.challenge102;

public class Main {
    public static void main(String[] args) {
        TrafficSignal red = new TrafficSignal(TrafficLight.RED);
        TrafficSignal yellow = new TrafficSignal("YELLOW");
        TrafficSignal green = new TrafficSignal("GREEN");
        red.start();
        yellow.start();
        green.start();
    }
}
