import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       List<Product> products = List.of(
               new Product(11,"macbook", 1200),
               new Product(12, "Samsung", 800),
               new Product(13, "Poco",300),
               new Product(14, "LG", 333)
        );

        for (Product product : products) {
            double tax = Product.tax(product.getPrice());
            System.out.println(product.getName() + " " + product.getPrice() + "$ " + "with %: " + tax);
        }
        ProductRepository productRepository = new ProductRepositoryImpl(products);
        Product product = productRepository.findbyId(11);
        System.out.println(product);
        Product product1 = productRepository.findByName("Samsung");
        System.out.println(product1);

        System.out.println("Hello :)");
        System.out.println("How are you?");


    }
}
