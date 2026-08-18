# Product Management CRUD V2

Sistema de gerenciamento de produtos desenvolvido em **Java**, com foco em organização de código, separação de responsabilidades e aplicação de princípios de **Clean Code**.

Esta é a segunda versão do projeto, refatorada para substituir uma implementação mais simples baseada em uma única classe e `ArrayList`.

## Tecnologias

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Clean Code](https://img.shields.io/badge/Clean_Code-Principles-2C2C2C?style=for-the-badge)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

## Funcionalidades

- Cadastro de produtos
- Listagem de produtos
- Atualização de nome e preço
- Remoção de produtos
- Validação de IDs duplicados
- Validação de dados de entrada
- Tratamento de erros de negócio

## Estrutura

O projeto foi dividido em responsabilidades específicas:

```text
domain
repository
service
ui
exception
