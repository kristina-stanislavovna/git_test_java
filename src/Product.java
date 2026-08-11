public class Product {
    private double id;
    private String name;
    private double price;

    public Product(double id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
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

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public static double tax(double price) {
        return price * 0.10;
    }
}
