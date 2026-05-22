public class Product {
    private final String name;
    private final double price;
    private String description;

    public Product(String name, double price) {
        this(name, price, "");
    }

    public Product(String name, double price, String description) {
        this.name = name == null ? "" : name;
        this.price = price < 0 ? 0 : price;
        this.description = description == null ? "" : description;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
}