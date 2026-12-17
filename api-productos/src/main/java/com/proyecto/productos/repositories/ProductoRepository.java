package com.proyecto.productos.repositories;

import com.proyecto.productos.models.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByCantidadLessThanEqual(int cantidad);
}
