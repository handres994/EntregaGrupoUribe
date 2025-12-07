package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.Departamentos;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "address", nullable = false, length = 150)
    private String direccion;

    @Column(name = "rating")
    private Double calificacion;

    @Column(name = "payment_reference", nullable = false, length = 80)
    private String referenciaPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "department", nullable = false, length = 40)
    private Departamentos departamento;

    @Column(name = "city", nullable = false, length = 60)
    private String ciudad;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "relacioncliente-pedido")
    private List<Pedido> pedidos = new ArrayList<>();


}
