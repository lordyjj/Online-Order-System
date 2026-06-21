package onlineOrderSystem;

public class order {
    private int orderNumber;
     private String name;
      private double price;
    public order(int orderNumber, String name, double price){
        this.orderNumber = orderNumber;
        this.name = name;
        this.price = price;
    }
    public int getOrderNumber(){ 
        return orderNumber; 
    }
    public String getName(){ 
        return name;  
    }
    public double getPrice(){ 
        return price; 
    }
    public void setOrderNumber(int orderNumber){ 
        this.orderNumber = orderNumber; 
    }
    public void setName(String name){ 
        this.name = name; 
    }
    public void setPrice(double price){ 
        this.price = price; 
    }
    public double computeTotal(){
        return price;
    }
    public void displayOrder(){
        System.out.println("Order " + orderNumber);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}