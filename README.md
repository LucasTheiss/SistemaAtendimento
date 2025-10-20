# Sistema de Gerenciamento de Atendimento ao Cliente

## Descrição

Esse projeto de java simula um sistema de gerenciamento de atendimento ao cliente, utilizando as seguintes **estruturas de dados**:

- **Pilha** (lista encadeada) para armazenar o **histórico de solicitações**.
- **Fila** (lista encadeada) para gerenciar a **ordem de atendimento de clientes**.

---

## Estrutura do Projeto

- **Elemento.java**: Representa uma solicitação ou cliente.
- **Node.java**: Estrutura do nó da lista encadeada.
- **Pilha.java**: Implementação da pilha (histórico de serviços).
- **Fila.java**: Implementação da fila (ordem de atendimento).
- **Main.java**: Classe principal para a execução do sistema.

---

## Funcionalidades

### Pilha (Histórico de Solicitações)
- `adicionaElemento(Elemento elemento)`: Adiciona uma nova solicitação.
- `removeElemento()`: Remove a última solicitação.
- `isEmpty()`: Verifica se o histórico está vazio.
- `mostrarHistorico()`: Mostra todas as solicitações.

### Fila (Ordem de Atendimento)
- `enfileirar(Elemento elemento)`: Adiciona um novo cliente à fila.
- `desenfileirar()`: Atende o próximo cliente.
- `isEmpty()`: Verifica se a fila está vazia.
- `mostrarFila()`: Mostra todos os clientes aguardando atendimento.

---

> Projeto desenvolvido para a disciplina de Resolução de Problemas Estruturados em Computação - PUCPR.

