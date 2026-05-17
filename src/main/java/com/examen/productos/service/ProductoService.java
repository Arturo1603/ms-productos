package com.examen.productos.service;

import com.examen.productos.dto.ProductoRequest;
import com.examen.productos.dto.ProductoResponse;
import com.examen.productos.entity.Producto;
import com.examen.productos.exception.ProductoNotFoundException;
import com.examen.productos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoResponse crear(ProductoRequest request) {
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setEstado(request.getEstado() != null ? request.getEstado() : true);
        producto.setFechaCreacion(LocalDateTime.now());
        return toResponse(productoRepository.save(producto));
    }

    public List<ProductoResponse> listar() {
        return productoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProductoResponse buscarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return toResponse(producto);
    }

    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        if (request.getEstado() != null) producto.setEstado(request.getEstado());
        return toResponse(productoRepository.save(producto));
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        // Eliminación lógica: cambia estado a false
        producto.setEstado(false);
        productoRepository.save(producto);
    }

    private ProductoResponse toResponse(Producto p) {
        ProductoResponse response = new ProductoResponse();
        response.setId(p.getId());
        response.setNombre(p.getNombre());
        response.setDescripcion(p.getDescripcion());
        response.setPrecio(p.getPrecio());
        response.setStock(p.getStock());
        response.setEstado(p.getEstado());
        response.setFechaCreacion(p.getFechaCreacion());
        return response;
    }
}
