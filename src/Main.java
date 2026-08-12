import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       List<Product> products = List.of(
               new Product(11,"macbook", 1200, Type.TECH),
               new Product(12, "Samsung", 800, Type.TECH),
               new Product(13, "Poco",300, Type.TECH),
               new Product(14, "LG", 333, Type.TECH),
               new Product(15, "Pizza", 10, Type.PRODUCT),
               new Product(16, "Coca-cola", 7, Type.DRINK)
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

        List<Product> byType = productRepository.findByType(Type.TECH);
        System.out.println(byType);


    }
}
