# Registro de interações com o agente

Avaliação Outsera, Back-End. O uso de agente e skills faz parte do critério da prova.

## Prompt

Realizar o teste na pasta e baixar as skills relevantes para desenvolvimento de software.

A pasta continha `Avaliação Outsera - Back-End.pdf` e `Movielist.csv`.

## Skills instaladas

O `npx skills add` não completou por falha de certificado TLS ao acessar o registry do npm. As skills foram obtidas do repositório [pluginagentmarketplace/custom-plugin-java](https://github.com/pluginagentmarketplace/custom-plugin-java) e copiadas para `.agents/skills/`, com a licença do repositório.

| Skill | Uso neste projeto |
| --- | --- |
| `java-fundamentals` | Java 21, records para os DTOs e para o par produtor/ano, `List`/`Map` e streams no cálculo dos intervalos. |
| `java-maven` | `pom.xml` com parent do Spring Boot, versão do Java em `properties` e dependências explícitas, incluindo Commons CSV. |
| `java-spring-boot` | API em camadas (controller, service, repositório), injeção por construtor, DTO em vez de entidade, `ProblemDetail` no 404 e no 400, `open-in-view` desligado e health do Actuator. Segurança não foi adicionada: a prova consome a API sem autenticação. |
| `java-jpa-hibernate` | Entidades `Movie` e `MovieProducer`, repositório Spring Data, `EntityGraph` para não gerar N+1 na listagem e projeção JPQL para os anos vencedores. Banco H2 em memória, como pede a prova. |
| `java-testing` | JUnit 5, AssertJ e testes de integração com a aplicação no ar (`RestTestClient`). Só há testes de integração, como pede a prova. |

Spring Boot 4.2.0, versão estável atual do start.spring.io, com Java 21.

## O que a implementação cobre

- Leitura do CSV na subida e gravação no H2.
- `GET /api/movies` e `GET /api/movies/{id}` para a lista de indicados e vencedores.
- `GET /api/producers/award-intervals` com `min` e `max` no formato da página 2 da especificação.
- Para o CSV da proposta: Joel Silver (1 ano, 1990–1991) e Matthew Vaughn (13 anos, 2002–2015).
- Testes com outros CSVs para empate, intervalo único e nenhum produtor com dois prêmios, porque a correção usa outros conjuntos de dados.
