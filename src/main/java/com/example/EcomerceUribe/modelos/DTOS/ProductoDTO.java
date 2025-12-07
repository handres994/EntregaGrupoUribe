package com.example.EcomerceUribe.modelos.DTOS;

import com.example.EcomerceUribe.ayudas.CategoriaProducto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {

    private Integer id;
    private String nombre;
    private String fotografia;
    private String descripcion;
    private CategoriaProducto categoria;
    private Integer precioUnitario;
    private String marca;
    private boolean aplicaDescuento;
    private Integer pedidoId;

}
