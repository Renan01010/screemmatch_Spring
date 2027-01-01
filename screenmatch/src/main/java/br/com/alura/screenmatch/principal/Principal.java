package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.DadosEpisodio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;
import br.com.alura.screenmatch.service.SerieService;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);

    public void exibirMenu(){
        System.out.println("Iniciando o Programa, digite -1 para encerrar em qualquer momento!");
        while (true) {
            System.out.println("Digite o nome da serie para buscar");
            var nomeSerie = leitura.nextLine();

            if(nomeSerie.equals("-1")){
                System.out.println("Ecerrando...");
                break;
            }

            SerieService serieService = new SerieService();
            DadosSerie serie = serieService.buscarDadosSerie(nomeSerie.trim());

            if (serie != null) {
                System.out.println(serie);
            }

            System.out.println("Digite o numero da temporada");
            var temporada = leitura.nextLine();

            if(temporada.equals("-1")){
                System.out.println("Ecerrando...");
                break;
            }
            var temporadaInt = Integer.parseInt(temporada);

            System.out.println("Digite o numero do episodio");
            var episodio = leitura.nextLine();

            if(episodio.equals("-1")){
                System.out.println("Ecerrando...");
                break;
            }

            var episodioInt = Integer.parseInt(episodio);
            DadosEpisodio serieEpisodio = serieService.buscarDadosEpisodio(nomeSerie.trim(), episodioInt, temporadaInt);
            System.out.println(serieEpisodio);

            System.out.println("Deseja ver os dados de todas as temporada?");
            temporada = leitura.nextLine();

            if(temporada.equalsIgnoreCase("não") || temporada.equalsIgnoreCase("nao")){
                continue;
            }

            if(temporada.equals("-1")){
                System.out.println("Ecerrando...");
                break;
            }

            List<DadosTemporada> serieTemporada = serieService.buscarDadosTemporada(nomeSerie.trim());
//            serieTemporada.forEach(System.out::println);

            serieTemporada.forEach(t -> t.episodio().forEach(e -> System.out.println(e.titulo())));
        }

    }

}
