public class Car extends Vehicle {

    public Car(String brand, String model, double baseRate) {
        super(brand, model, baseRate);
    }

    @Override
    public double calculateRent(int hours) {
        return baseRate * hours + 200;   // extra fixed charge for car
    }
}
