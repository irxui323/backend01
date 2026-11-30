package com.libreria.condori.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class ProductoRequest {
    @NotBlank(message = "El codigo del producto es obligatorio")
    @Size(
            min = 3,
            max = 20,
            message = "El codigo del producto debe ser entre 3 y 20 caracteres"
    )
    private String codigo;
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(
            min = 3,
            max = 150,
            message = "El nombre del producto debe ser entre 3 y 150 caracteres"
    )
    private String nombre;
    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(
            value = "0.01",
            message = "El precio debe ser mayor que cero"
    )
    private BigDecimal precio;
    @NotNull(message = "El stock es obligatorio")
    @Min(
            value = 0,
            message = "El stock no puede ser negativo"
    )
    private Long stock;
    @NotNull(message = "El estado es obligatorio")
    private Boolean activo;

    @NotNull(message = "La categoria es obligatoria")
    @Positive(message = "El ID de categoria debe ser positivo")
    private Long categoriaId;

    public void setCodigo(String codigo) {
        if (codigo != null) {
            codigo = codigo.trim();
        }
        this.codigo = codigo;
    }
    public void setNombre(String nombre) {
        if (nombre != null) {
            nombre = nombre.trim();
        }
        this.nombre = nombre;
    }
}
