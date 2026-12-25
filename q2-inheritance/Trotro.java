// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 2: Inheritance (Transport Fares)

public class Trotro extends Vehicle {
    private static final double TROTRO_RATE_PER_KM = 0.80;

    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
