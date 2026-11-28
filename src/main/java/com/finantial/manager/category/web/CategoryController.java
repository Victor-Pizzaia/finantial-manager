package com.finantial.manager.category.web;

import com.finantial.manager.category.domain.CategoryRequestDTO;
import com.finantial.manager.category.domain.CategoryResponseDTO;
import com.finantial.manager.category.usecase.CategoryUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryUseCase categoryUseCase;

    @PostMapping
    public ResponseEntity<Void> registerCategory(@Validated @RequestBody final CategoryRequestDTO categoryRequestDTO) {
        log.info("[Category][Register] request received, {}", categoryRequestDTO);
        categoryUseCase.registerCategory(categoryRequestDTO);
        log.info("{} was registered with successfully", categoryRequestDTO.name());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> findAllCategories() {
        log.info("[Category][List] request received");
        return ResponseEntity.ok(categoryUseCase.findAllCategories());
    }

    @PatchMapping("/{categoryId}")
    public ResponseEntity<Void> updateCategory(@PathVariable final UUID categoryId,
                                               @Validated @RequestBody final CategoryRequestDTO categoryRequestDTO) {
        log.info("[Category][Update] request received, {}", categoryId);
        categoryUseCase.updateCategory(categoryId, categoryRequestDTO);
        log.info("{} was updated with successfully", categoryId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable final UUID categoryId) {
        log.info("[Category][Delete] request received, {}", categoryId);
        categoryUseCase.deleteCategory(categoryId);
        log.info("{} was deleted with successfully", categoryId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
