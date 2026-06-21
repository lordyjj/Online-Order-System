package onlineOrderSystem;

class DrinkOrder extends order{
    private int size;
    public DrinkOrder(int orderNumber, String name, double price, int size){
        super(orderNumber, name, price);
        this.size = size;
    }
    public int getSize(){
         return size; 
    }
    public void setSize(int size){
         this.size = size; 
    }
    @Override
    public double computeTotal(){
        double multiplier;
        if (size == 1) {
            multiplier = 1.0;      
        } else if (size == 2) {
            multiplier = 1.5;      
        } else {
            multiplier = 2.0;      
        }
        return getPrice() * multiplier;
        }   
    @Override
    public void displayOrder(){
        System.out.println("Order " + getOrderNumber());
        System.out.println("Type (1-Food, 2-Drink): 2");
        System.out.println("Name: " + getName());
        System.out.println("Price: " + getPrice());
        System.out.println("Size (1-Small, 2-Medium, 3-Large): " + size);
    }
}
