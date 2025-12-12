import java.util.ArrayList;

public class Store {

    private ArrayList<Product> products = new ArrayList<>();

    public boolean addProduct(Product p) {
        for (Product pr : products) {
            if (pr.getCode() == p.getCode()) return false; // duplicate
        }
        products.add(p);
        return true;
    }

    public Product findByCode(int code) {
        for (Product p : products) {
            if (p.getCode() == code) return p;
        }
        return null;
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void showLowStock() {
        boolean found = false;
        for (Product p : products) {
            if (p.getStock() < 5) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("No low-stock products.");
    }

    public double inventoryValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getStock();
        }
        return total;
    }

    public void salesReport() {
        int totalUnits = 0;
        double totalRevenue = 0;

        for (Product p : products) {
            totalUnits += p.getSold();
            totalRevenue += p.getRevenue();
        }

        System.out.println("Total Units Sold: " + totalUnits);
        System.out.println("Total Revenue: $" + totalRevenue);
    }

    public Product bestSelling() {
        if (products.isEmpty()) return null;

        Product best = products.get(0);
        for (Product p : products) {
            if (p.getSold() > best.getSold()) {
                best = p;
            }
        }
        return best;
    }
}
