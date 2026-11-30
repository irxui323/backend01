package com.libreria.condori.controller;

import com.libreria.condori.dto.ProductoRequest;
import com.libreria.condori.dto.ProductoResponse;
import com.libreria.condori.entity.Producto;
import com.libreria.condori.service.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {
    private final ProductoService productoService;
    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    @GetMapping
    public List<ProductoResponse> listar(@RequestParam(name = "categoriaId", required = false) Long categorioId){
        return productoService.listar(categorioId);
    }

    @GetMapping("/stock-bajo")
    public List<ProductoResponse> stockBajo(@RequestParam(defaultValue = "10") int minimo){
        return productoService.stockBajo(minimo);
    }
    @GetMapping("/{id}")
    public ProductoResponse obtener(@PathVariable Long id){
        return productoService.obtener(id);
    }
    @PostMapping
    public ResponseEntity<ProductoResponse> registrar(@Valid @RequestBody ProductoRequest request){
        ProductoResponse creado = productoService.registrar(request);
        return ResponseEntity.created(URI.create("/api/v1/productos/"+creado.getId())).body(creado);
    }
    @PutMapping("/{id}")
    public ProductoResponse editar(@PathVariable Long id, @Valid @RequestBody ProductoRequest request){
        return productoService.editar(id, request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> darDeBaja(@PathVariable Long id){
        productoService.darDeBaja(id);
        return ResponseEntity.noContent().build();
    }
}
