package com.susana.demo.repositories;

import com.susana.demo.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ProductoRepository extends JpaRepository <Producto, Long> {
}
