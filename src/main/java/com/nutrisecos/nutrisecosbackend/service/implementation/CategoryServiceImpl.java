package com.nutrisecos.nutrisecosbackend.service.implementation;

import com.nutrisecos.nutrisecosbackend.model.Category;
import com.nutrisecos.nutrisecosbackend.repository.CategoryRepository;
import com.nutrisecos.nutrisecosbackend.service.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl extends GenericServiceImpl<Category, Long> implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    protected JpaRepository<Category, Long> getRepo() {
        return categoryRepository;
    }
}