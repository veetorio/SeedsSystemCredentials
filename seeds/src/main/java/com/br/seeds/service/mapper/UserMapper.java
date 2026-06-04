package com.br.seeds.service.mapper;

import org.mapstruct.Mapper;

import com.br.seeds.dto.UsuarioRequest;
import com.br.seeds.dto.UsuarioResponse;
import com.br.seeds.model.Usuario;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Usuario toUsuario(UsuarioRequest request);
    UsuarioResponse toUsuarioResponse(Usuario usuario);
    UsuarioResponse toUsuarioResponse(UsuarioRequest request);
}
