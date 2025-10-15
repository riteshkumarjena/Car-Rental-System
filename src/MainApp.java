import java.util.Scanner;
import system.*;

public class MainApp{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        RentalService Service = new RentalService();

        while (true){
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. View available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();// Consume newline

            switch (choice){
                case 1:
                    Service.showAvailableCars();
                    break;
                case 2:
                    Service.showAvailableCars();
                    System.out.print("Enter car number to rent: ");
                    int index = sc.nextInt() - 1;
                    System.out.print("Enter number of days: ");
                    int days = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone Number: ");
                    String phone = sc.nextLine();
                    System.out.println("Enter Id(like Aadhhar/Pan): ");
                    String id = sc.nextLine();

                    Customer cust = new Customer(name, phone, id);
                    Booking booking = Service.rentCar(index, days, cust);
                    if (booking != null) {
                        booking.showReciept();
                    }
                    break;
                case 3:
                    System.out.print("Enter Booking ID to return: ");
                    String bookingId = sc.nextLine();
                    Service.returnCar(bookingId);
                    break;

                case 4:
                    System.out.println("Thank you for using car Rental System!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}