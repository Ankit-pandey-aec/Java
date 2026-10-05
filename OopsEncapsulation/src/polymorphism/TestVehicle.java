package polymorphism;

public class TestVehicle {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        Car car = new Car();
        service(vehicle);
        service(car);

    }
    public static void service(Vehicle veh){
        veh.service();
        if (veh instanceof Car) {
            Car car = (Car) veh;
            car.drive();
        }
    }
}
