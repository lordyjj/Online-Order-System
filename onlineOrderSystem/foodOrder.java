package onlineOrderSystem;

public class foodOrder extends order{
    private int quantity;
    public foodOrder(int orderNumber, String name, double price, int quantity){
        super(orderNumber, name, price);
        this.quantity = quantity;
    }
    public int getQuantity(){ 
        return quantity; 
    }
    public void setQuantity(int quantity){ 
        this.quantity = quantity; 
    }
    @Override
    public double computeTotal(){
        return getPrice() * quantity;
    }
    @Override
    public void displayOrder(){
        System.out.println("Order " + getOrderNumber());
        System.out.println("Type (1-Food, 2-Drink): 1");
        System.out.println("Name: " + getName());
        System.out.println("Price: " + getPrice());
        System.out.println("Quantity: " + quantity);
    }
}