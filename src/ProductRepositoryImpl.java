import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements ProductRepository{
    private List<Product> products;

    public ProductRepositoryImpl(List<Product> products) {
        this.products = products;
    }

    /**
     * The method to find product by it's id.
     * @param id the id of the product
     * @return found product
     */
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

    /**
     * The method to find all products by name.
     * @param name the name of the product
     * @return found product
     */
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

    @Override
    public List<Product> findByType(Type type) {
        List<Product> findByType = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getType() == type) {
                findByType.add(products.get(i));
            }
        }
        return findByType;
    }
}
