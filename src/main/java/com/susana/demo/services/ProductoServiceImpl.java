package com.susana.demo.services;

import com.susana.demo.dto.ProductoRequest;
import com.susana.demo.dto.ProductoResponse;
import com.susana.demo.entities.Producto;
import com.susana.demo.enums.Categoria;
import com.susana.demo.exceptions.RecursoNoEncontradoException;
import com.susana.demo.mappers.ProductoMapper;
import com.susana.demo.repositories.ProductoRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class ProductoServiceImpl implements ProductoService {


    private final ProductoRepository productoRepository;

    private final ProductoMapper productoMapper;



    @Override
    @Transactional (readOnly = true)
    public List<ProductoResponse> listar() {
        log.info("Listando todos los productos");
        return productoRepository.findAll().stream()
                .map(productoMapper::entidadARespuesta).toList();
    }

    @Override
    @Transactional (readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        return productoMapper.entidadARespuesta(obtenerProducto0Exception(id));
    }

    @Override
    public ProductoResponse registrar(ProductoRequest request) {
        log.info("Registrando nuevo producto...");

        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion(request.categoria());
        Producto producto =productoMapper.requestAEntidad(request,categoria);
        productoRepository.save(producto);

        log.info("Nuevo producto {} registrado", producto.getNombre());
        return productoMapper.entidadARespuesta(producto);


    }

    @Override
    public ProductoResponse actualizar(ProductoRequest request, Long id) {
        Producto producto = obtenerProducto0Exception(id);
        log.info("Actualizando producto con id: {} ", id);

        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion(request.categoria());

        producto.actualizar(
                request.nombre(),
                categoria,
                request.precio(),
                request.cantidad()
        );

        log.info("Producto {} actualizando correctamente ", producto.getNombre());
        return productoMapper.entidadARespuesta(producto);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = obtenerProducto0Exception(id);
        log.info("Eliminando producto con id: {} ", id);
        productoRepository.delete(producto);
        log.info("Producto con id {} eliminado", id);

    }

    private Producto obtenerProducto0Exception(Long id){
        log.info("Buscando producto por id:  {}", id );
        return productoRepository.findById(id).orElseThrow(()->
                new RecursoNoEncontradoException("Producto no encontrado con id: " + id));


    }
}
