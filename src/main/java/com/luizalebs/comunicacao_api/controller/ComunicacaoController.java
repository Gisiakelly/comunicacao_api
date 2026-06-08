package com.luizalebs.comunicacao_api.controller;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.business.service.NotificacaoService;
import com.luizalebs.comunicacao_api.infraestructure.clients.notificacaoDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/comunicacao")
@Tag(name= "cominicação", description = "agenda e cancela usuário")
public class ComunicacaoController {

    private final ComunicacaoService service;
    private final NotificacaoService notificacaoService;

    @PostMapping("/agendar")
    @Operation(summary = "Agenda Usuário", description = "Cria novo agendamento")
    @ApiResponse(responseCode = "200", description = "Usuário agendado com sucesso")
    @ApiResponse(responseCode = "400", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro no servidor")
    public ResponseEntity<ComunicacaoOutDTO> agendar(@RequestBody ComunicacaoInDTO dto)  {
        return ResponseEntity.ok(service.agendarComunicacao(dto));
    }

    @GetMapping()
    @Operation(summary = "Buscar dados do usuário por agendamento", description = "Buscar usuário")
    @ApiResponse(responseCode = "200", description = "Agendamento cadastrado")
    @ApiResponse(responseCode = "404", description = "Agendamento não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro no servidor")
    public ResponseEntity<ComunicacaoOutDTO> buscarStatus(@RequestParam String emailDestinatario) {
        return ResponseEntity.ok(service.buscarStatusComunicacao(emailDestinatario));
    }

    @PatchMapping("/cancelar")
    @Operation(summary = "Altera status do agendamento", description = "Altera status dos agendamentos cadastradas")
    @ApiResponse(responseCode = "200", description = "Agendamento atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Agendamento não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro no servidor")
    public ResponseEntity<ComunicacaoOutDTO> cancelarStatus(@RequestParam String emailDestinatario) {
        return ResponseEntity.ok(service.alterarStatusComunicacao(emailDestinatario));
    }

    @PostMapping
    @Operation(summary = "Notificação de agendamento", description = "Enviar notificação de agendamentos cadastrados")
    @ApiResponse(responseCode = "200", description = "Notificação enviada com sucesso")
    @ApiResponse(responseCode = "404", description = "Notificação não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro no servidor")
    public ResponseEntity<String> enviar(@RequestBody notificacaoDTO dto) {notificacaoService.criarComunicacao(dto);

        return ResponseEntity.ok("Notificação enviada com sucesso");
    }
}
