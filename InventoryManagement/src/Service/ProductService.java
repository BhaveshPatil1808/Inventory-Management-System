package Service;

import java.util.List;

import Model.Product;

public interface ProductService {
	void addProduct(Product product);
	Product getProductById(long id);
	List<Product> getAllProducts();
	void updateProduct(Product product);
	Product deleteProduct(long id);
	boolean productExists(long id);

}
