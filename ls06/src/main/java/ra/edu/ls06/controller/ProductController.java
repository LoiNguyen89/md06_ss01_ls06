package ra.edu.ls06.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ls06.model.Product;
import ra.edu.ls06.model.ProductList;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final List<Product> products = List.of(
            new Product(1L, "Laptop", 1500.0),
            new Product(2L, "Smartphone", 800.0),
            new Product(3L, "Tablet", 600.0)
    );

    // GET /products → JSON
    @GetMapping(produces = "application/json")
    public List<Product> getProductsJson() {
        return products;
    }

    // GET /products/xml → XML
    @GetMapping(value = "/xml", produces = "application/xml")
    public ProductList getProductsXml() {
        return new ProductList(products);
    }
}
