// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 2: Inheritance in Java


public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("GT-9012-22", 45, 30.00, "STC"),
            new VipBus("GE-3456-25", 32, 40.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("20 km Trip Fare: GHS %.2f%n%n", v.calculateFare(tripKm));
        }
    }
}

