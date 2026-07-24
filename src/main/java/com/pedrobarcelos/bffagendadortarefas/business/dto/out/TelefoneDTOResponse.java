package com.pedrobarcelos.bffagendadortarefas.business.dto.out;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelefoneDTOResponse {
    private Long id;
    private String numero;
    private String ddd;
    private String ddi;
}
