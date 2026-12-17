package com.example.jogosapi.dto;

import com.example.jogosapi.database.models.Jogo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@Getter
public class JogoRelatorioDto {
    private final String titulo;
    private final String nomeEstudio;
    private final LocalDate dataLancamento;
    private final BigDecimal preco;
    private final Integer quantidade;

    public JogoRelatorioDto(Jogo jogo) {
        this(
                jogo.getTitulo(),
                jogo.getEstudio().getNome(),
                jogo.getDataLancamento(),
                jogo.getPreco(),
                jogo.getQuantidade()

        );

    }
}
