package system;
public class Customer {
    private String name;
    private String phone;
    private String id;

    public Customer(String name, String phone, String id){
        this.name = name;
        this.phone = phone;
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public String getPhone(){
        return phone;
    }
    public String getId(){
        return id;
    }

    public void displayCustomerInfo(){
        System.out.println("Customer: " + name + " | phone: " + phone + " | ID: " + id);
    }
}
