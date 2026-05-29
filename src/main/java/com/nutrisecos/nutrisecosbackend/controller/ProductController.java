package com.nutrisecos.nutrisecosbackend.controller;

import com.nutrisecos.nutrisecosbackend.dto.ProductDTO;
import com.nutrisecos.nutrisecosbackend.model.Product;
import com.nutrisecos.nutrisecosbackend.model.Category;
import com.nutrisecos.nutrisecosbackend.model.Supplier;
import com.nutrisecos.nutrisecosbackend.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;   

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll() {
        List<ProductDTO> list = productService.findAll()
                .stream()
                .map(p -> convertToDto(p))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<ProductDTO>> findById(@PathVariable Long id) {
        return productService.findById(id)
                .map(p -> {
                    ProductDTO dto = convertToDto(p);
                    EntityModel<ProductDTO> model = EntityModel.of(dto,
                        linkTo(methodOn(ProductController.class).findById(id)).withSelfRel(),
                        linkTo(methodOn(ProductController.class).findAll()).withRel("all-products"),
                        linkTo(methodOn(ProductController.class).delete(id)).withRel("delete")
                    );
                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody ProductDTO dto) {
        Product obj = productService.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getIdProduct()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        Product obj = productService.update(id, convertToEntity(dto));
        return ResponseEntity.ok(convertToDto(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private ProductDTO convertToDto(Product product) {
        ProductDTO dto = modelMapper.map(product, ProductDTO.class);
        if (product.getCategory() != null) {
            dto.setIdCategory(product.getCategory().getIdCategory());
        }
        if (product.getSupplier() != null) {
            dto.setIdSupplier(product.getSupplier().getIdSupplier());
        }
        return dto;
    }

    private Product convertToEntity(ProductDTO dto) {
        Product product = modelMapper.map(dto, Product.class);
        Category category = new Category();
        category.setIdCategory(dto.getIdCategory());
        product.setCategory(category);
        Supplier supplier = new Supplier();
        supplier.setIdSupplier(dto.getIdSupplier());
        product.setSupplier(supplier);
        return product;
    }
}