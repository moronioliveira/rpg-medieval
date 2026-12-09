# ⚔️ RPG Medieval: Valdren

Mini RPG medieval em **Java 21**, construído em etapas como projeto de estudo de engenharia de software. A ideia é simples: um jogo é um ótimo pretexto para praticar o que o mercado cobra de uma pessoa desenvolvedora backend: **modelagem orientada a objetos, regras de negócio isoladas, testes, persistência, concorrência e uma API REST de verdade**.

Este repositório nasceu do **Livro I (Aldor)** da minha trilha de estudo *Forja de Heróis*, em que construo o jogo do zero, passo a passo, sem copiar código pronto. O projeto evolui em três fases: começa como um jogo de console (**Aldor**), ganha mecânicas mais ricas (**Valdren**) e termina como um **mundo online compartilhado**: um backend **Spring Boot** com banco de dados, autenticação e um mapa que várias pessoas exploram ao mesmo tempo.

> **Transparência:** este repositório está em construção e cresce junto com o meu estudo. A seção [Estado atual](#estado-atual-transparência) diz exatamente o que já existe e o que ainda é plano. Nada aqui é vitrine de funcionalidade que não está no código.

## As três fases

| Fase | Tema | O que pratico | Status |
|---|---|---|---|
| **I · Aldor** | Jogo de console | Classes, encapsulamento, herança e composição, interfaces, exceções, coleções e streams | 🚧 Em andamento |
| **II · Valdren** | Mecânicas e lógica | Dados com sorteio injetável, fila de prioridade (turnos), mapa em grade 2D, salvar/carregar, simulação | ⏳ Planejado |
| **III · Mundo compartilhado** | API online | Spring Boot, REST, JPA, Flyway, JWT, concorrência, paginação, testes com Testcontainers, Docker e CI | ⏳ Planejado |

## O que o projeto final vai demonstrar

Pensei o escopo da fase III para cobrir problemas que aparecem em sistemas reais, não só CRUD:

| Tema | Como aparece no jogo |
|---|---|
| **Concorrência** | Dois jogadores atacando o mesmo chefe ao mesmo tempo sem perder dano (atualização atômica no banco, controle otimista com `@Version`, idempotência) |
| **Estado no servidor** | O mapa é explorado um passo por requisição e o servidor **nunca envia** a parte ainda não revelada (anti-trapaça) |
| **Tempo** | Energia que se regenera "de forma preguiçosa", calculada a partir de um `Clock` injetável (fácil de testar) |
| **Eventos e consistência** | Conquistas liberadas por eventos *depois do commit* (`@TransactionalEventListener(AFTER_COMMIT)`), com desbloqueio idempotente |
| **Dados como configuração** | Regiões, chefes e fases de combate descritos como dados, sem `if` espalhado pelo código |
| **Segurança** | Autenticação com JWT; o jogador é identificado pelo token, nunca pelo corpo da requisição |
| **Qualidade** | Migrações versionadas (Flyway), testes de integração com banco real (Testcontainers), CI no GitHub Actions |

## Arquitetura

> Diagrama-alvo da fase III. Hoje o repositório contém apenas a base do projeto (veja o estado atual).

```mermaid
flowchart LR
    FE([Cliente / Front-end]) -->|"REST + JWT"| API

    subgraph BE["Valdren: backend"]
        API["controller<br/>HTTP, validação, DTOs"]
        SRV["service / domínio<br/>regras do jogo"]
        REPO["repository<br/>JPA"]
        API --> SRV --> REPO
    end

    REPO --- PG[("PostgreSQL<br/>migrações Flyway")]
```

## Decisões de arquitetura (e por quê)

> 📝 **Esta seção é o meu diário técnico.** Cada decisão importante entra aqui com o motivo e a alternativa descartada. Os exemplos abaixo são os pontos que já defini como direção; ajusto conforme implemento e aprendo.

| Decisão | Motivo | Alternativa considerada |
|---|---|---|
| **Java 21 + Maven** | Versão LTS atual, com `record`, `switch` com padrões e `sealed`, que combinam bem com modelagem de regras de jogo | Gradle (também uso em outros projetos; aqui Maven para manter o `pom.xml` simples) |
| **Regra de jogo separada do HTTP** | O combate e o mapa precisam ser testáveis sem subir servidor nem banco | Lógica dentro dos controllers |
| **Aleatoriedade e tempo injetáveis** (`Random`/`Clock`) | Dados e energia viram determinísticos nos testes | `Math.random()` e `LocalDateTime.now()` direto no código |
| _(preencher)_ | _(por quê)_ | _(o que descartei)_ |
| _(preencher)_ | _(por quê)_ | _(o que descartei)_ |

### Registro de decisões (ADR)

Decisões maiores ganham um arquivo próprio em [`docs/adr/`](docs/adr/) (contexto → decisão → consequências). Use o [modelo](docs/adr/0000-modelo.md) para criar a próxima.

## Estado atual (transparência)

- ✅ Projeto Maven configurado para Java 21, estrutura de pacotes `rpg`
- ✅ CI no GitHub Actions: compila o projeto a cada Pull Request para `main`
- 🚧 Fase I (Aldor): classes de personagem e combate em console
- ⏳ Fase II: dados injetáveis, fila de turnos, mapa em grade, persistência em arquivo
- ⏳ Fase III: API Spring Boot, banco, autenticação, concorrência e deploy
- ⏳ Testes automatizados (entram junto com as regras de combate)

## Como rodar

Pré-requisito: **JDK 21**. O projeto usa o Maven Wrapper, então não precisa instalar o Maven.

```bash
git clone https://github.com/moronioliveira/rpg-medieval.git
cd rpg-medieval

./mvnw -q compile                         # compila
java -cp target/classes rpg.Main          # executa
```

No Windows, use `mvnw.cmd` no lugar de `./mvnw`.

## Estrutura

```text
rpg-medieval/
├── src/main/java/rpg/      # código do jogo
├── docs/adr/               # registros de decisões de arquitetura
├── .github/workflows/      # integração contínua
└── pom.xml
```

## Stack

Java 21 · Maven (com wrapper) · GitHub Actions. Nas próximas fases: Spring Boot · Spring Data JPA · PostgreSQL · Flyway · Spring Security + JWT · JUnit 5 · Testcontainers · Docker.

## Sobre

Projeto de **Morôni Nascimento** ([@moronioliveira](https://github.com/moronioliveira)), desenvolvedor focado em backend Java/Spring e estudante de Engenharia de Software.
