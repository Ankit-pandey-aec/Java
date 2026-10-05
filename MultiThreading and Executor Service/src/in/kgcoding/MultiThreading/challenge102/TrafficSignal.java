package in.kgcoding.MultiThreading.challenge102;

public class TrafficSignal extends Thread {
    private final TrafficLight light;
    public TrafficSignal(TrafficLight light){
        this.light = light;
    }
    public TrafficSignal(String light){
        this.light = TrafficLight.valueOf(light);
    }

    @Override
    public void run() {
       signal(light);
    }

    synchronized public static void signal (TrafficLight light){
       System.out.printf("The signal is %s\n",light);
        try {
            Thread.sleep(light.getOnTimeInMilliSeconds());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
