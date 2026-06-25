package com.quanta.mrp.infrastructure.adapter.out.db;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("BOM_ITEM")
public record BomItemEntity(@Id Long id, Long productId, String material, Integer quantity) {}
