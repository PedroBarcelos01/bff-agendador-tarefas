package com.pedrobarcelos.bffagendadortarefas.business.dto.in;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelefoneDTORequest {
    private String numero;
    private String ddd;
    private String ddi;
}
