public class Product {
    private int code;
    private String name;
    private double price;
    private int stock;
    private int sold;

    public Product(int code, String name, double price, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
    }

    // Getters
    public int getCode() { return code; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public int getSold() { return sold; }

    // Business logic
    public boolean sell(int qty) {
        if (qty <= 0 || qty > stock) return false;
        stock -= qty;
        sold += qty;
        return true;
    }

    public void restock(int qty) {
        if (qty > 0) stock += qty;
    }

    public double getRevenue() {
        return sold * price;
    }

    @Override
    public String toString() {
        return String.format(
                "Code: %d | Name: %s | Price: %.2f | Stock: %d | Sold: %d",
                code, name, price, stock, sold
        );
    }
}
