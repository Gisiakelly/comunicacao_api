package com.luizalebs.comunicacao_api.infraestructure.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface notificacaoClient {

        @PostMapping("/email")
        void enviarNotificacao(@RequestBody notificacaoDTO dto);
    }

