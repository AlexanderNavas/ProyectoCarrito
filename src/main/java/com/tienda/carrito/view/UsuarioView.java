package com.tienda.carrito.view;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioView {
    private Long id;
    private String nombre;
    private String email;
    private String rol;
}
