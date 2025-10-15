package system;
import java.util.ArrayList;

public class RentalService {
    private ArrayList<Car> cars;
    private ArrayList<Booking> bookings;

    public RentalService(){
        cars = new ArrayList<>();
        bookings = new ArrayList<>();

        //Add Cars
        cars.add(new Sedan("Honda City", 2500));
        cars.add(new SUV("Toyota Rumion", 4000));
        cars.add(new Hatchback("Maruti Dzire", 1800));
    }
    public void showAvailableCars(){
        System.out.println("\nAvailable Cars:");
        for (int i = 0; i < cars.size(); i++){
            System.out.print((i+1) + ". ");
            cars.get(i).displayInfo();
        }
    }

    public Booking rentCar(int index, int days, Customer customer){
        if (index >= 0 && index < cars.size()){
            Car c = cars.get(index);
            if (c.getIsAvailable()){
                Booking booking = new Booking(customer, c, days);
                bookings.add(booking);
                System.out.println("Booking Successfull Booking ID: " + booking.getBookingId());
                return booking;
            }else{
                System.out.println("Sorry, this car is alrady rented.");
            }
        }else{
            System.out.println("Invalid car number!");
        }
        return null;
    }
    public void returnCar(String bookingId){
        for (Booking b : bookings){
            if (b.getBookingId().equalsIgnoreCase(bookingId)){
                b.getCar().returnCar();
                System.out.println("Car returned successfully for Booking ID: " + bookingId);
                return;
            }
        }
        System.out.println("Booking Id not found!");
    }

    public int getCount(){
        return cars.size();
    }
}
