class Product {
    int pcode;
    String pname;
    double price;

    Product(int pcode, String pname, double price) {
        this.pcode = pcode;
        this.pname = pname;
        this.price = price;
    }
}

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Pen", 10.5);
        Product p2 = new Product(102, "Pencil", 5.0);
        Product p3 = new Product(103, "Book", 45.0);

        Product low = p1;

        if (p2.price < low.price) {
            low = p2;
        }
        if (p3.price < low.price) {
            low = p3;
        }

        System.out.println("Product with lowest price:");
        System.out.println("Code: " + low.pcode);
        System.out.println("Name: " + low.pname);
        System.out.println("Price: " + low.price);
    }
}
