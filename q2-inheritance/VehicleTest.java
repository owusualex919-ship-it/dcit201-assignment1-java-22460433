// Alexander Kwabena Owusu
// 22460433
// Q2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        // Create one of each vehicle
        Vehicle vehicle = new Vehicle("GR-1234-24", 15, 10.0);

        Trotro trotro = new Trotro("GR-5678-24", 18, 8.0, "Accra-Kasoa");

        Taxi taxi = new Taxi("GR-9012-24", 12.0, true);

        IntercityBus bus = new IntercityBus("GR-3456-24", 45, 20.0, "STC");

        VipBus vipBus = new VipBus("GR-7890-24", 50, 30.0, "VIP Jeoun", true);

        // Store all vehicles in one array
        Vehicle[] vehicles = {vehicle, trotro, taxi, bus, vipBus};

        // Loop through the array
        for (int i = 0; i < vehicles.length; i++) {

            System.out.println(vehicles[i].getDetails());

            System.out.println("Fare for 20 km: GHS " + vehicles[i].calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}