package com.itau.desafio_tecnico_itau.controller;

import com.itau.desafio_tecnico_itau.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransacaoController.class)
class TransacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransacaoService transacaoService;

    private String jsonValido() {
        return """
                {"valor": 123.45, "dataHora": "%s"}
                """.formatted(OffsetDateTime.now().minusSeconds(5));
    }

    @Test
    void postValido_deveResponderSucessoEChamarOService() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonValido()))
                .andExpect(status().is2xxSuccessful());

        verify(transacaoService).efetuarTransacao(any());
    }

    @Test
    void postComJsonMalformado_deveResponder400SemChamarOService() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{isso nao e json"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transacaoService);
    }

    @Test
    void delete_deveResponder200EChamarOService() throws Exception {
        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());

        verify(transacaoService).deletarTransacoes();
    }
}