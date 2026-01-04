package io.dnlwjtud.ecommerce.domain.products.service;

import io.dnlwjtud.ecommerce.domain.products.model.dto.ProductDescription;
import io.dnlwjtud.ecommerce.domain.products.model.dto.UpsertProductRequest;
import io.dnlwjtud.ecommerce.domain.products.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    Product save(String accountCode, UpsertProductRequest request);
    Product getByCode(String code);


    Product update(String accountCode, String productCode, UpsertProductRequest request);

    String delete(String accountCode, String productCode);

    Page<Product> getProducts(Pageable pageable);

    List<String> getSuggestions(String prefix, Integer limit);

    Page<ProductDescription> search(String query, Pageable pageable);

}