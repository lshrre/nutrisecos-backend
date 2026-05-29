package com.nutrisecos.nutrisecosbackend.controller;

import com.nutrisecos.nutrisecosbackend.dto.CategoryDTO;
import com.nutrisecos.nutrisecosbackend.model.Category;
import com.nutrisecos.nutrisecosbackend.service.ICategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final ICategoryService categoryService;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<CategoryDTO>>> findAll() {
        List<EntityModel<CategoryDTO>> list = categoryService.findAll()
                .stream()
                .map(c -> {
                    CategoryDTO dto = modelMapper.map(c, CategoryDTO.class);
                    return EntityModel.of(dto,
                            WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(CategoryController.class)
                                    .findById(dto.getIdCategory())).withSelfRel(),
                            WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(CategoryController.class)
                                    .findAll()).withRel("categories"));
                })
                .toList();
        return ResponseEntity.ok(CollectionModel.of(list,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(CategoryController.class)
                        .findAll()).withSelfRel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> findById(@PathVariable Long id) {
        return categoryService.findById(id)
                .map(c -> modelMapper.map(c, CategoryDTO.class))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody CategoryDTO dto) {
        Category obj = categoryService.save(modelMapper.map(dto, Category.class));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getIdCategory()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO> update(@PathVariable Long id, @Valid @RequestBody CategoryDTO dto) {
        Category obj = categoryService.update(id, modelMapper.map(dto, Category.class));
        return ResponseEntity.ok(modelMapper.map(obj, CategoryDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}