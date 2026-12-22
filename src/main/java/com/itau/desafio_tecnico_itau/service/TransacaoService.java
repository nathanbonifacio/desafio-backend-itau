package com.itau.desafio_tecnico_itau.service;

import com.itau.desafio_tecnico_itau.dto.EstatisticaDto;
import com.itau.desafio_tecnico_itau.dto.TransacaoDto;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.time.OffsetDateTime;
import java.util.ArrayList;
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

    public EstatisticaDto estatisticas() {
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(60);

        final DoubleSummaryStatistics estatistica = transacoes.stream()
                .filter(t -> t.getDataHora().isAfter(limite) || t.getDataHora().equals(limite))
                .mapToDouble(valor -> valor.getValor().doubleValue())
                .summaryStatistics();

        if (estatistica.getCount() == 0 || transacoes.isEmpty()) {
            return new EstatisticaDto(0, 0.0, 0.0, 0.0, 0.0);
        }

        return new EstatisticaDto(
                (int) estatistica.getCount(),
                estatistica.getSum(),
                estatistica.getAverage(),
                estatistica.getMin(),
                estatistica.getMax()
        );
    }
}
