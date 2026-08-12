public class Product {
    private double id;
    private String name;
    private double price;
    private Type type;

    public Product(double id, String name, double price, Type type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public double getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", type=" + type +
                '}' + "\n";
    }

    public static double tax(double price) {
        return price * 0.10;
    }
}
