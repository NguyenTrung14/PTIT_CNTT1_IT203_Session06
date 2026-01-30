class Product {
    private String productId;
    private String productName;
    private double price;

    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        setPrice(price);
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Gia khong hop le! Gia phai lon hon 0.");
        }
    }

    public void displayInfo() {
        System.out.println("Ma san pham: " + productId);
        System.out.println("Ten san pham: " + productName);
        System.out.println("Gia ban: " + price);
        System.out.println("--------------------------");
    }
}

public class session06_ex3 {
    public static void main(String[] args) {
        Product p1 = new Product("SP01", "Laptop Dell", 150000);
        p1.displayInfo();
        System.out.println("Thu set gia = -5000");
        p1.setPrice(-5000);
        p1.displayInfo();
    }
}
