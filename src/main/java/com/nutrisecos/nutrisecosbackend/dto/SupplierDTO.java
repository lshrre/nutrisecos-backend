package com.nutrisecos.nutrisecosbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDTO {

    private Long idSupplier;

    @NotBlank(message = "El nombre del proveedor es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String name;

    @Size(max = 100, message = "El contacto no puede exceder 100 caracteres")
    private String contact;

    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    private String phone;

    private Boolean status;
}