// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 2: Inheritance (Transport Fares)

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== Question 2: Vehicle Fares (20 km Trip) ===");

        Vehicle[] vehicles = {
            new Vehicle("GR-1001-24", 5, 10.00),
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-4567-23", 15.00, true),
            new IntercityBus("AS-7890-22", 45, 25.00, "STC"),
            new VipBus("GE-3456-25", 32, 30.00, "OA Travel", true)
        };

        double tripDistance = 20.0;
        for (Vehicle v : vehicles) {
            System.out.printf("%s | Type: %s | Fare (20 km): GHS %.2f%n",
                    v.getDetails(),
                    v.getClass().getSimpleName(),
                    v.calculateFare(tripDistance));
        }
    }
}
