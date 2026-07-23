package com.pedromiguel.bffagendadortarefas.infrastructure.client.config;

import com.pedromiguel.bffagendadortarefas.infrastructure.exceptions.BusinessException;
import com.pedromiguel.bffagendadortarefas.infrastructure.exceptions.ConflictException;
import com.pedromiguel.bffagendadortarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.pedromiguel.bffagendadortarefas.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        switch (response.status()) {
            case 401:
                return new UnauthorizedException("Erro usuário não autorizado");
            case 403:
                return new ResourceNotFoundException("Erro atributo não encontrado");
            case 409:
                return new ConflictException("Erro atributo já existente");
            default:
                return new BusinessException("Erro de servidor");
        }
    }
}
