package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosTemporada(@JsonAlias("title") String titulo,
                             @JsonAlias("season") Integer temporada,
                             @JsonAlias("totalSeasons") Integer totalTemporada,
                             @JsonAlias("Episodes") String episodio) {
}
