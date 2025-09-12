# Projeto: Consumidor de API de CEP

![Java](https://img.shields.io/badge/Java-007396?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

---

### Descrição do Projeto

Este projeto é uma aplicação simples desenvolvida em **Java com Spring Boot** para demonstrar como consumir uma API RESTful externa. O objetivo é buscar informações de um endereço (logradouro e localidade) a partir de um CEP, utilizando a API pública e gratuita **ViaCEP**.

O projeto foi criado para fins de estudo e aprendizado, cobrindo conceitos como:
- Requisições HTTP (GET) com `RestTemplate`.
- Injeção de dependências com Spring.
- Mapeamento de objetos JSON para classes Java (com a biblioteca Jackson).
- Criação de um endpoint REST (`CepController`).

---

### Tecnologias Utilizadas

- **Linguagem:** Java 21
- **Framework:** Spring Boot 3.2.5
- **Gerenciador de Dependências:** Apache Maven
- **API Externa:** ViaCEP

---

### Como Rodar a Aplicação

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/Richard-Sup-Dev/Aprendendo-a-Programar-em-Java.git](https://github.com/Richard-Sup-Dev/Aprendendo-a-Programar-em-Java.git)
    ```
2.  **Abra o projeto no IntelliJ IDEA** (ou sua IDE de preferência).
3.  Navegue até a classe `Main.java` e execute-a (clicando no botão de `play`).
4.  A aplicação iniciará em `http://localhost:8080`.

Para testar a API, abra seu navegador ou um cliente REST (como Postman ou Insomnia) e acesse a URL, substituindo o CEP pelo que você deseja buscar:

`http://localhost:8080/01001000`

---

### Estrutura do Projeto

A estrutura principal do projeto é a seguinte:
