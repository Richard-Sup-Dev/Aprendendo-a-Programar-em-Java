package org.example;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.example.Endereco; // Adicione esta linha

@Service
public class CepService {

    // URL da API que iremos consumir (usaremos a ViaCEP, que é pública e gratuita)
    private static final String API_URL = "https://viacep.com.br/ws/";

    public Endereco buscarEndereco(String cep) {
        try {
            // Cria uma instância do RestTemplate para fazer a requisição
            RestTemplate restTemplate = new RestTemplate();

            // Monta a URL completa para a requisição
            String url = API_URL + cep + "/json/";

            // Faz a requisição GET e converte a resposta JSON diretamente para o nosso objeto
            Endereco endereco = restTemplate.getForObject(url, Endereco.class);

            // Retorna o objeto Endereco já preenchido
            return endereco;
        } catch (Exception e) {
            // Em caso de erro (CEP inválido, API fora do ar, etc.), retorna null
            System.err.println("Erro ao buscar o CEP: " + e.getMessage());
            return null;
        }
    }
}