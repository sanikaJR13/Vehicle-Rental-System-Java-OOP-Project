public class Bike extends Vehicle {

    public Bike(String brand, String model, double baseRate) {
        super(brand, model, baseRate);
    }

    @Override
    public double calculateRent(int hours) {
        return baseRate * hours;   // No extra charge
    }
}
