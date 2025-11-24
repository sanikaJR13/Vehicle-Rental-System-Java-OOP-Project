public class Truck extends Vehicle {

    public Truck(String brand, String model, double baseRate) {
        super(brand, model, baseRate);
    }

    @Override
    public double calculateRent(int hours) {
        return (baseRate * hours) + 500;  // Trucks have more charges
    }
}
