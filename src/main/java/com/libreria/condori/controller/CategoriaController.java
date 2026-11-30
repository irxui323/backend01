package com.libreria.condori.controller;

import com.libreria.condori.dto.CategoriaResponse;
import com.libreria.condori.entity.Categoria;
import com.libreria.condori.service.service.CategoriaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }
    @GetMapping
    public List<CategoriaResponse> listar(){
        return categoriaService.listarActivas();
    }
}
