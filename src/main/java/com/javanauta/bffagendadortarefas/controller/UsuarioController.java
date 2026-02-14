package com.javanauta.bffagendadortarefas.controller;


import com.javanauta.bffagendadortarefas.business.UsuarioService;
import com.javanauta.bffagendadortarefas.business.dto.EnderecoDTO;
import com.javanauta.bffagendadortarefas.business.dto.TelefoneDTO;
import com.javanauta.bffagendadortarefas.business.dto.UsuarioDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
// swagger
@Tag(name = "Usuário", description = "Cadastro e login de usuários")

public class UsuarioController {

    // Response Entity as respostas padrão HTTP


    private final UsuarioService usuarioService;


    // padrão post para SALVAR USUARIO!!!!
    //É a assinatura do método salvaUsuario na controller
    @PostMapping
    // swagger
    @Operation(summary = "Salvar usuários" , description = "Cria novo usuário")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "400", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")

    public ResponseEntity<UsuarioDTO> salvaUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.salvarUsuario(usuarioDTO));

    }

    // login
    @PostMapping("/login")
    // swagger
    @Operation(summary = "Login de usuário" , description = "Login de usuário")
    @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public String login(@RequestBody UsuarioDTO usuarioDTO) {
        return usuarioService.loginUsuario(usuarioDTO);


    }

    // a partir daqui aplica **** Authorization
    // Padrão para consulta
    //É a assinatura do método buscaUsuarioPorEmail na controller
    @GetMapping
    @Operation(summary = "Buscar dados de usuário por email" ,
            description = "Buscar dados de usuário")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UsuarioDTO> buscaUsuarioPorEmail(@RequestParam("email") String email,
                                                           @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.buscaUsuarioPorEmail(email, token ));

    }

    //É a assinatura do método deleteUsuarioPorEmail na controller
    @DeleteMapping("/{email}")
    @Operation(summary = "Deletar usuário por id" ,
            description = "Deletar usuário")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deleteUsuarioPorEmail(@PathVariable String email,
                                                      @RequestHeader("Authorization") String token) {
        usuarioService.deletaUsuarioPorEmail(email, token );
        return ResponseEntity.ok().build();

    }

    //UPDATE NA BASE
    @PutMapping
    @Operation(summary = "Atualizar dados do usuário" ,
            description = "Atualizar dados do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    //É a assinatura do método atualizaDadosUsuario na controller
    public ResponseEntity<UsuarioDTO> atualizaDadosUsuario(@RequestHeader("Authorization") String token,
                                                           @RequestBody UsuarioDTO usuarioDTO) {

        return ResponseEntity.ok(usuarioService.atualizaDadosUsuario(token, usuarioDTO));

    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualizar endereço do usuário" ,
            description = "Atualizar endereço do usuário")
    @ApiResponse(responseCode = "200", description = "Endereço do usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    //É a assinatura do método atualizaDadosUsuario na controller
    public ResponseEntity<EnderecoDTO> atualizaEndereco(@RequestBody EnderecoDTO enderecoDTO,
                                                        @RequestParam("id") Long id,
                                                        @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.atualizaEndereco(id, enderecoDTO, token));
    }

    @PutMapping("/telefone")
    @Operation(summary = "Atualizar telefone do usuário" ,
            description = "Atualizar telefone do usuário")
    @ApiResponse(responseCode = "200", description = "Telefone do usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    //É a assinatura do método atualizaDadosUsuario na controller
    public ResponseEntity<TelefoneDTO> atualizaTelefone(@RequestBody TelefoneDTO telefoneDTO,
                                                        @RequestParam("id") Long id,
                                                        @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.atualizaTelefone(id, telefoneDTO, token));
    }
}
