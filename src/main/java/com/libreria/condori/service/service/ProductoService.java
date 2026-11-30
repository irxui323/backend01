package com.libreria.condori.service.service;

import com.libreria.condori.dto.ProductoRequest;
import com.libreria.condori.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {
    List<ProductoResponse> listar(Long categoriaId);
    List<ProductoResponse> stockBajo(int minimo);
    ProductoResponse obtener(Long id);
    ProductoResponse registrar(ProductoRequest request);
    ProductoResponse editar(Long id, ProductoRequest request);
    void darDeBaja(Long id);

}
