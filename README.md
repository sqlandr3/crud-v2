# Sistema de Gerenciamento de Produtos (CRUD Java)

Sistema de CRUD de produtos em **Java**, refatorado com separação de camadas e princípios de Clean Code.

## About this project
This is version 2 of the products CRUD project, refactored to separate
responsibilities into layers (model, repository, service) and apply
Clean Code principles. The original version, built with a single class
and ArrayList only, is kept at product-management-java as a record of
the starting point.

## Arquitetura

```
src/com/sistema/produtos/
├── Main.java                 # Composition root (monta dependências)
├── domain/
│   └── Produto.java          # Entidade + validações de domínio
├── exception/
│   ├── ProdutoDuplicadoException.java
│   └── ProdutoNaoEncontradoException.java
├── repository/
│   ├── ProdutoRepository.java           # Contrato
│   └── InMemoryProdutoRepository.java   # Persistência em memória
├── service/
│   └── ProdutoService.java   # Casos de uso / regras de aplicação
└── ui/
    ├── ConsoleMenu.java      # Apresentação (menu)
    └── InputReader.java      # Leitura segura do console
```

| Camada | Responsabilidade |
|--------|------------------|
| **UI** | Entrada/saída com o usuário |
| **Service** | Casos de uso (adicionar, remover, listar, atualizar) |
| **Repository** | Persistência (hoje em memória; trocável sem mudar o service) |
| **Domain** | Modelo e invariantes (ID positivo, nome não vazio, preço ≥ 0) |

## Funcionalidades

- Adicionar produto (bloqueia ID duplicado)
- Remover produto por ID
- Listar produtos
- Atualizar nome e preço
- Validação de entrada numérica inválida
- Mensagens de erro claras para regras de negócio

## Como compilar e executar

Requer **Java 17+** (usa `instanceof` com pattern matching e `isBlank()`).

```bash
# Windows (PowerShell) — a partir da raiz do projeto
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out com.sistema.produtos.Main
```

```bash
# Linux / macOS
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.sistema.produtos.Main
```

## Exemplo de uso

```text
<Sistema de Produtos>
1 - Adicionar produto
2 - Remover produto
3 - Listar todos os produtos
4 - Atualizar produto
0 - Sair
Escolha uma opção: 1
Digite o ID do produto: 101
Digite o nome do produto: Teclado
Digite o preço do produto: 199.90
Produto adicionado com sucesso!
```
