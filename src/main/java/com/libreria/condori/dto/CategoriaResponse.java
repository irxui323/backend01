package com.libreria.condori.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class CategoriaResponse {
    private Long id;
    private String nombre;
    private Boolean activo;
}
