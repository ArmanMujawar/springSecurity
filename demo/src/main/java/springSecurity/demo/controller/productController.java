package springSecurity.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;




@RestController
@RequestMapping("/product")
public class productController {

    private record Product(
        Integer productId, String productName,
        double price){}
    
    
        List<Product> products = new ArrayList<>(
            List.of(
               new Product(1, "iphone", 55000),
               new Product(1, "iPhone 15", 75000),
                new Product(2, "Samsung S23", 68000),
                new Product(3, "OnePlus 12", 62000),
                new Product(4, "Pixel 8", 71000),
                new Product(5, "Redmi Note 13", 22000),
                new Product(6, "Realme GT", 30000),
                new Product(7, "Vivo V29", 36000),
                new Product(8, "Oppo Reno 11", 39000),
                new Product(9, "Nothing Phone 2", 45000),
                new Product(10, "Motorola Edge 40", 28000)
            )
        );

    @GetMapping
    public List<Product> getProducts(){
        return products;
    }

    @PostMapping("/save")
    public Product saveProduct(@RequestBody Product product) {
        
        products.add(product);
        
        return product;
    }

    
  
    @GetMapping("/csrf")
            public CsrfToken getToken(HttpServletRequest request){
                return (CsrfToken) request.getAttribute("_csrf");
            }


            }
