package com.itau.desafio_tecnico_itau.controller;

import com.itau.desafio_tecnico_itau.dto.TransacaoDto;
import com.itau.desafio_tecnico_itau.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public TransacaoDto efetuarTransacao(@RequestBody TransacaoDto request) {
        transacaoService.efetuarTransacao(request);
        return request;
    }

    @DeleteMapping
    public void deletarTransacoes() {
        transacaoService.deletarTransacoes();
    }
}