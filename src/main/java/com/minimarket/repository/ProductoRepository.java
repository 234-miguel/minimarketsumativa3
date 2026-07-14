package com.minimarket.repository;

import com.minimarket.entity.Producto;
import org.hibernate.mapping.Map;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.LinkedHashMap;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoriaId(Long categoriaId);

}
