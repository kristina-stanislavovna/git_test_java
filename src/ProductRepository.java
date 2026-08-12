import java.util.List;

public interface ProductRepository {
    Product findbyId(double id);

    Product findByName(String name);

    List<Product> findByType(Type type);
}
