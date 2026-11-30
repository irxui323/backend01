package com.libreria.condori.mapper;

import com.libreria.condori.dto.ProductoRequest;
import com.libreria.condori.dto.ProductoResponse;
import com.libreria.condori.entity.Categoria;
import com.libreria.condori.entity.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {
    public void copiar(ProductoRequest request, Producto producto, Categoria categoria) {
        producto.setCodigo(request.getCodigo());
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setCategoria(categoria);
        producto.setActivo(request.getActivo());
    }
    public ProductoResponse toResponse(Producto p){
        return new ProductoResponse(p.getId(), p.getCodigo(), p.getNombre(), p.getPrecio(), p.getStock(), p.getActivo(), p.getCategoria().getId(), p.getCategoria().getNombre());
    }
}
