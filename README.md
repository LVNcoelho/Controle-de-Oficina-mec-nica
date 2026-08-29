# Controle-de-Oficina-mec-nica
# Sistema de Controle de Oficina Mecânica - POO Java

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://www.oracle.com/java/)
[![POO](https://img.shields.io/badge/POO-Encapsulamento-blue.svg)]()
[![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen.svg)]()

## 📌 Visão Geral do Projeto

Aplicação Java voltada para a automação e controle do fluxo de atendimento em oficina mecânica. O sistema gerencia o cadastro de clientes e o controle de entrada de veículos no setor de manutenção, seguindo a arquitetura em pacotes e os pilares do Encapsulamento.

---

## 🏗️ Estrutura de Pacotes

- **`modelo`**: Contém as entidades `Cliente` e `Veiculo` encapsuladas com atributos privados, métodos *getters/setters* e métodos auxiliares para exibição dos dados.
- **`controle`**: Contém a classe `Principal` com o método `main`, responsável por instanciar as entidades e executar o fluxo da aplicação.

---

## ⚙️ Compilação e Execução

Para compilar e executar o projeto via terminal:

```bash
# Compilar todas as classes respeitando a hierarquia de pacotes
javac modelo/*.java controle/Principal.java

# Executar a classe principal
java controle.Principal
