public interface ProductRepository {
    Product findbyId(double id);

    Product findByName(String name);
}
