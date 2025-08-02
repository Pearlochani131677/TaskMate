package com.sgt.test.Repository;
import com.sgt.test.Model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

//datasource -connection obect to the database(username,password,url,etc)
//datasouce banaya ioc ne
//jdbctemplate ko chahiye datasouce
//toh jdbctemplate bhi banaya ioc ne
//toh humne usse autowired kiya


//datasource banata hai jdbc template aur phir woh jdbctemplate query hit karta hai

@Repository
public class ProductRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;
    private List<Product> products = new ArrayList<>();
    public ProductRepository() {
        Product p1 = new Product("Bread", 10, "baked");
        Product p2 = new Product("Cheese", 20, "cream");
        Product p3 = new Product("Butter", 30, "butter");
        products.add(p1);
        products.add(p2);
        products.add(p3);
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Map<String,Object>> getCountry(){
        return jdbcTemplate.queryForList("Select * from countries");
    }

    public List<Map<String,Object>> getfoo(int population){
        return jdbcTemplate.queryForList("SELECT * FROM countries WHERE population = ?", population);
    }

    public List<Map<String, Object>> gethello() {
        return jdbcTemplate.queryForList("Select * from students");
    }

    public List<Map<String,Object>> getbysearch(String key){
        String updated="%"+key+"%";
        return jdbcTemplate.queryForList("Select * from students where first_name like ? or last_name like ?",updated,updated);
    }
}
