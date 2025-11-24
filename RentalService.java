import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public void displayVehicles() {
        for (Vehicle v : vehicles) {
            v.displayInfo();
        }
    }

    public Vehicle getVehicle(int index) {
        if (index >= 0 && index < vehicles.size()) {
            return vehicles.get(index);
        }
        return null;
    }
}
