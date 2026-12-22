package com.itau.desafio_tecnico_itau.controller;

import com.itau.desafio_tecnico_itau.dto.EstatisticaDto;
import com.itau.desafio_tecnico_itau.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EstatisticaController.class)
class EstatisticaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransacaoService transacaoService;

    @Test
    void deveRetornar200ComOsCincoCamposDasEstatisticas() throws Exception {
        when(transacaoService.estatisticas())
                .thenReturn(
                        new EstatisticaDto(
                                10, 1234.56, 123.456, 12.34, 123.56
                        )
                );

        mockMvc.perform(get("/estatistica"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(10))
                .andExpect(jsonPath("$.sum").value(1234.56))
                .andExpect(jsonPath("$.avg").value(123.456))
                .andExpect(jsonPath("$.min").value(12.34))
                .andExpect(jsonPath("$.max").value(123.56));
    }
}