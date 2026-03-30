package com.example.demo_buoi6.service;

import com.example.demo_buoi6.model.Product;
import com.example.demo_buoi6.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public org.springframework.data.domain.Page<Product> searchAndPaginate(String keyword, Integer categoryId, String sort, int pageNo) {
        org.springframework.data.domain.Sort sorting = org.springframework.data.domain.Sort.unsorted();
        if ("asc".equalsIgnoreCase(sort)) {
            sorting = org.springframework.data.domain.Sort.by("price").ascending();
        } else if ("desc".equalsIgnoreCase(sort)) {
            sorting = org.springframework.data.domain.Sort.by("price").descending();
        }

        int pageSize = 5;
        org.springframework.data.domain.PageRequest pageable = org.springframework.data.domain.PageRequest.of(pageNo - 1, pageSize, sorting);

        if (keyword != null && keyword.trim().isEmpty()) {
            keyword = null;
        }

        return productRepository.searchProducts(keyword, categoryId, pageable);
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(null);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }
}
