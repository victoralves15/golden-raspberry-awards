# Golden Raspberry Awards

API RESTful para ler os indicados e vencedores da categoria Pior Filme do Golden Raspberry Awards e informar quais produtores tiveram o menor e o maior intervalo entre dois prêmios consecutivos.

A aplicação lê o CSV ao iniciar, grava os filmes em um H2 em memória e não exige banco instalado na máquina. É preciso ter o JDK 21. O Maven entra pelo wrapper (`mvnw`), sem instalação global. O wrapper usa o JDK de `JAVA_HOME`; `java -version` e `JAVA_HOME` precisam ser o 21.

## Executar

No Windows:

```bat
mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A API fica em `http://localhost:8080`.

## Testes de integração

```bat
mvnw.cmd test
```

```bash
./mvnw test
```

Os testes sobem a aplicação inteira, importam o CSV para o H2 e chamam a API por HTTP. O conjunto principal confere o `Movielist.csv` da proposta. Os outros três usam CSVs próprios para empate, intervalo único e ausência de um segundo prêmio.

## Endpoints

| Método | Caminho | Descrição |
| --- | --- | --- |
| GET | `/api/movies` | Lista indicados e vencedores. O parâmetro opcional `winner=true` ou `winner=false` filtra. |
| GET | `/api/movies/{id}` | Um filme. Responde 404 se o id não existir. |
| GET | `/api/producers/award-intervals` | Menor e maior intervalo entre vitórias consecutivas. |
| GET | `/actuator/health` | Saúde da aplicação. |

Um valor inválido em `winner` responde 400.

Para o CSV da proposta, `GET /api/producers/award-intervals` responde:

```json
{
  "min": [
    {
      "producer": "Joel Silver",
      "interval": 1,
      "previousWin": 1990,
      "followingWin": 1991
    }
  ],
  "max": [
    {
      "producer": "Matthew Vaughn",
      "interval": 13,
      "previousWin": 2002,
      "followingWin": 2015
    }
  ]
}
```

Exemplo:

```bat
curl http://localhost:8080/api/producers/award-intervals
```

## Regras do cálculo

- Só entra filme com `winner` igual a `yes`.
- Vários produtores no mesmo filme são separados por vírgula e pela palavra `and`. `Eric Fellner, and Tom Hooper` vira quatro produtores.
- O nome é comparado depois do trim, sem juntar grafias diferentes.
- O intervalo é a diferença entre vitórias consecutivas, já ordenadas. Três vitórias em 2000, 2001 e 2010 geram os intervalos 1 e 9.
- `min` e `max` trazem todos os pares que empatam nesse extremo. Se o produtor tiver dois intervalos iguais ao mínimo, os dois aparecem.
- Se existir apenas um intervalo, ele ocupa `min` e `max`. Se ninguém tiver dois prêmios, as duas listas voltam vazias.

O arquivo carregado por padrão é `src/main/resources/movielist.csv`, cópia do `Movielist.csv` da proposta. Outro arquivo pode ser apontado com `awards.csv-location`, por exemplo `file:./Movielist.csv`.

## Banco

H2 em memória. Console em `http://localhost:8080/h2-console`.

- JDBC URL: `jdbc:h2:mem:awards;DB_CLOSE_DELAY=-1`
- usuário: `sa`
- senha: vazia

## Skills usadas

As skills de desenvolvimento ficam em `.agents/skills/` (Java, Spring Boot, JPA/Hibernate, Maven e testes). O registro do que foi pedido ao agente e de como essas skills entraram no código está em [docs/registro-interacoes-ia.md](docs/registro-interacoes-ia.md).
