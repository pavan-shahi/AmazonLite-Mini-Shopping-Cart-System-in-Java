import java.util.*;

class Product {
    private String name;
    private double price;
    private int qty;

    public Product(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQty() { return qty; }
    public double getTotal() { return price * qty; }

    public String toString() {
        return "Product: " + name + ", Price: " + price + ", Quantity: " + qty;
    }
}

abstract class Discount {
    public abstract double apply(List<Product> items);
}

class FestiveDiscount extends Discount {
    public double apply(List<Product> items) {
        double sum = 0;
        for (Product p : items) sum += p.getTotal();
        return sum * 0.9;
    }
}

class BulkDiscount extends Discount {
    public double apply(List<Product> items) {
        double sum = 0;
        for (Product p : items) {
            if (p.getQty() > 5) sum += p.getTotal() * 0.8;
            else sum += p.getTotal();
        }
        return sum;
    }
}

interface Payment {
    void pay(double amt);
}

class CashPayment implements Payment {
    public void pay(double amt) {
        System.out.println("Total Amount Payable: " + amt);
    }
}

public class AmazonLite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Product> cart = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] in = sc.nextLine().split(" ");
            cart.add(new Product(in[0], Double.parseDouble(in[1]), Integer.parseInt(in[2])));
        }

        String type = sc.nextLine().toLowerCase();
        for (Product p : cart) System.out.println(p);

        Discount d = type.equals("festive") ? new FestiveDiscount() : new BulkDiscount();
        double finalAmt = d.apply(cart);

        new CashPayment().pay(finalAmt);
        sc.close();
    }
}
