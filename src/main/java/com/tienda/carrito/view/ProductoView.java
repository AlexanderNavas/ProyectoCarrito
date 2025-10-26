package com.tienda.carrito.view;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoView {
    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
}
