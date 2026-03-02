class Product {
    private String productName;
    private double price;

    Product(String name, double price) {
        this.productName = name;
        this.price = price;
    }

    double calculateDiscount() {
        return 0;
    }

    double getPrice() {
        return price;
    }
}

class Electronics extends Product {

    Electronics(String name, double price) {
        super(name, price);
    }

    double calculateDiscount() {
        return getPrice() * 0.10;
    }
}

class Clothing extends Product {

    Clothing(String name, double price) {
        super(name, price);
    }

    double calculateDiscount() {
        return getPrice() * 0.20;
    }
}

public class ShoppingSystem {
    public static void main(String[] args) {

        Product p1 = new Electronics("Laptop", 50000);
        Product p2 = new Clothing("Shirt", 2000);

        System.out.println("Electronics Discount: " + p1.calculateDiscount());
        System.out.println("Clothing Discount: " + p2.calculateDiscount());
    }
}