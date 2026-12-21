package com.itau.desafio_tecnico_itau.controller;

import com.itau.desafio_tecnico_itau.dto.EstatisticaDto;
import com.itau.desafio_tecnico_itau.service.TransacaoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {
    private final TransacaoService transacaoService;

    public EstatisticaController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping()
    public EstatisticaDto estatisticas() {
        return transacaoService.estatisticas();
    }
}
