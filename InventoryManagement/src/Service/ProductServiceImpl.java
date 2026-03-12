package Service;

import java.util.ArrayList;
import java.util.List;

import Dao.ProductDao;
import Model.Product;

public class ProductServiceImpl implements ProductService {
	private final ProductDao dao = new ProductDao();

	@Override
	public void addProduct(Product product) {
		dao.inventory.put(product.getId(), product);
		System.out.println("Product Added Successfully");
		// TODO Auto-generated method stub
		
	}

	@Override
	public Product getProductById(long id) {
		Product p = dao.inventory.get(id);
		
		return p!=null ? p : null;
	}

	@Override
	public List<Product> getAllProducts() {
		
		
		return new ArrayList<Product>(dao.inventory.values());
	}

	@Override
	public void updateProduct(Product product) {
		// TODO Auto-generated method stub
		dao.inventory.put(product.getId(), product);
	}

	@Override
	public Product deleteProduct(long id) {
		Product product = dao.inventory.remove(id);
		return product !=null ? product : null;
	}

	@Override
	public boolean productExists(long id) {
		// TODO Auto-generated method stub
		
		return dao.inventory.containsKey(id);
	}

}
