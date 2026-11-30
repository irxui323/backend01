package com.libreria.condori.repository;

import com.libreria.condori.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsByCodigo(String codigo);
    boolean existsByCodigoAndIdNot(String codigo, Long id);
    List<Producto> findByCategoriaIdOrderByIdAsc(Long categoriaId);
    List<Producto> findByActivoTrueAndStockLessThanOrderByStockAscIdAsc(Long minimo);
}
