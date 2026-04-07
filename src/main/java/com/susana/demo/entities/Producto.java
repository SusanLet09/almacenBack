package com.susana.demo.entities;
import com.susana.demo.enums.Categoria;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table (name = "PRODUCTOS")

public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_PRODUCTO")
    private long id;

    @Column(name = "NOMBRE", nullable = false,length = 30)
    private String nombre;

    @Column(name = "CATEGORIA", nullable = false)
    @Enumerated(EnumType.STRING)
    private Categoria categoria;


    @Column(name = "PRECIO", nullable = false)
    private BigDecimal precio;


    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad;

    public void actualizar(String nombre, Categoria categoria,
                           BigDecimal precio, Integer cantidad){

        this.nombre =nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public void descontarCantidad(int cantidad){
        if(this.cantidad< cantidad)
            throw new IllegalStateException("Cantidad insuficiente para el producto:"+ this.nombre);
        this.cantidad -= cantidad;
    }

    public void aumentarCantidad(int cantidad){
        if(cantidad < 0 )
            throw new IllegalStateException("La cantidad debe ser positiva");
        this.cantidad += cantidad;
    }


}
