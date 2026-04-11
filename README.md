# **Sistema de Controle de Vendas, Estoque e Juros – Spring Boot**

**API REST em **Java + Spring Boot 4**, criada para o *Desafio Técnico Target*.**

: Lé arquivos JSON internos para carregar **vendas** e **estoque**.

: Expoe servicos REST para simular operacoes reais de um sistema comercial.

: Ideal para estudos e demonstração de arquitetura moderna com Java 21.

## Tecnologias Usadas

<details>
  <summary>Backend / Core</summary>
    <div>
      <samp>
        <p align="center">
          <img src="https://img.shields.io/badge/Java-1e1e2e?&style=for-the-badge&logo=openjdk&logoColor=cba6f7"/>
          <img src="https://img.shields.io/badge/Spring Boot 4-1e1e2e?&style=for-the-badge&logo=springboot&logoColor=cba6f7"/>
          <img src="https://img.shields.io/badge/JSON-1e1e2e?&style=for-the-badge&logoColor=cba6f7"/>
          <img src="https://img.shields.io/badge/Maven-1e1e2e?&style=for-the-badge&logo=apachemaven&logoColor=cba6f7"/>
        </p>
      </samp>
    </div>
</details>
  
## Metodologia

Sistema baseado no padrao **Controller -> Service -> Domain**, com responsabilidades bem separadas:

- **JurosService** → cálculo de juros por atraso
- **EstoqueService** → movimentação de estoque
- **ComissaoService** → cálculo de comissões por vendedor
- **JsonReader** → leitura de JSON do diretório `resources`

✔ Não utiliza banco de dados
✔ Totalmente configurável via `estoque.json` e `vendas.json`
✔ Estrutura limpa e fácil de manter

## Estrutura do Projeto

```bash
src/main/java/com/desafioTecnicoTarget/desafio
│
├── controller/
│   ├── JurosController.java
│   ├── EstoqueController.java
│   ├── ComissaoController.java
│   └── EstoqueMovimento.java
│
├── service/
│   ├── JurosService.java
│   ├── EstoqueService.java
│   └── ComissaoService.java
│
├── domain/
│   ├── Produto.java
│   ├── Venda.java
│   ├── EstoqueWrapper.java
│   └── VendasWrapper.java
│
├── DTO/
│   └── JurosRequest.java
│
└── util/
│    └── JsonReader.java
src/main/resources/
│── estoque.json
└── vendas.json
```

## Como Usar

1. Clone o repositorio:
2. cd Desafio-Target-Simples
3. Execute com Maven:

```bash
  mvn spring-boot:run
```

- Aplicação disponível em:

```bash
  http://localhost:8080
```

## Endpoints da API

1. **Calculo de Juros**
   POST /api/estoque/movimentar

```bash
  {
    "valor": 200.0,
    "vencimento": "10/01/2025"
  }
```

Response

```bash
  7.5
```

2. **Movimentar Estoque**
   POST /api/estoque/movimentar

```bash
  {
    "valor": 200.0,
    "vencimento": "10/01/2025"
  }
```

Response

```bash
  {
    "codigoProduto": 101,
    "descricaoProduto": "Caneta Azul",
    "estoque": 30
  }
```

3. **Cálculo de Comissões**
   GET /api/comissoes

```bash
  {
    "Joao": 25.0,
    "Maria": 75.5
  }
```

- Calculo feito automaticamente com base em `vendas.json`.

## Testes Automatizados

Este projeto contém um conjunto completo de **testes unitários e de integração**, garantindo que todos os serviços funcionem corretamente e que o fluxo final do sistema esteja íntegro.

Foram utilizados:

- ✔ **JUnit 5**
- ✔ **Spring Boot Test**
- ✔ Testes com leitura real dos arquivos JSON

