// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 2: Inheritance (test program)

public class VehicleTest {
    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2345-23", 15, 3.00, "Madina - Circle"),
            new Taxi("GE-3456-22", 10.00, true),
            new Taxi("GW-4567-21", 10.00, false),
            new IntercityBus("AS-5678-24", 50, 40.00, "Adom Transport"),
            new VipBus("GN-6789-25", 30, 60.00, "Royal Coaches", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + " -> " + v.getDetails());
            System.out.printf("   Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }
    }
}
