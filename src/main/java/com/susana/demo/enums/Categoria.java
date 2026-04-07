package com.susana.demo.enums;

import com.susana.demo.exceptions.RecursoNoEncontradoException;
import com.susana.demo.utils.StringCustomUtils;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor

public enum Categoria {
    ALIMENTO ("Alimento"),
    HIGIENE ( "Higiene"),
    JUGUETE ( "Juguete"),
    ELECTRONICA ( "Electronica"),
    ROPA ( "Ropa"),
    ACCESORIO ( "Accesorio"),
    FARMACIA ( "Farmacia");

    private final String descripcion;

    public static Categoria obtenerCategoriaPorDescripcion(String descripcion){
        String descripcionNormalizada= StringCustomUtils.quitarAcentos(descripcion);
        for (Categoria categoria : values()) {
            if (StringCustomUtils.quitarAcentos(categoria.descripcion).equalsIgnoreCase(descripcionNormalizada.trim()))
                return categoria;

        }
        throw new RecursoNoEncontradoException("No exista una categoria con la descripcion:" + descripcion);
    }

}
