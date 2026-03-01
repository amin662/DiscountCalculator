public class Discount{
    public double applyDiscount(double totalPrice, double discountPercent){

        double discountAmount = totalPrice * (discountPercent / 100);
        return totalPrice - discountAmount;

    }
}
