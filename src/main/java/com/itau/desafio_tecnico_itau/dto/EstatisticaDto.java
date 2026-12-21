package com.itau.desafio_tecnico_itau.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstatisticaDto {
    private Integer count;
    private Double sum;
    private Double avg;
    private Double min;
    private Double max;
}
