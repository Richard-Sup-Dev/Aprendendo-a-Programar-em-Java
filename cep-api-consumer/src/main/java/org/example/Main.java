package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        // Inicia a aplicação Spring Boot
        ApplicationContext context = SpringApplication.run(Main.class, args);

        // Pega a instância da classe CepService do contexto do Spring
        CepService cepService = context.getBean(CepService.class);

        // Define um CEP para buscar
        String cep = "01001000"; // Exemplo: Praça da Sé, São Paulo

        System.out.println("Buscando CEP: " + cep);

        // Chama o método para buscar o endereço
        Endereco endereco = cepService.buscarEndereco(cep);

        // Verifica se o endereço foi encontrado e imprime os detalhes
        if (endereco != null) {
            System.out.println("Endereço encontrado:");
            System.out.println(endereco);
        } else {
            System.out.println("Endereço não encontrado ou houve um erro.");
        }
    }
}