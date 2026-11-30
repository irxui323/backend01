package com.libreria.condori.service.impl;

import com.libreria.condori.dto.CategoriaResponse;
import com.libreria.condori.mapper.CategoriaMapper;
import com.libreria.condori.repository.CategoriaRepository;
import com.libreria.condori.service.service.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategeriaServiceImpl implements CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategeriaServiceImpl(CategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
        this.categoriaMapper = categoriaMapper;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaResponse> listarActivas() {
        return categoriaRepository.findByActivoTrueOrderByNombreAsc().stream()
                .map(categoriaMapper::toResponse).toList();
    }
}
