package com.itau.desafio_tecnico_itau.dto;

public record EstatisticaDto(
        Integer count,
        Double sum,
        Double avg,
        Double min,
        Double max
) {}
