package com.javanauta.bffagendadortarefas.business;


import com.javanauta.bffagendadortarefas.business.dto.EnderecoDTO;
import com.javanauta.bffagendadortarefas.business.dto.TelefoneDTO;
import com.javanauta.bffagendadortarefas.business.dto.UsuarioDTO;
import com.javanauta.bffagendadortarefas.infrastructure.client.UsuarioClient;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {

        return client.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(UsuarioDTO usuarioDTO) {

        return client.login(usuarioDTO);
    }

    public UsuarioDTO buscaUsuarioPorEmail(String email, String token) {

        return client.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token){
        client.deleteUsuarioPorEmail(email, token);
    }

    public UsuarioDTO atualizaDadosUsuario(String token, UsuarioDTO dto){
        return client.atualizaDadosUsuario(token, dto);

    }
    public EnderecoDTO atualizaEndereco(Long idEndereco, EnderecoDTO dto, String token){
        return client.atualizaEndereco(dto, idEndereco, token);
    }
    public TelefoneDTO atualizaTelefone(Long idTelefone, TelefoneDTO dto, String token){
         return client.atualizaTelefone(dto, idTelefone, token);
    }

}