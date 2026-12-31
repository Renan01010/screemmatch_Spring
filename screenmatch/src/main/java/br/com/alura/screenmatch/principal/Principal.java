package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.service.SerieService;

import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);

    public void exibirMenu(){
        System.out.println("Iniciando o Programa, digite -1 para encerrar em qualquer momento!");
        while (true) {
            System.out.println("Digite o nome da serie para buscar");
            var nomeSerie = leitura.nextLine();

            if(nomeSerie.equals("-1")){
                System.out.println("Ecerrando");
                break;
            }

            SerieService serieService = new SerieService();
            DadosSerie serie = serieService.buscarDadosSerie(nomeSerie.trim());

            if (serie != null) {
                System.out.println(serie);
            }
        }






    }

}
