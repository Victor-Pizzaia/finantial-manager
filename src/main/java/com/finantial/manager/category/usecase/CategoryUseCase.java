package com.finantial.manager.category.usecase;

import com.finantial.manager.category.domain.CategoryRequestDTO;
import com.finantial.manager.category.domain.CategoryResponseDTO;

import java.util.List;
import java.util.UUID;

public interface CategoryUseCase {
    void registerCategory(final CategoryRequestDTO dessertRequestDTO);
    List<CategoryResponseDTO> findAllCategories();
    void updateCategory(final UUID categoryId, final CategoryRequestDTO categoryRequestDTO);
    void deleteCategory(final UUID categoryId);
}
