package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.CategoriaProducto;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, length = 120)
    private String nombre;

    @Column(name = "photo", length = 255)
    private String fotografia;

    @Column(name = "description", length = 500)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private CategoriaProducto categoria;

    @Column(name = "unit_price", nullable = false)
    private Integer precioUnitario;

    @Column(name = "brand", nullable = false, length = 80)
    private String marca;

    @Column(name = "has_discount", nullable = false)
    private boolean aplicaDescuento;

    @ManyToOne(optional = false)
    @JoinColumn(name = "fk_pedido", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpedidoproducto")
    private Pedido pedido;

}
