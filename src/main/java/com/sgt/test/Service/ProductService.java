package com.sgt.test.Service;

import com.sgt.test.Model.Product;
import com.sgt.test.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {

        @Autowired
        private ProductRepository productrepository;

        public List<Product> getProducts() {
                return productrepository.getProducts();
        }

        public List<Map<String,Object>> getfoo(int population){
                return productrepository.getfoo(population);
        }

        public List<Map<String, Object>> getCountry() {
                return productrepository.getCountry();
        }

        public List<Map<String, Object>> gethello() {
                return productrepository.gethello();
        }

        public List<Map<String,Object>> getbysearch(String key){
                return productrepository.getbysearch(key);
        }
}

