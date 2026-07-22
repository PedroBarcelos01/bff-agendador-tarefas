package com.pedromiguel.bffagendadortarefas.business;

import com.pedromiguel.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.pedromiguel.bffagendadortarefas.infrastructure.client.EmailClient;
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
