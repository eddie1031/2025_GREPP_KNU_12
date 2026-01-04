package io.dnlwjtud.ecommerce.domain.products.service;

import io.dnlwjtud.ecommerce.domain.products.mapper.ProductMapper;
import io.dnlwjtud.ecommerce.domain.products.model.dto.ProductDescription;
import io.dnlwjtud.ecommerce.domain.products.model.dto.UpsertProductRequest;
import io.dnlwjtud.ecommerce.domain.products.model.entity.Product;
import io.dnlwjtud.ecommerce.domain.products.model.entity.ProductDocumentEntity;
import io.dnlwjtud.ecommerce.domain.products.repository.ProductElasticRepository;
import io.dnlwjtud.ecommerce.domain.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.SearchPage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductElasticRepository elasticRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public Product save(String accountCode, UpsertProductRequest request) {

        Product product = Product.builder()
                .accountCode(accountCode)
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .build();

        ProductDocumentEntity document = ProductMapper.toDocument(product);
        elasticRepository.save(document);

        return productRepository.save(product);

    }

    @Override
    @Transactional(readOnly = true)
    public Product getByCode(String code) {
        return productRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("해당 상품은 존재하지 않습니다."));
    }

    @Override
    @Transactional
    public Product update(String accountCode, String productCode, UpsertProductRequest request) {

        Product findProduct = productRepository.findOwnerProductByCode(productCode, accountCode)
                .orElseThrow(() -> new IllegalStateException("해당 상품은 존재하지 않습니다"));


        findProduct.update(request.name(), request.description(), request.price());

        return findProduct;

    }

    @Override
    @Transactional
    public String delete(String accountCode, String productCode) {

        Product targetProduct = productRepository.findOwnerProductByCode(productCode, accountCode)
                .orElseThrow(() -> new IllegalStateException("해당 상품은 존재하지 않습니다"));

        targetProduct.delete();

        return targetProduct.getCode();
    }

    @Override
    public Page<Product> getProducts(Pageable pageable) {
        return productRepository.findProducts(pageable);
    }

    @Override
    public List<String> getSuggestions(String prefix, Integer limit) {
        SearchHits<ProductDocumentEntity> searchHits = elasticRepository.autoComplete(prefix);

        log.info("searchHits.getTotalHits() = {}", searchHits.getTotalHits());

        searchHits.forEach(hit -> log.info("hit : {}", hit.getContent()));

        return searchHits.stream()
                .map(SearchHit::getContent)
                .map(ProductDocumentEntity::getName)
                .distinct()
                .toList();
    }

    @Override
    public Page<ProductDescription> search(String query, Pageable pageable) {

        SearchPage<ProductDocumentEntity> searchPage = elasticRepository.search(query, pageable);

        log.info("Total hits: {}, Total pages: {}",
                searchPage.getTotalElements(),
                searchPage.getTotalPages());

        List<ProductDescription> productDescriptions = searchPage.getSearchHits()
                .stream()
                .map(SearchHit::getContent)
                .map(ProductMapper::toDescription)
                .toList();

        return new PageImpl<>(productDescriptions, pageable, searchPage.getTotalElements());

    }


}