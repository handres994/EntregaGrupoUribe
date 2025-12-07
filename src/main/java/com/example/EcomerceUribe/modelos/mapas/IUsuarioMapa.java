package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.UsuarioEspecialDTO;
import com.example.EcomerceUribe.modelos.DTOS.UsuarioGenericoDTO;
import com.example.EcomerceUribe.modelos.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IUsuarioMapa {

    //Se construyen 2 funciones por mapa

    //1. que transforme 1 modelo en 1 DTO


    UsuarioGenericoDTO convertir_usuario_a_usuariogenericodto(Usuario usuario);

    //2. que transforme una list<modelo> en una list<dto>
    List<UsuarioGenericoDTO> convertir_lista_a_listadtogenerico(List<Usuario> lista);


    //3.

    UsuarioEspecialDTO convertir_usuario_a_usuarioespecialdto(Usuario usuario);


    //4. que transforme una list<modelo> en una list<dto>
    List<UsuarioEspecialDTO> convertir_lista_a_listadtoespecial(List<Usuario> lista);
}
