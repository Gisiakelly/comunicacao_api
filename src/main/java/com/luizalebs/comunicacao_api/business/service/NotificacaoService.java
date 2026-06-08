package com.luizalebs.comunicacao_api.business.service;

import com.luizalebs.comunicacao_api.infraestructure.clients.notificacaoClient;
import com.luizalebs.comunicacao_api.infraestructure.clients.notificacaoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificacaoService {

    private final notificacaoClient client;

    public void criarComunicacao(notificacaoDTO dto) {

        notificacaoDTO notificacao = new notificacaoDTO();

        notificacao.setEmailUsuario(dto.getEmailUsuario());
        notificacao.setNomeTarefa(dto.getNomeTarefa());
        notificacao.setDataEvento(dto.getDataEvento());
        notificacao.setDescricao(dto.getDescricao());

        client.enviarNotificacao(notificacao);
    }
}