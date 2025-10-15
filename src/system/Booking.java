package system;
import java.util.Random;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Car car;
    private int days;
    private double totalAmount;

    public Booking(Customer customer, Car car, int days){
        this.customer = customer;
        this.car = car;
        this.days = days;
        this.bookingId = generateBookingId();
        this.totalAmount = car.getRentPerDay() * days;
        car.rentCar();
    }

    private String generateBookingId(){
        Random rand = new Random();
        return "BK" + (1000 + rand.nextInt(9000));
    }

    public void showReciept(){
        System.out.println("\n============ RENTAL RECIEPT ==========");
        System.out.println("Booking ID : " + bookingId);
        customer.displayCustomerInfo();
        System.out.println("Car Model : " + car.getModel());
        System.out.println("Days      : " + days);
        System.out.println("Rate/Days : ₹" + car.getRentPerDay());
        System.out.println("--------------------------------------");
        System.out.println("Total Bill : ₹" + totalAmount);
        System.out.println("=======================================");
    }

    public String getBookingId(){
        return bookingId;
    }
    public Car getCar(){
        return car;
    }
}
