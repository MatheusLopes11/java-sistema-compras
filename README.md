# Sistema de Compras em Java

Projeto desenvolvido durante meus estudos de **Java** com o objetivo de praticar os conceitos de **Programação Orientada a Objetos (POO)**, incluindo **encapsulamento**, **composição**, **relacionamentos entre objetos** e utilização de **coleções**.

## Sobre este repositório

Este repositório faz parte da minha jornada de aprendizado em Java. Meu objetivo é documentar os principais exercícios e projetos desenvolvidos ao longo dos estudos, registrando minha evolução na linguagem e construindo um portfólio para oportunidades de estágio e desenvolvimento de software.

## Descrição

O projeto simula um pequeno sistema de compras, no qual um cliente pode realizar diversas compras e cada compra é composta por vários itens, que por sua vez estão associados a um produto.

Durante a execução do programa são criados produtos, adicionados a compras por meio de itens e, posteriormente, vinculados a um cliente. Ao final, o sistema calcula o valor total gasto pelo cliente considerando todas as compras realizadas.

A estrutura do projeto foi desenvolvida com foco na modelagem de objetos e em seus relacionamentos, aplicando conceitos fundamentais da Programação Orientada a Objetos.

### Funcionamento

O programa realiza as seguintes etapas:

* cria produtos contendo nome, preço e, opcionalmente, descrição;
* cria itens associando uma quantidade a cada produto;
* adiciona diversos itens a uma compra;
* permite que um cliente possua várias compras;
* calcula o valor total de cada compra;
* calcula o valor total gasto pelo cliente considerando todas as suas compras.

## Tecnologias e conceitos utilizados

* IntelliJ IDEA
* Java
* Programação Orientada a Objetos (POO)
* Classes e objetos
* Encapsulamento
* Construtores
* Sobrecarga de construtores
* Métodos getters e setters
* Composição entre objetos
* Relacionamentos entre classes
* Coleções (`ArrayList` e `List`)
* Estruturas de repetição (`for-each`)
* Organização de classes em pacotes

## Estrutura do projeto

```text
java-sistema-compras/
│
├── desafio/
│   ├── Cliente.java
│   ├── ClienteTeste.java
│   ├── Compra.java
│   ├── Item.java
│   └── Produto.java
│
└── README.md
```

## Objetivo

Praticar conceitos fundamentais da Programação Orientada a Objetos, especialmente:

* criação e instanciação de objetos;
* modelagem de classes;
* encapsulamento de atributos;
* utilização de construtores;
* aplicação de composição entre objetos;
* implementação de relacionamentos entre classes;
* manipulação de coleções utilizando `ArrayList`;
* utilização de métodos para representar regras de negócio.

## Relacionamentos implementados

O projeto utiliza uma estrutura semelhante à encontrada em sistemas reais de vendas.

```text
Cliente
    │
    └── Compra
            │
            └── Item
                    │
                    └── Produto
```

Cada:

* **Cliente** pode possuir várias compras;
* **Compra** pode possuir vários itens;
* **Item** referencia um produto juntamente com sua quantidade.

## Aprendizados

Durante o desenvolvimento deste projeto, pratiquei:

* modelagem de classes orientadas a objetos;
* criação de construtores;
* implementação de encapsulamento;
* utilização de métodos getters e setters;
* utilização de listas com `ArrayList`;
* aplicação de relacionamentos entre objetos;
* composição entre classes;
* implementação de métodos responsáveis por cálculos de regras de negócio;
* organização e separação de responsabilidades entre classes.

## Como executar

Clone este repositório:

```bash
git clone https://github.com/MatheusLopes11/java-sistema-compras.git
```

Acesse a pasta do projeto:

```bash
cd java-sistema-compras
```

Compile os arquivos:

```bash
javac desafio/*.java
```

Execute:

```bash
java desafio.ClienteTeste
```

## Autor

**Matheus Ferreira Lopes**

Estudante de Desenvolvimento de Software Multiplataforma (FATEC Diadema)
