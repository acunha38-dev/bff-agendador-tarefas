package com.javanauta.bffagendadortarefas.controller;


import com.javanauta.bffagendadortarefas.business.TarefasService;
import com.javanauta.bffagendadortarefas.business.dto.TarefasDTO;
import com.javanauta.bffagendadortarefas.infrastructure.StatusNotificacaoEnum;
import com.javanauta.bffagendadortarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Cadastra tarefas de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)

public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "Salvar tarefas de usuários" , description = "Cria nova tarefa de usuário")
    @ApiResponse(responseCode = "200", description = "tarefa salva com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")

    public ResponseEntity<TarefasDTO> gravarTarefas(@RequestBody TarefasDTO dto,
                                                    @RequestHeader(name ="Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));


    }

    @GetMapping("/eventos")
    @Operation(summary = "Busca tarefas por data" , description = "Busca tarefas por período")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "400", description = "Nenhuma tarefa encontrada *** Angélica não colocou no curso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasDTO>> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name ="Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.buscaTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token));
    }

    @GetMapping
    @Operation(summary = "Busca tarefas por email" , description = "Busca tarefas por email")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasDTO>> buscaTarefasPorEmail(@RequestHeader(name ="Authorization",required = false) String token) {
        List<TarefasDTO> tarefas = tarefasService.buscaTarefasPorEmail(token);
        return ResponseEntity.ok(tarefas);

    }

    @DeleteMapping
    @Operation(summary = "Deleta tarefas por id" , description = "Deleta tarefas por id")
    @ApiResponse(responseCode = "200", description = "Tarefas deletadas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deletaTarefaPorId(@RequestHeader(name ="Authorization",required = false) String token,
                                                  @RequestParam("id") String id) {

        tarefasService.deletaTarefaPorId(token, id);

        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status tarefas" , description = "Altera status tarefas")
    @ApiResponse(responseCode = "200", description = "status da Tarefa alterada")
    @ApiResponse(responseCode = "400", description = "Nenhuma tarefa encontrada *** Angélica não colocou no curso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTO> alteraStatusNotificacao(@RequestParam("status") StatusNotificacaoEnum status,
                                                              @RequestParam("id") String id,
                                                              @RequestHeader(name ="Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.alteraStatus(status, id, token));


    }

    @PutMapping
    @Operation(summary = "Altera tarefas" , description = "Altera tarefas")
    @ApiResponse(responseCode = "200", description = "Tarefa alterada")
    @ApiResponse(responseCode = "400", description = "Nenhuma tarefa encontrada *** Angélica não colocou no curso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTO> updateTarefas(@RequestBody TarefasDTO dto,
                                                    @RequestParam("id") String id,
                                                    @RequestHeader(name ="Authorization",required = false) String token) {

        return ResponseEntity.ok(tarefasService.updateTarefas(dto, id, token));
    }


}
