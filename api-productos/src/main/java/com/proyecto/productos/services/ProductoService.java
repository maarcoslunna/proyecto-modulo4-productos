package com.proyecto.productos.services;

import com.proyecto.productos.exceptions.HttpException;
import com.proyecto.productos.models.Producto;
import com.proyecto.productos.repositories.ProductoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository
                .findById(id)
                .orElseThrow(
                        () ->
                                new HttpException(
                                        HttpStatus.NOT_FOUND,
                                        "No se encontró el producto con id " + id));
    }

    public Producto crear(Producto producto) {
        producto.setId(null);
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datosActualizados) {
        Producto existente = buscarPorId(id);
        existente.setNombre(datosActualizados.getNombre());
        existente.setPrecio(datosActualizados.getPrecio());
        existente.setCantidad(datosActualizados.getCantidad());
        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = buscarPorId(id);
        productoRepository.delete(existente);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> listarBajoStock(int limite) {
        return productoRepository.findByCantidadLessThanEqual(limite);
    }
}
