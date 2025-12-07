package com.example.EcomerceUribe.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "total_amount", nullable = false)
    private Integer montoTotal;

    @Column(name = "creation_date", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "delivery_date")
    private LocalDate fechaEntrega;

    @Column(name = "shipping_cost", nullable = false)
    private Integer costoEnvio;

    @ManyToOne(optional = false)
    @JoinColumn(name = "fk_cliente", referencedColumnName = "id")
    @JsonBackReference(value = "relacioncliente-pedido")
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "relacionpedidoproducto")
    private List<Producto> productos = new ArrayList<>();

}
