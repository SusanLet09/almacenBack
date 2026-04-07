package com.susana.demo.utils;

import com.susana.demo.entities.Producto;
import com.susana.demo.enums.Categoria;
import com.susana.demo.repositories.ProductoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Slf4j
@Configuration

public class DatosIniciales {
    @Bean

    CommandLineRunner cargarDatosPrueba(
            ProductoRepository productoRepository
    ) {
        return args -> {
            if (productoRepository.count() == 0) {
                Producto prod1 = Producto.builder()
                        .nombre("Laptop Gamer")
                        .categoria(Categoria.ELECTRONICA)
                        .precio(BigDecimal.valueOf(1500))
                        .cantidad(10)
                        .build();

                Producto prod2 = Producto.builder()
                        .nombre("Mouse Inalambrico")
                        .categoria(Categoria.ELECTRONICA)
                        .precio(BigDecimal.valueOf(25))
                        .cantidad(50)
                        .build();

                Producto prod3 = Producto.builder()
                        .nombre("Camiseta deportiva ")
                        .categoria(Categoria.ROPA)
                        .precio(BigDecimal.valueOf(25))
                        .cantidad(50)
                        .build();

                productoRepository.save(prod1);
                productoRepository.save(prod2);
                productoRepository.save(prod3);

                log.info("Se cargaron productos de prueba");


            }

        };
    }
}