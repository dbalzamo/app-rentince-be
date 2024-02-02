package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Product;
import app.rentice.repository.RepoProduct;


@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	private RepoProduct repoProduct;
	
	
	@Override
	public String saveProduct(Product product) {
		repoProduct.save(product);
		return "Insert product successfully.";
	}

	@Override
	public String updateProduct(Product product) {
		repoProduct.save(product);
		return "Updated product successfully.";
	}

	@Override
	public String deleteProduct(Long id) {
		repoProduct.deleteById(id);
		return "Deleted product successfully.";
	}

	@Override
	public List<Product> findAllProducts() {
		return repoProduct.findAll();
	}

	@Override
	public List<Product> findAllProduct() {
		// TODO Auto-generated method stub
		return repoProduct.findAll();
	}

	@Override
	public Product findProductById(Long idProduct) {
		// TODO Auto-generated method stub
		return repoProduct.findById(idProduct).orElse(null);
	}

	
}