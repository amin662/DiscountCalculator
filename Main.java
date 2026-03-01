import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter product price: ");
    double price = scanner.nextDouble();

    System.out.print("Enter quantity: ");
    int quantity = scanner.nextInt();

    System.out.print("Enter discount %: ");
    double discount = scanner.nextDouble();

    Product product = new Product(price, quantity);
    Discount calculator = new Discount();

    double total = product.getTotalPrice();
    double finalPrice = calculator.applyDiscount(total, discount);

    System.out.println("Total before discount: " + total);
    System.out.println("Final price after discount: " + finalPrice);
  }
}