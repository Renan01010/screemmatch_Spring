package br.com.alura.screenmatch;

import br.com.alura.screenmatch.service.ConsumoAPI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoAPI = new ConsumoAPI();
        var json = consumoAPI.obterEndereco("http://www.omdbapi.com/?t=supernatural&Season=1&apikey=384a6b40");
        System.out.println(json);
        json = consumoAPI.obterEndereco("https://coffee.alexflipnote.dev/random.json");
        System.out.println(json);
    }
}
