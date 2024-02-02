package app.rentice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.Product;
import app.rentice.service.ProductService;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true",maxAge = 3600)
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@GetMapping("/findAllProduct")
	public ResponseEntity<List<Product>> findAllProduct()
	{
		return new ResponseEntity<List<Product>>(productService.findAllProduct(),HttpStatus.OK);
	}
	
	@GetMapping("/findProductById")
	public ResponseEntity<Product> findProductById(@RequestParam("id") Long idProduct)
	{
		return new ResponseEntity<Product>(productService.findProductById(idProduct),HttpStatus.OK);
	}
	
	@PostMapping("/saveProduct")
	public ResponseEntity<String> saveProduct(@RequestBody Product product)
	{
		return new ResponseEntity<String>(productService.saveProduct(product),HttpStatus.OK);
	}
	
	
	@PutMapping("/updateProduct")
	public ResponseEntity<String> updateProduct(@RequestBody Product product)
	{
		return new ResponseEntity<String>(productService.saveProduct(product),HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteProductById/{id}")
	public ResponseEntity<String> deleteProductById(@PathVariable("id") Long idProduct)
	{
		return new ResponseEntity<String>(productService.deleteProduct(idProduct),HttpStatus.OK);
	}
	
	
	
}
