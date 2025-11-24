public class Vehicle implements Rentable {
    protected String brand;
    protected String model;
    protected double baseRate;

    public Vehicle(String brand, String model, double baseRate) {
        this.brand = brand;
        this.model = model;
        this.baseRate = baseRate;
    }

    @Override
    public double calculateRent(int hours) {
        return baseRate * hours;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Base Rate: " + baseRate);
    }
}
