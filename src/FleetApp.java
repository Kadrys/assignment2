import java.util.*;

public class FleetApp {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car("Toyota", 2020, 10000, 4));
        vehicles.add(new Bus("Yutong", 2018, 50000, 40));

        for (Vehicle v : vehicles) {
            System.out.println(v.calculateInsuranceFee());
            v.performService();
        }
    }
}
