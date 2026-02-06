package org.example;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Producto {
    private int codigo;
    private String descripcion;
    private double precio;
}
