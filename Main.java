import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RentalService service = new RentalService();
        Scanner sc = new Scanner(System.in);

        // Pre-added vehicles
        service.addVehicle(new Car("Tata", "Tiago", 100));
        service.addVehicle(new Bike("Honda", "Shine", 50));
        service.addVehicle(new Truck("Mahindra", "LoadKing", 300));

        while (true) {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Show Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.displayVehicles();
                    break;

                case 2:
                    System.out.print("Enter vehicle index (0-Car, 1-Bike, 2-Truck): ");
                    int index = sc.nextInt();
                    Vehicle v = service.getVehicle(index);

                    if (v != null) {
                        System.out.print("Enter rental hours: ");
                        int hours = sc.nextInt();
                        double cost = v.calculateRent(hours);
                        System.out.println("Total Rent: " + cost);
                    } else {
                        System.out.println("Invalid vehicle!");
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
