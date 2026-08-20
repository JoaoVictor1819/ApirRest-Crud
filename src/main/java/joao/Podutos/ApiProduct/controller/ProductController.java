package joao.Podutos.ApiProduct.controller;


import joao.Podutos.ApiProduct.dto.ProductDto;
import joao.Podutos.ApiProduct.model.Product;
import joao.Podutos.ApiProduct.repositori.ProductRepostory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable(value = "id") Long id){
        Optional product = repostory.findById(id);
        if (product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        return ResponseEntity.status(HttpStatus.FOUND).body(product);
    }

    @PostMapping
    public ResponseEntity save(@RequestBody ProductDto dto){
        var product = new Product();
        BeanUtils.copyProperties(dto, product);
        return ResponseEntity.status(HttpStatus.CREATED).body(repostory.save(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable(value = "id") Long id){
        Optional<Product> product = repostory.findById(id);
        if (product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        repostory.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable(value = "id") Long id, @RequestBody ProductDto dto){
        Optional<Product> product = repostory.findById(id);
        if (product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        var productToUpadate = product.get();
        BeanUtils.copyProperties(dto, productToUpadate);
        return ResponseEntity.status(HttpStatus.OK).body(repostory.save(productToUpadate));
    }
}
