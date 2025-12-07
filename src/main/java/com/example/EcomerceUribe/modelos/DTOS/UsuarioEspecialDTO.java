package com.example.EcomerceUribe.modelos.DTOS;

import com.example.EcomerceUribe.ayudas.EstadosUsuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEspecialDTO {

    private String nombres;
    private String correo;
    private EstadosUsuario estado;
    private LocalDate fechaNacimiento;
    private String documento;
    private String contraseña;

}
