package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosEpisodio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;
import br.com.alura.screenmatch.principal.Principal;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
//        var consumoAPI = new ConsumoAPI();
//        var json = consumoAPI.obterEndereco("http://www.omdbapi.com/?t=supernatural&apikey=384a6b40");
//      //  System.out.println(json);
//    //    json = consumoAPI.obterEndereco("https://coffee.alexflipnote.dev/random.json");
//        System.out.println(json);
//
//        ConverteDados conversor = new ConverteDados();
//        DadosSerie dadosSerie = conversor.obterDados(json, DadosSerie.class);
//        System.out.println(dadosSerie);
//
//        json = consumoAPI.obterEndereco("http://www.omdbapi.com/?t=supernatural&apikey=384a6b40&episode=1&Season=1");
//
//        DadosEpisodio dadosEpisodio = conversor.obterDados(json, DadosEpisodio.class);
//        System.out.println(dadosEpisodio);
//
//        List<DadosTemporada> temporadas = new ArrayList<>();
//        for(int i = 1; i<= dadosSerie.totalTemporadas(); i++) {
//            json = consumoAPI.obterEndereco("http://www.omdbapi.com/?t=supernatural&apikey=384a6b40&Season="+i);
//
//            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
//            temporadas.add(dadosTemporada);
//            System.out.println("Processando temporada "+ i +" ...");
//
//            if(i==15) {
//                temporadas.forEach(System.out::println);
//                System.out.println("Finalizando...");
//            }
//
//        }
        Principal menu = new Principal();
        menu.exibirMenu();





    }
}
