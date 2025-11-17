package com.scadiva.simpleWebApp.service;

import com.scadiva.simpleWebApp.model.Product;
import com.scadiva.simpleWebApp.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Getter
@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    int index = 0;
//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101, "Iphone", 50000),
//            new Product(102, "Canon", 500000),
//            new Product(103, "JBL Speaker", 70000),
//            new Product(104,"Flash Drive USB Gen 3.2",  70000)
//    ));

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
//        return products.stream()
//                .filter(p -> p.getProdId() == prodId)
//                .findFirst()
//                .orElse(new Product(100, "No Item", 0)
//                );
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
//        products.add(prod);
        repo.save(prod);
    }

    public void updateProduct(Product prod) {

//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProdId() == prod.getProdId()) {
//                index = i;
//            }
//        }
//        products.set(index, prod);
        repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        //int index = 0;
//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProdId() == getProductById(prodId).getProdId()) {
//                index = i;
//            }
//        }
//        products.remove(index);
        repo.deleteById(prodId);
    }
}
