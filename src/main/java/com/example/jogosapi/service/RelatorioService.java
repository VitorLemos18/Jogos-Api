package com.example.jogosapi.service;

import com.example.jogosapi.database.repository.JogoRepository;
import com.example.jogosapi.dto.JogoRelatorioDto;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final JogoRepository jogoRepository;

    @Transactional(readOnly = true)
    public byte[] gerarCatalogoJogos() throws JRException, IOException {

        List<JogoRelatorioDto> jogos = jogoRepository
                .findAll(Sort.by("estudio.nome", "titulo"))
                .stream()
                .map( JogoRelatorioDto::new)
                .toList();
        try (InputStream jrxml = new ClassPathResource("relatorios/catalogo_jogos.jrxml").getInputStream()) {
            JasperReport report = JasperCompileManager.compileReport(jrxml);
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(JRParameter.REPORT_LOCALE, Locale.of("pt", "BR"));

            JasperPrint print = JasperFillManager.fillReport(report, parameters, new JRBeanCollectionDataSource(jogos));

            return JasperExportManager.exportReportToPdf(print);
        }

    }

}
