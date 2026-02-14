package com.example.alura;

import com.example.alura.model.DadosSerie;
import com.example.alura.service.ConsumoApi;
import com.example.alura.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AluraApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AluraApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        ConsumoApi consumoapi = new ConsumoApi();
        var json = consumoapi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=9767f651");
        System.out.println(json);

        ConverteDados converteDados = new ConverteDados();
        DadosSerie dados = converteDados.obterDados(json, DadosSerie.class);
        System.out.println(dados);
    }
}
