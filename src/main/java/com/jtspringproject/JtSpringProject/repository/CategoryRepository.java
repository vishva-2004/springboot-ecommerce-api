package com.jtspringproject.JtSpringProject.repository;

import com.jtspringproject.JtSpringProject.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
}
