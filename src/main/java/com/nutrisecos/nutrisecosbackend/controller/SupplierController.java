package com.nutrisecos.nutrisecosbackend.controller;

import com.nutrisecos.nutrisecosbackend.dto.SupplierDTO;
import com.nutrisecos.nutrisecosbackend.model.Supplier;
import com.nutrisecos.nutrisecosbackend.service.ISupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final ISupplierService supplierService;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<SupplierDTO>> findAll() {
        List<SupplierDTO> list = supplierService.findAll()
                .stream()
                .map(s -> modelMapper.map(s, SupplierDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDTO> findById(@PathVariable Long id) {
        return supplierService.findById(id)
                .map(s -> modelMapper.map(s, SupplierDTO.class))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody SupplierDTO dto) {
        Supplier obj = supplierService.save(modelMapper.map(dto, Supplier.class));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getIdSupplier()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierDTO> update(@PathVariable Long id, @Valid @RequestBody SupplierDTO dto) {
        Supplier obj = supplierService.update(id, modelMapper.map(dto, Supplier.class));
        return ResponseEntity.ok(modelMapper.map(obj, SupplierDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        supplierService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}