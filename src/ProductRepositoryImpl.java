import java.util.List;

public class ProductRepositoryImpl implements ProductRepository{
    private List<Product> products;

    public ProductRepositoryImpl(List<Product> products) {
        this.products = products;
    }

    @Override
    public Product findbyId(double id) {
        Product x = null;
        for (Product product : products) {
            if (product.getId() == id) {
                x = product;
            }
        }
        return x;
    }

    @Override
    public Product findByName(String name) {
        Product x = null;
        for (Product product : products) {
            if (product.getName().equals(name)) {
                x = product;
            }
        }
        return x;
    }
}
