package com.luizalebs.comunicacao_api.infraestructure.clients.config;

import com.luizalebs.comunicacao_api.infraestructure.exceptions.BusinessException;
import com.luizalebs.comunicacao_api.infraestructure.exceptions.ResourceNotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class FeignError implements ErrorDecoder {

    private static final String ERRO_PREFIXO = "Erro: ";

    @Override
    public Exception decode(String s, Response response){

        String mensagemErro = mensagemErro(response);

        return switch (response.status()) {

            case 403 -> new ResourceNotFoundException(
                    ERRO_PREFIXO + mensagemErro
            );

            case 400 -> new IllegalArgumentException(
                    ERRO_PREFIXO + mensagemErro
            );

            default -> new BusinessException(
                    ERRO_PREFIXO + mensagemErro
            );
        };
    }

    private String mensagemErro(Response response){
        try {
            if (Objects.isNull(response.body())){
                return "";
            }
            return new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
