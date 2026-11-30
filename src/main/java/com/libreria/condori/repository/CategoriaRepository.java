package com.libreria.condori.repository;

import com.libreria.condori.dto.CategoriaResponse;
import com.libreria.condori.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByActivoTrueOrderByNombreAsc();
}
