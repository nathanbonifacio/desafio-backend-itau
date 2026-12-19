package com.itau.desafio_tecnico_itau.service;

import com.itau.desafio_tecnico_itau.dto.TransacaoDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class TransacaoService {

    private final List<TransacaoDto> transacoes = new ArrayList<>();

    public void efetuarTransacao(TransacaoDto transacao) {
        if (transacao == null|| transacao.getValor() == null) {
            throw new IllegalArgumentException("Valor deve ser informado");
        }

        if (transacao.getValor().signum() < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo");
        }

        if (transacao.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("A transação não pode ocorrer no futuro");
        }

        transacoes.add(transacao);
    }

    public void deletarTransacoes() {
        transacoes.clear();
    }
}
