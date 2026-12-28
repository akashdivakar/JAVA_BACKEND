class Product {
    int productId;
    double price;

    void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Price: " + price);
    }
}

class Electronics extends Product {
    void displayCategory() {
        System.out.println("Category: Electronics");
    }
}

class Clothing extends Product {
    void displayCategory() {
        System.out.println("Category: Clothing");
    }
}

class Books extends Product {
    void displayCategory() {
        System.out.println("Category: Books");
    }
}

public class ShoppingDemo {
    public static void main(String[] args) {
        Electronics e = new Electronics();
        e.productId = 101;
        e.price = 15000;

        Clothing c = new Clothing();
        c.productId = 102;
        c.price = 1200;

        Books b = new Books();
        b.productId = 103;
        b.price = 450;

        e.displayCategory();
        e.displayProduct();
        System.out.println();

        c.displayCategory();
        c.displayProduct();
        System.out.println();

        b.displayCategory();
        b.displayProduct();
    }
}