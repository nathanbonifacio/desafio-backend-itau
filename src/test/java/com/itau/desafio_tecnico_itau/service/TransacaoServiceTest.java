package com.itau.desafio_tecnico_itau.service;

import com.itau.desafio_tecnico_itau.dto.EstatisticaDto;
import com.itau.desafio_tecnico_itau.dto.TransacaoDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TransacaoServiceTest {
    private TransacaoService service;

    @BeforeEach
    void setUp() {
        service = new TransacaoService();
    }

    /* Construtor padrão chamado na execução dos testes */

    private TransacaoDto transacao(String valor, long segundosAtras) {
        return new TransacaoDto(
                new BigDecimal(valor),
                OffsetDateTime.now().minusSeconds(segundosAtras)
        );
    }

    @Test
    void deveAceitarTransacaoValida() {
       service.efetuarTransacao(transacao("100.50", 5));
        assertThat(service.estatisticas().getCount());
    }

    @Test
    void deveAceitarValorZero() {
        service.efetuarTransacao(transacao("0.0", 5));
        assertThat(service.estatisticas().getCount()).isEqualTo(1);
    }

    @Test
    void deveRejeitarValorNegativo() {
        assertThatThrownBy(() -> service.efetuarTransacao(transacao("-1", 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("O valor não pode ser negativo");
    }

    @Test
    void deveRejeitarValorNulo() {
        TransacaoDto semValor = new TransacaoDto(null, OffsetDateTime.now());

        assertThatThrownBy(() -> service.efetuarTransacao(semValor))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Valor deve ser informado");
    }

    @Test
    void deveRejeitarTransacaoNula() {
        assertThatThrownBy(() -> service.efetuarTransacao(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Valor deve ser informado");
    }

    @Test
    void deveRejeitarTransacaoNoFuturo() {
        TransacaoDto transacaoFutura = new TransacaoDto(
                new BigDecimal("10"),
                OffsetDateTime.now().plusMinutes(5)
        );

        assertThatThrownBy(() -> service.efetuarTransacao(transacaoFutura))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("A transação não pode ocorrer no futuro");
    }

    @Test
    void deveApagarTodasAsTransacoes() {
        service.efetuarTransacao(transacao("10.52", 5));
        service.efetuarTransacao(transacao("20", 5));
        System.out.println(service.estatisticas());

        service.deletarTransacoes();
        service.efetuarTransacao(transacao("30.20", 5));

        EstatisticaDto estatistica = service.estatisticas();
        assertThat(estatistica.getCount()).isEqualTo(1);
        assertThat(estatistica.getSum()).isEqualTo(30.20);
    }

    @Test
    void deveCalcularEstatisticasDeUmaUnicaTransacao() {
        service.efetuarTransacao(transacao("123.45", 5));

        EstatisticaDto resultado = service.estatisticas();

        assertThat(resultado.getCount()).isEqualTo(1);
        assertThat(resultado.getSum()).isEqualTo(123.45);
        assertThat(resultado.getAvg()).isEqualTo(123.45);
        assertThat(resultado.getMin()).isEqualTo(123.45);
        assertThat(resultado.getMax()).isEqualTo(123.45);
    }

    @Test
    void deveCalcularEstatisticasDeVariasTransacoesRecentes() {
        service.efetuarTransacao(transacao("10", 5));
        service.efetuarTransacao(transacao("20", 10));
        service.efetuarTransacao(transacao("30", 15));

        EstatisticaDto resultado = service.estatisticas();

        assertThat(resultado.getCount()).isEqualTo(3);
        assertThat(resultado.getSum()).isEqualTo(60.0);
        assertThat(resultado.getAvg()).isEqualTo(20.0);
        assertThat(resultado.getMin()).isEqualTo(10.0);
        assertThat(resultado.getMax()).isEqualTo(30.0);
    }

    @Test
    void deveIgnorarTransacoesComMaisDe60Segundos() {
        service.efetuarTransacao(transacao("10", 5));
        service.efetuarTransacao(transacao("30", 10));
        service.efetuarTransacao(transacao("999", 300));

        EstatisticaDto resultado = service.estatisticas();

        assertThat(resultado.getCount()).isEqualTo(2);
        assertThat(resultado.getSum()).isEqualTo(40.0);
        assertThat(resultado.getMax()).isEqualTo(30.0);
    }

    @Test
    void semTransacoes_deveRetornarTudoZerado() {
        EstatisticaDto resultado = service.estatisticas();

        assertThat(resultado.getCount()).isEqualTo(0);
        assertThat(resultado.getSum()).isEqualTo(0.0);
        assertThat(resultado.getAvg()).isEqualTo(0.0);
        assertThat(resultado.getMin()).isEqualTo(0.0);
        assertThat(resultado.getMax()).isEqualTo(0.0);
    }

    @Test
    void soComTransacoesAntigas_deveRetornarTudoZerado() {
        service.efetuarTransacao(transacao("500", 300));

        EstatisticaDto resultado = service.estatisticas();

        assertThat(resultado.getCount()).isEqualTo(0);
        assertThat(resultado.getSum()).isEqualTo(0.0);
        assertThat(resultado.getAvg()).isEqualTo(0.0);
        assertThat(resultado.getMin()).isEqualTo(0.0);
        assertThat(resultado.getMax()).isEqualTo(0.0);
    }
}