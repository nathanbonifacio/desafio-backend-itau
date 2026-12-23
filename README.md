# Desafio Técnico Itaú - API de Transações e Estatísticas

API REST em **Java e Spring Boot** que registra transações financeiras e calcula estatísticas das transações dos **últimos 60 segundos**.

> Este projeto é um **exercício de estudo**. Foi feito a partir de um [desafio técnico público de backend júnior do Itaú](https://github.com/feltex/desafio-itau-backend), que já não faz parte de nenhum processo seletivo. Não tem ligação com o banco.

## Propósito do desafio

O desafio avalia, em um problema pequeno, as bases de um desenvolvedor backend:

- construir uma **API REST** com Spring Boot;
- aplicar **regras de negócio** e validar dados de entrada;
- processar uma **janela de tempo** (últimos 60 segundos) e calcular estatísticas;
- trabalhar com **dados em memória**, sem banco de dados;
- organizar o código em camadas e escrever **testes automatizados**.

## Tecnologias

- Java 21
- Spring Boot 4.2 (Spring Web MVC)
- Maven
- Lombok
- JUnit 5, AssertJ, Mockito e MockMvc (testes)

## Estrutura do projeto

```
src/main/java/com/itau/desafio_tecnico_itau/
    controller/   TransacaoController, EstatisticaController
    service/      TransacaoService (regras de negócio e cálculo)
    dto/          TransacaoDto, EstatisticaDto
src/test/java/com/itau/desafio_tecnico_itau/
    service/      TransacaoServiceTest
```

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/transacao` | Registra uma transação |
| `DELETE` | `/transacao` | Apaga todas as transações |
| `GET` | `/estatistica` | Estatísticas das transações dos últimos 60 segundos |

### POST /transacao

```json
{
  "valor": 123.45,
  "dataHora": "2026-12-22T10:00:00.000-03:00"
}
```

Regras de validação:

- `valor` e `dataHora` são obrigatórios;
- a transação não pode ocorrer no futuro;
- o `valor` deve ser maior ou igual a 0.

### GET /estatistica

```json
{
  "count": 10,
  "sum": 1234.56,
  "avg": 123.456,
  "min": 12.34,
  "max": 123.56
}
```

Considera só as transações dos últimos 60 segundos. Quando não há nenhuma, todos os campos valem `0`.

## Como rodar

Requisitos: JDK 21.

```bash
./mvnw spring-boot:run
```

No Windows: `mvnw.cmd spring-boot:run`. A API sobe em `http://localhost:8080`.

Exemplo com curl (troque a data por um horário de poucos segundos atrás, no passado):

```bash
curl -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor": 123.45, "dataHora": "2026-12-22T10:00:00.000-03:00"}'

curl http://localhost:8080/estatistica
```

## Como testar

```bash
./mvnw test
```

## Decisões de projeto

- **Dados em memória:** as transações ficam em uma lista dentro do service, como pede o desafio (sem banco nem cache).
- **Estatísticas com `DoubleSummaryStatistics`:** calcula count, sum, avg, min e max em uma única passada pelo stream.
- **Regras no service:** o controller só recebe e devolve dados, e a validação fica na camada de negócio.

## Status atual e próximos passos

O que ainda não segue o desafio à risca:

- [ ] `POST /transacao` responde `200` com corpo; o desafio pede `201` sem corpo.
- [ ] Erros de validação ainda não são tratados: hoje viram `500`; o desafio pede `422`.
- [ ] Tratamento centralizado de exceções (`@RestControllerAdvice`), também para o `400` de JSON malformado.
- [ ] Trocar o `ArrayList` por uma coleção segura para acesso concorrente.
- [ ] Injetar um `Clock` no service para testar o limite exato de 60 segundos.
- [ ] Testes de controller com `@WebMvcTest`.

## Aprendizados

Venho do NestJS e usei este projeto para estudar Java e Spring Boot na prática: injeção de dependência, camadas, streams, validação de dados e testes unitários.
