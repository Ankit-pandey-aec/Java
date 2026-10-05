package in.kgcoding.MultiThreading.challenge102;

public enum TrafficLight {
    RED(5000),
    YELLOW(1000),
    GREEN(3000);

    private final int onTimeInMilliSeconds;

    TrafficLight(int onTimeInMilliSeconds) {
        this.onTimeInMilliSeconds = onTimeInMilliSeconds;
    }

    public int getOnTimeInMilliSeconds() {
        return onTimeInMilliSeconds;
    }
}
