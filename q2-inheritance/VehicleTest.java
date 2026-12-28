// Name: Issah Hasana
// Student ID: 22490209
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GW-5678-25", 10.00, true),
            new IntercityBus("GT-2468-26", 50, 20.00, "STC"),
            new VipBus("GT-1357-27", 30, 30.00, "VIP Jeoun", true)
        };

        System.out.println("TRANSPORT FARE TESTS");
        System.out.println("====================");

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                vehicle.calculateFare(20)
            );

            System.out.println();
        }
    }
}