package com.skynetix.ecartix.catalog.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "categories", uniqueConstraints = @UniqueConstraint(columnNames = "slug"))
public class Category extends BaseEntity {
    @Column(nullable = false, length = 120)
    private String name;
    @Column(nullable = false, length = 140)
    private String slug;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;
    private int sortOrder;

    protected Category() {
    }

    public Category(String name, String slug) {
        this.name = name;
        this.slug = slug;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public Category getParent() {
        return parent;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void update(String name, String slug) {
        this.name = name;
        this.slug = slug;
    }
}
