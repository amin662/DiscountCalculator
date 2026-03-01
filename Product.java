public class Product {

    private double price;
    private int quantity;

    public Product(double price, int quantity){
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice(){
        return price * quantity;
    }

}

