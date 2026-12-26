package com.example.product.service;

import com.example.product.dto.ProductDTO;
import jakarta.transaction.Transactional;
import com.example.product.model.Product;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.product.repo.ProductRepo;

import java.util.List;

@Service
@Transactional
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<ProductDTO> getAllProducts(){
        List<Product> productList = productRepo.findAll();
        return modelMapper.map(productList, new TypeToken<List<ProductDTO>>(){}.getType());
    }

    public ProductDTO saveProduct(ProductDTO productDTO){
        productRepo.save(modelMapper.map(productDTO, Product.class));
        return productDTO;
    }

    public ProductDTO updateProduct(ProductDTO productDTO){
        productRepo.save(modelMapper.map(productDTO, Product.class));
        return productDTO;
    }

    public ProductDTO getProductById(Integer productId){
        Product product = productRepo.getProductById(productId);
        return modelMapper.map(product, ProductDTO.class);
    }

    public String deleteProduct(Integer productId){
        productRepo.deleteByProductId(productId);
        return "Product deleted";
    }
}
