package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEpisodio(@JsonAlias ("Title") String titulo,
                            @JsonAlias ("Episode")Integer numero,
                            @JsonAlias ("imdbRating") String avaliacao,
                            @JsonAlias ("Year") String anoDaSerie,
                            @JsonAlias ("Season") String temporada,
                            @JsonAlias ("Released") String anoDeLancamento) {



}
