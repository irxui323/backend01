package com.libreria.condori.service.impl;

import com.libreria.condori.dto.ProductoRequest;
import com.libreria.condori.dto.ProductoResponse;
import com.libreria.condori.entity.Categoria;
import com.libreria.condori.entity.Producto;
import com.libreria.condori.exception.ParametroInvalidoException;
import com.libreria.condori.exception.RecursoNoEncontradoException;
import com.libreria.condori.exception.ReglaNegocioException;
import com.libreria.condori.mapper.CategoriaMapper;
import com.libreria.condori.mapper.ProductoMapper;
import com.libreria.condori.repository.CategoriaRepository;
import com.libreria.condori.repository.ProductoRepository;
import com.libreria.condori.service.service.ProductoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductoServiceImpl implements ProductoService {
    private static final Logger LOG = LoggerFactory.getLogger(ProductoServiceImpl.class);
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    public ProductoServiceImpl(CategoriaRepository categoriaRepository,  ProductoRepository productoRepository, ProductoMapper productoMapper) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }

    @Override
    public List<ProductoResponse> listar(Long categoriaId) {
        List<Producto> encontrados;
        if (categoriaId == null) {
            encontrados = productoRepository.findAll(Sort.by("id"));
        }else{
            encontrados = productoRepository.findByCategoriaIdOrderByIdAsc(categoriaId);
        }
        List<ProductoResponse> respuesta = new ArrayList<>();
        for (Producto producto : encontrados) {
            respuesta.add(productoMapper.toResponse(producto));
        }
        return respuesta;
    }

    @Override
    public List<ProductoResponse> stockBajo(int minimo) {
        if (minimo<1 || minimo>100){
            throw new ParametroInvalidoException("El minimo debe estar entre 1 y 100");
        }
        List<Producto> encontrados = productoRepository.findByActivoTrueAndStockLessThanOrderByStockAscIdAsc((long) minimo);
        List<ProductoResponse> respuesta = new ArrayList<>();
        for (Producto producto : encontrados) {
            respuesta.add(productoMapper.toResponse(producto));
        }
        return respuesta;
    }

    @Override
    public ProductoResponse obtener(Long id) {
        Producto producto = buscar(id);
        return productoMapper.toResponse(producto);
    }

    @Override
    @Transactional
    public ProductoResponse registrar(ProductoRequest request) {
        validarCodigo(request.getCodigo(), null);
        if (!request.getActivo()) {
            validarBaja(request.getNombre(), request.getStock());
        }
        Producto producto = new Producto();
        productoMapper.copiar(request, producto, categoriaActiva(request.getCategoriaId()));
        Producto guardado = productoRepository.saveAndFlush(producto);
        LOG.info("Producto registrado: id={}, codigo={}", guardado.getId(), guardado.getCodigo());
        return productoMapper.toResponse(guardado);
    }

    @Override
    @Transactional
    public ProductoResponse editar(Long id, ProductoRequest request) {
        Producto producto = buscar(id);
        validarCodigo(request.getCodigo(), id);
        if (!request.getActivo()) {
            validarBaja(request.getNombre(), request.getStock());
        }
        productoMapper.copiar(request, producto, categoriaActiva(request.getCategoriaId()));
        Producto guardado = productoRepository.saveAndFlush(producto);
        LOG.info("Producto editado: id={}, codigo={}", guardado.getId(), guardado.getCodigo());
        return productoMapper.toResponse(guardado);
    }

    @Override
    @Transactional
    public void darDeBaja(Long id) {
        Producto producto = buscar(id);
        validarBaja(producto.getNombre(), producto.getStock());
        producto.setActivo(false);
        productoRepository.saveAndFlush(producto);
    }

    private void validarBaja(String nombre, Long stock){
        if (stock>0 ) throw new ReglaNegocioException("No se puede dar de baja"+nombre+": aun tiene"+stock+"unidades");
    }

    private Producto buscar(Long id){
        return productoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto no en contrado con ID: "+ id));
    }
    private Categoria categoriaActiva(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria no encontrada con ID: "+ id));
        if (!categoria.getActivo()) throw new ReglaNegocioException("La categoria debe estar activa");
        return categoria;
    }
    private void validarCodigo(String codigo, Long id){
        boolean existe;
        if (id == null){
            existe = productoRepository.existsByCodigo(codigo);
        } else{
            existe = productoRepository.existsByCodigoAndIdNot(codigo, id);
        }
        if (existe){
            throw new ReglaNegocioException("Ya existe un producto con el codigo" + codigo);
        }
    }
}
