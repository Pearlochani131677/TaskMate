package com.sgt.test.Controller;

import com.sgt.test.Model.Product;
import com.sgt.test.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductController {
    @Autowired
    ProductService productservice;
    @GetMapping("/product")
    public List<Product> getProducts(){
        return productservice.getProducts();
    }
    @GetMapping("/countries")
    public List<Map<String,Object>> getcountry(){
        return productservice.getCountry();
    }

    @GetMapping("foo/{population}")
    public List<Map<String,Object>> getfoo(@PathVariable("population") int population){
        return productservice.getfoo(population);
    }

    @CrossOrigin(origins="http://127.0.0.1:5500/")
    @GetMapping("/fetch")
    public List<Map<String, Object>> gethello(){
        return productservice.gethello();
    }

    @CrossOrigin(origins="http://127.0.0.1:5500/")
    @GetMapping("/search/{key}")
    public List<Map<String,Object>> getbysearch(@PathVariable("key") String key){
        return productservice.getbysearch(key);
    }
}
