package io.dnlwjtud.ecommerce.domain.products.model.entity;

import io.dnlwjtud.base.model.persistence.BaseEntity;
import io.dnlwjtud.ecommerce.domain.products.model.dto.CategoryLevel;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Category extends BaseEntity {

    @Setter
    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoryLevel level;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;


    public Category(String name, CategoryLevel level, Category parent) {
        this.name = name;
        this.level = level;
        this.parent = parent;
    }

}
