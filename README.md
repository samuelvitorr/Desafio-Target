<p align="center">👋 Hey! I'm Samuel Vitor, a Brazilian programmer.</p>
<p align="center"><a href="https://twitter.com/samuell_vitoorr"><img src="https://img.shields.io/badge/X-742273?style=for-the-badge&logoColor=F2F2F2&logo=twitter"/></a>
<a href="https://www.linkedin.com/in/samuel-vitor-362713214?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=android_app"><img src="https://img.shields.io/badge/linkedin-742273?style=for-the-badge&logoColor=F2F2F2&logo=linkedin"/></a>
<a href="https://www.instagram.com/samuell_vitoorr?igsh=MXc0ZXViZGxuNWR3eA=="><img src="https://img.shields.io/badge/instagram-742273?style=for-the-badge&logoColor=F2F2F2&logo=instagram"/></a>
<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">

# **Sistema de Controle de Vendas, Estoque e Juros em Java**

:link: Sistema simples para calcular comissoes de vendas, gerenciar estoque e calcular juros de atraso.

:floppy_disk: Lé dados de arquivos JSON externos para vendas e produtos.

:man: Permite testar funcionalidades básicas de um sistema de vendas e estoque.

:computer: Desenvolvido em Java, utilizando Gson para leitura de JSON.

## Tecnologias Usadas
<details>
  <summary>📚 Backend / Core</summary>
    <div>
      <samp>
        <p align="center">
          <img src="https://img.shields.io/badge/Java-1e1e2e?&style=for-the-badge&logo=java&logoColor=cba6f7"/>
          <img src="https://img.shields.io/badge/Gson-1e1e2e?&style=for-the-badge&logo=google&logoColor=cba6f7"/>
          <img src="https://img.shields.io/badge/JSON-1e1e2e?&style=for-the-badge&logoColor=cba6f7"/> 
        </p>
      </samp>
    </div>
</details>
  
  
<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">

## Metodologia

Sistema baseado em `classes separadas` por `responsabilidade`: ComissaoVendas, Estoque, Juros e TesteBasicos.
Utiliza `JSON externo` para popular dados, `facilitando testes` sem precisar de banco de dados.
Permite `adicionar` novos produtos ou vendas apenas alterando os arquivos JSON.
Projetado para `modularidade` e fácil manutencao.

<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">

## Estrutura do Projeto

```bash
├── comissao/            # Classes relacionadas a vendas e comissão
│   ├── Venda.java
│   └── ComissaoVendas.java
├── estoque/             # Classes de produtos e controle de estoque
│   ├── Produto.java
│   └── Estoque.java
├── juros/               # Classe para cálculo de juros
│   └── Juros.java
├── teste/               # Classe principal para testes do sistema
│   └── TestesBasicos.java
├── data/                # Arquivos JSON de dados
│   ├── vendas.json
│   └── estoque.json
├── lib/                 # Bibliotecas externas (Gson)
│   └── gson-2.10.1.jar
├── bin/                 # Arquivos compilados
└── README.md
```

<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">

## Como Usar

1. Clone o reposit�rio:
2. cd Desafio-Target-Simples
3. Compile o projeto incluindo o Gson no classpath:
```bash
  javac -cp "lib/gson-2.10.1.jar" -d bin comissao/*.java estoque/*.java juros/*.java teste/*.java
```
4. Execute a aplica��o:
5. java -cp "bin:lib/gson-2.10.1.jar" teste.TestesBasicos
6. Confira a saída no console com:
```bash
  * Comissoes calculadas por vendedor
  * Estoque final de cada produto
  * Juros acumulados para datas de vencimento passadas
```

<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">

## Testando com novos dados
Atualize os arquivos JSON em data/:

```bash
  {
    "vendas": [
      { "vendedor": "Novo Vendedor", "valor": 500.0 }
    ]
  }
  {
    "estoque": [
      { "codigoProduto": 200, "descricaoProduto": "Novo Produto", "estoque": 10 }
    ]
  }
```
* Reexecute TestesBasicos.java para refletir as alteracoes.

<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/line-neon.gif" width="100%">
<img src="https://github.com/AnderMendoza/AnderMendoza/raw/main/assets/banner-header.gif">