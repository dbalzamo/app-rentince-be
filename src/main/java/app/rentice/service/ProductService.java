package app.rentice.service;

import java.util.List;

import app.rentice.model.Product;


public interface ProductService {
	
	public List<Product> findAllProduct();
	
	public Product findProductById(Long idProduct);

	public String saveProduct(Product product);
	
	public String updateProduct(Product product);
	
	public String deleteProduct(Long id);
	
	public List<Product> findAllProducts();
	
}