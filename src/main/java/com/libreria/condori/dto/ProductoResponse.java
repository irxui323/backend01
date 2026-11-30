package com.libreria.condori.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class ProductoResponse {
    private Long id;
    private String codigo;
    private String nombre;
    private BigDecimal precio;
    private Long stock;
    private Boolean activo;
    private Long categoriaId;
    private String categoriaNombre;
}
