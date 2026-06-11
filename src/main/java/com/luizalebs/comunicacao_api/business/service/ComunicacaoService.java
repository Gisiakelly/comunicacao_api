package com.luizalebs.comunicacao_api.business.service;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoMapper;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.exceptions.BusinessException;
import com.luizalebs.comunicacao_api.infraestructure.exceptions.ResourceNotFoundException;
import com.luizalebs.comunicacao_api.infraestructure.repositories.ComunicacaoRepository;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ComunicacaoService {

    private final ComunicacaoRepository repository;
    private final ComunicacaoMapper mapper;

    public ComunicacaoService(ComunicacaoRepository repository, ComunicacaoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ComunicacaoOutDTO agendarComunicacao(ComunicacaoInDTO dto) {

        if (Objects.isNull(dto)) {
            throw new BusinessException("Os dados da comunicação são obrigatórios.");
        }
        dto.setStatusEnvio(StatusEnvioEnum.PENDENTE);
        ComunicacaoEntity comunicacaoEntity = mapper.paraEntity(dto);
        comunicacaoEntity = repository.save(comunicacaoEntity);
        return mapper.paraDTO(comunicacaoEntity);
    }

    public ComunicacaoOutDTO buscarStatusComunicacao(String emailDestinatario) {

        ComunicacaoEntity entity = repository.findByEmailDestinatario(emailDestinatario);
        if (Objects.isNull(entity)) {
            throw new ResourceNotFoundException("E-mail não encontrado");
        }
        return mapper.paraDTO(entity);
    }

    public ComunicacaoOutDTO alterarStatusComunicacao(String emailDestinatario) {

        ComunicacaoEntity entity = repository.findByEmailDestinatario(emailDestinatario);

        if (Objects.isNull(entity)) {
            throw new ResourceNotFoundException(
                    "Comunicação não encontrada para o e-mail: "
                            + emailDestinatario);
        }
        entity.setStatusEnvio(StatusEnvioEnum.CANCELADO);
        entity = repository.save(entity);
        return mapper.paraDTO(entity);
    }

}
