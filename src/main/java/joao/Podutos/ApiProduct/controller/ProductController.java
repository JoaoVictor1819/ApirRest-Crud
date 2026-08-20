package joao.Podutos.ApiProduct.controller;


import joao.Podutos.ApiProduct.model.Product;
import joao.Podutos.ApiProduct.repositori.ProductRepostory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {


    @Autowired
    ProductRepostory repostory;

    @GetMapping
    public ResponseEntity getAll(){
        List<Product> listproducts = repostory.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(listproducts);
    }

}
