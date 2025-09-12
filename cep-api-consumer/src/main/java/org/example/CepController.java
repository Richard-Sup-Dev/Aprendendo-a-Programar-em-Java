package org.example; // Adicione esta linha

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CepController {

    private final CepService cepService;

    // Injeção de dependência via construtor
    public CepController(CepService cepService) {
        this.cepService = cepService;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<Endereco> getEnderecoByCep(@PathVariable String cep) {
        Endereco endereco = cepService.buscarEndereco(cep);

        if (endereco != null) {
            // Se a busca foi bem-sucedida, retorna o endereço com status 200 OK
            return ResponseEntity.ok(endereco);
        } else {
            // Se não, retorna uma resposta de "não encontrado"
            return ResponseEntity.notFound().build();
        }
    }
}