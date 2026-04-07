package com.susana.demo.mappers;

import com.susana.demo.dto.ProductoRequest;
import com.susana.demo.dto.ProductoResponse;
import com.susana.demo.entities.Producto;
import com.susana.demo.enums.Categoria;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto requestAEntidad(ProductoRequest request, Categoria categoria){
        if(request == null) return null;

        return Producto.builder()
                .nombre(request.nombre())
                .precio(request.precio())
                .categoria(categoria)
                .cantidad(request.cantidad())
                .build();

    }
    public ProductoResponse entidadARespuesta (Producto producto) {
        if (producto== null) return null;
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getCategoria().getDescripcion(),
                producto.getPrecio(),
                producto.getCantidad());
    }
}
