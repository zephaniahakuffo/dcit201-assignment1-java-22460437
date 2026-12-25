// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
