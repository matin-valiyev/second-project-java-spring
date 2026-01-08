package pl.edu.vistula.second_project_java_spring.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.second_project_java_spring.product.api.request.ProductRequest;
import pl.edu.vistula.second_project_java_spring.product.api.request.UpdateProductRequest;
import pl.edu.vistula.second_project_java_spring.product.api.response.ProductResponse;
import pl.edu.vistula.second_project_java_spring.product.domain.Product;
import pl.edu.vistula.second_project_java_spring.product.repository.ProductRepo;
import pl.edu.vistula.second_project_java_spring.product.support.ProductMapper;
import pl.edu.vistula.second_project_java_spring.product.support.ProductExceptionSupplier;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepo productRepo;
    private final ProductMapper productMapper;

    public ProductService(ProductRepo productRepo, ProductMapper productMapper) {
        this.productRepo = productRepo;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest productRequest) {
        Product product = productRepo.save(productMapper.toProduct(productRequest));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse find(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFoundExceptionSupplier(id));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse update(Long id, UpdateProductRequest updateProductRequest) {
        Product product = productRepo.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFoundExceptionSupplier(id));
        productRepo.save(productMapper.toProduct(product, updateProductRequest));
        return productMapper.toProductResponse(product);
    }

    public List<ProductResponse> findAll() {
        return productRepo.findAll().stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFoundExceptionSupplier(id));
        productRepo.delete(product);
    }
}