# Design Patterns com Java - Desafio DIO

Projeto desenvolvido a partir do laboratório **Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework**, evoluindo o código-base da DIO para um pequeno sistema de processamento de pedidos.

## Objetivo

Demonstrar, na prática, a aplicação de Design Patterns em Java, combinando os padrões apresentados no laboratório original com novas implementações.

## Patterns utilizados

- **Singleton** — diferentes formas de implementação no laboratório original e uma configuração central da aplicação.
- **Strategy** — permite trocar a forma de pagamento sem alterar o fluxo principal.
- **Facade** — oferece uma interface simples para processar um pedido.
- **Factory** — centraliza a criação das estratégias de pagamento.
- **Observer** — permite que componentes sejam notificados quando o status do pedido muda.

## Estrutura

```text
src/main/java
└── one/digitalinnovation/gof
    ├── facade/                  # Facade original da DIO
    ├── singleton/               # Singleton original da DIO
    ├── strategy/                # Strategy original da DIO
    ├── pedido/
    │   ├── config/              # Singleton da aplicação
    │   ├── factory/             # Factory Method / Simple Factory
    │   ├── facade/              # Facade do fluxo de pedidos
    │   ├── model/               # Pedido e status
    │   ├── observer/            # Observer para notificações
    │   └── payment/             # Strategies de pagamento
    └── Test.java                # Demonstração completa
```

## Fluxo do projeto

```text
Cliente
   ↓
PedidoFacade
   ↓
Validação / criação do pedido
   ↓
PagamentoFactory
   ↓
PagamentoStrategy
   ↓
Pedido altera status
   ↓
Observer recebe notificação
```

## Como executar

### IntelliJ IDEA / Eclipse

Importe o projeto como um projeto Java e execute:

```text
one.digitalinnovation.gof.Test
```

## Exemplo de saída

```text
=== DESIGN PATTERNS DIO ===

--- Singleton ---
...

--- Strategy ---
...

--- Facade ---
...

--- Sistema de Pedidos ---
Pedido criado: #1001
Pagamento PIX aprovado.
[NOTIFICAÇÃO] Pedido #1001: PAGAMENTO_APROVADO
[NOTIFICAÇÃO] Pedido #1001: PROCESSANDO
[NOTIFICAÇÃO] Pedido #1001: CONCLUIDO
Pedido #1001 processado com sucesso.
```

## Implementações Realizadas

O projeto preserva os exemplos originais de **Singleton, Strategy e Facade** da DIO e acrescenta um cenário de negócio para demonstrar como esses conceitos podem ser utilizados em uma aplicação mais próxima de um projeto real.

Novos padrões adicionados:

- Factory para criação de meios de pagamento.
- Observer para desacoplar notificações do fluxo de pedidos.
- Strategy para encapsular diferentes regras de pagamento.
- Facade para simplificar a operação de processamento do pedido.

```
Projeto desenvolvido como entrega do desafio de Design Patterns da DIO.
