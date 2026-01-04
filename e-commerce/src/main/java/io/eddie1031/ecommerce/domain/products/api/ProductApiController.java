package io.dnlwjtud.ecommerce.domain.products.api;

import io.dnlwjtud.base.model.web.BaseResponse;
import io.dnlwjtud.base.model.web.PageResponse;
import io.dnlwjtud.ecommerce.domain.products.mapper.ProductMapper;
import io.dnlwjtud.ecommerce.domain.products.model.dto.ProductDescription;
import io.dnlwjtud.ecommerce.domain.products.model.dto.ProductSuggestionRequest;
import io.dnlwjtud.ecommerce.domain.products.model.dto.UpsertProductRequest;
import io.dnlwjtud.ecommerce.domain.products.model.entity.Product;
import io.dnlwjtud.ecommerce.domain.products.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductApiController {

    private final ProductService productService;

    @GetMapping("/suggestions")
    public BaseResponse<List<String>> fetchSuggestions(
            ProductSuggestionRequest request
    ) {

        log.info("request = {}", request);

        List<String> suggestions = productService.getSuggestions(
                request.prefix(),
                request.limit()
        );

        return new BaseResponse<>(
                suggestions,
                "성공적으로 불러왔습니다."
        );
    }

    @GetMapping
    public PageResponse<List<ProductDescription>> getProducts(
            @PageableDefault Pageable pageable
    ) {
        Page<Product> result = productService.getProducts(pageable);
        return new PageResponse<>(
                pageable.getPageNumber(),
                result.getTotalPages(),
                pageable.getPageSize(),
                result.hasNext(),
                result.map(ProductMapper::toDescription)
                        .toList()
        );
    }

    @GetMapping("/{code}")
    public BaseResponse<ProductDescription> getDescription(
            @PathVariable String code
    ) {
        Product product = productService.getByCode(code);
        return new BaseResponse<>(
                ProductMapper.toDescription(product),
                "상품을 성공적으로 조회하였습니다."
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<ProductDescription> create(
            @RequestBody @Valid UpsertProductRequest request,
            @RequestHeader("X-CODE") String accountCode

    ) {
        Product saved = productService.save(accountCode, request);
        return new BaseResponse<>(
                ProductMapper.toDescription(saved),
                "상품을 성공적으로 등록하였습니다."
        );
    }

    @PatchMapping("/{code}")
    public BaseResponse<ProductDescription> update(
            @PathVariable String code,
            @RequestBody @Valid UpsertProductRequest request,
            @RequestHeader("X-CODE") String accountCode
    ) {
        Product updated = productService.update(accountCode, code, request);
        return new BaseResponse<>(
                ProductMapper.toDescription(updated),
                "상품을 성공적으로 수정하였습니다."
        );
    }

    @DeleteMapping("/{code}")
    public BaseResponse<String> delete(
            @PathVariable String code,
            @RequestHeader("X-CODE") String accountCode
    ) {
        String deleted = productService.delete(accountCode, code);
        return new BaseResponse<>(
                deleted,
                "상품을 성공적으로 삭제하였습니다."
        );
    }

    @GetMapping("/search")
    public PageResponse<List<ProductDescription>> search(
            String q,
            Pageable pageable
    ) {
        Page<ProductDescription> result = productService.search(q, pageable);

        return new PageResponse<>(
                result.getNumber(),
                result.getTotalPages(),
                result.getSize(),
                result.hasNext(),
                result.getContent()
        );
    }


}
