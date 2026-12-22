# BankSys – Seu Banco Digital

## Status do projeto
🚧 Em desenvolvimento

## Objetivo do software
Simular um banco digital em aplicação desktop, permitindo que o cliente acesse sua conta, consulte saldo e movimentações recentes e faça transferências e Pix de forma simples.

## Funcionalidades (requisitos)

### Requisitos funcionais
| ID | Requisito | Situação |
|----|-----------|----------|
| RF01 | Login com agência, conta e senha | Implementado |
| RF02 | Exibir saldo e dados da conta no painel | Implementado |
| RF03 | Listar atividades recentes da conta | Implementado |
| RF04 | Transferir entre contas | Implementado |
| RF05 | Transferir via Pix (chave ou conta de destino) | Implementado |
| RF06 | Informar a geração do comprovante | Implementado |
| RF07 | Sair do sistema | Implementado |
| RF08 | Tela de extrato completo | Planejado |
| RF09 | Depósito e saque pela interface | Planejado (já há regra no modelo) |
| RF10 | Recuperação de senha | Planejado |

### Requisitos não funcionais
- Interface gráfica desktop em Java Swing.
- Persistência dos dados em MySQL.
- Transferências executadas em transação no banco de dados (commit/rollback).

## Tecnologias
- Java 17
- Java Swing
- Apache NetBeans
- Maven
- MySQL e JDBC (MySQL Connector/J)
- Git, GitHub e GitHub Desktop

## Time de desenvolvedores
- [Nome completo do integrante]

## Como executar
1. Instale o JDK 17 e o MySQL e crie o banco `banksys` com as tabelas `cliente`, `conta` e `transacao`.
2. Defina a variável de ambiente `BANKSYS_DB_SENHA` com a senha do seu MySQL e reinicie o NetBeans.
3. Abra o projeto no NetBeans e execute a classe `br.com.banksys.view.TelaLogin` (Run File).
