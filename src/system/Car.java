package system;

public class Car {
    protected String model;
    protected double rentPerDay;
    protected boolean isAvailable;

    public Car (String model, double rentPerDay){
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable =true;
    }

    public String getModel() {
        return model;
    }
    public double getRentPerDay(){
        return rentPerDay;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }
    public void rentCar(){
        isAvailable = false;
    }
    public void returnCar(){
        isAvailable = true;
    }
    public void displayInfo(){
        System.out.println("Model: " + model + " | Rate/Day: ₹" + rentPerDay + " | Available: " + (isAvailable ? "Yes" : "No"));
    }
}
