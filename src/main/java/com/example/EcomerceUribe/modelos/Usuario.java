package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.EstadosUsuario;
import com.example.EcomerceUribe.ayudas.TipoDocumento;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name="names",nullable = false, unique = false, length = 50)
    private String nombres;
    @Column(name="email",nullable = false, unique = true, length = 50)
    private String correo;
    @Column(name="password",nullable = false, unique = false, length = 10)
    private String contraseña;
    @Enumerated(EnumType.STRING)
    @Column(name="status",nullable = false, unique = false)
    private EstadosUsuario estado;
    @Column(name="dateOfBirth",nullable = true, unique = false)
    private LocalDate fechaNacimiento;
    @Enumerated(EnumType.STRING)
    @Column(name="idType",nullable = false, unique = false)
    private TipoDocumento tipoDocumento;
    @Column(name="document",nullable = false, unique = true, length = 12)
    private String documento;

    //Creando una relacion de 1 a 1 con Empleado
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "relacionempleadousuario")
    private Empleado empleado;

}
