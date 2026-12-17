package com.example.jogosapi.controller;


import com.example.jogosapi.service.RelatorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Tag(name = "Relatorio", description = "Endpoint para gerar relatorios")
@Controller
@RequestMapping("/relatorios")
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @Operation(summary = "Catálogo de Jogos", description = "Gera o catálogo de jogos em PDF")
    @GetMapping("/jogos_catalogo")
    public ResponseEntity<byte[]> getJogosCatalogo() throws JRException, IOException {

        byte[] pdf = relatorioService.gerarCatalogoJogos();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=catalogo_jogos.pdf")
                .body(pdf);

    }

}
