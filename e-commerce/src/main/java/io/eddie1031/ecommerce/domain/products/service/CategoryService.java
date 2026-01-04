package io.dnlwjtud.ecommerce.domain.products.service;

import io.dnlwjtud.ecommerce.domain.products.model.dto.CategoryLevel;
import io.dnlwjtud.ecommerce.domain.products.model.entity.Category;

import java.util.List;

public interface CategoryService {

    List<Category> findLargeCategories();

    List<Category> findMiddleCategories(String largeCode);

    Category create(String code, String name, CategoryLevel level, String parentCode);

    Category getByCode(String code);
    Category updateName(String code, String name);

    void delete(String code);

}
