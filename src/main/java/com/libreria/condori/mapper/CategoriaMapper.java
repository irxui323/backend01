package com.libreria.condori.mapper;

import com.libreria.condori.dto.CategoriaResponse;
import com.libreria.condori.entity.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {
    public CategoriaResponse toResponse(Categoria categoria) {
        return new CategoriaResponse(categoria.getId(), categoria.getNombre(), categoria.getActivo());
    }
}
