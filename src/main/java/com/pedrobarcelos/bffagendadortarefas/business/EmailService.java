package com.pedrobarcelos.bffagendadortarefas.business;

import com.pedrobarcelos.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.pedrobarcelos.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EmailService {
    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {
        emailClient.enviaEmail(dto);
    }
}
