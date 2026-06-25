package com.quanta.mrp.infrastructure.adapter.out.db;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("PRODUCT")
public record ProductEntity(@Id Long id, String name) {}
