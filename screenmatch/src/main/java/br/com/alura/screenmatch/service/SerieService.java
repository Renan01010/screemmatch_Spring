package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.model.DadosEpisodio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;

import java.util.ArrayList;
import java.util.List;

public class SerieService {
    private ConsumoAPI request = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private int totalTemporadas = -1;
    private final String APYKEY = "&apikey=384a6b40";
    private final String URL = "http://www.omdbapi.com/?t=";

    public DadosSerie buscarDadosSerie(String serie){
        try {
            serie = limparNome(serie);
            var json = request.obterEndereco(URL + serie + APYKEY);


            DadosSerie dadosSerie = conversor.obterDados(json, DadosSerie.class);
            this.totalTemporadas = dadosSerie.totalTemporadas();
            return dadosSerie;
        } catch (NullPointerException e){
            System.out.println("Serie não encontrada");
            return null;
        }
    }

    public List<DadosTemporada> buscarDadosTemporada(String serie){
        serie = limparNome(serie);
        List<DadosTemporada> temporadas = new ArrayList<>();
        DadosTemporada dadosTemporada;

        if(this.totalTemporadas == -1){
            buscarDadosSerie(serie);
        }

        for(int i = 1; i<= this.totalTemporadas; i++) {
            var json = request.obterEndereco(URL + serie + APYKEY +"&Season=" + i);

            dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
            System.out.println("Processando temporada "+ i +" ...");

            if(i==15) {
                temporadas.forEach(System.out::println);
                System.out.println("Finalizando...");
            }
            return temporadas;

        }
        return temporadas;
    }

    public DadosEpisodio buscarDadosEpisodio(String serie, int episodio, int temporada){
        serie = limparNome(serie);
        var json = request.obterEndereco(URL + serie + APYKEY +"&episode="+ episodio +"&Season=" + temporada);
        DadosEpisodio dadosEpisodio = conversor.obterDados(json, DadosEpisodio.class);
        return dadosEpisodio;
    }

    public String limparNome(String serie){
        String semEspacos = serie.replace(" ", "+");
        return semEspacos;
    }


}
