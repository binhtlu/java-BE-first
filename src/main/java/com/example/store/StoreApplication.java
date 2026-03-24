package com.example.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.store.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
@RestController
public class StoreApplication {

    @Autowired
    private ProductRepository productRepository;

	public static void main(String[] args) {
		SpringApplication.run(StoreApplication.class, args);
	}
	@GetMapping("vi/api/hello")
	public String hello() {
		return "Hello, World!";
	}

    @GetMapping("vi/api/products")
    public Object getProducts() {
        return productRepository.findAll();
    }

}
