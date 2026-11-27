# Projeto Calculadora

**Aluno:** Renan Jorge Aleixo
**RA:** [SEU RA]
**Turma:** AS023TSN1 - ADS Facens

## Descrição do projeto

Calculadora em Java feita para a atividade de Testes Funcionais, Refatoração e Documentação de Software. Na atividade, a gente faz o papel de desenvolvedor júnior da startup FinançApp, que precisa de um módulo de cálculos básicos para usar no app de finanças pessoais (orçamento mensal, divisão de despesas, etc).

O projeto tem 3 classes no pacote `calculadora`:

- `Calculadora.java` - tem o método `calc(int a, int b, String op)` que faz as contas
- `Principal.java` - menu no console para usar a calculadora
- `TesteCalculadora.java` - testes unitários com JUnit

## Objetivo da atividade

Praticar o que foi visto em aula sobre qualidade de software: testes unitários, tratamento de erros, refatoração, documentação com JavaDoc e versionamento com Git e GitHub.

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5
- JavaDoc
- NetBeans
- Git e GitHub

## Operações

O método `calc` recebe dois números inteiros e a operação:

- **Soma (+)**: soma os dois números. Ex: `calc(20, 4, "+")` = 24.0
- **Subtração (-)**: subtrai o segundo do primeiro. Ex: `calc(20, 4, "-")` = 16.0
- **Multiplicação (\*)**: multiplica os dois números. Ex: `calc(20, 4, "*")` = 80.0
- **Divisão (/)**: divide o primeiro pelo segundo. Ex: `calc(9, 2, "/")` = 4.5

O retorno é `double` para a divisão não perder a parte decimal.

### Tratamento de erros

- **Divisão por zero:** o método lança `ArithmeticException` com a mensagem "Erro: nao e possivel dividir por zero"
- **Operação inválida** (qualquer coisa diferente de + - * /): lança `IllegalArgumentException` com a mensagem "Erro: operacao invalida"
- **Letra no lugar de número:** o menu trata o `InputMismatchException` e pede para digitar de novo

No menu (`Principal`) esses erros são tratados com try/catch, então o programa mostra a mensagem e continua funcionando, não fecha.

## Testes

Os testes estão em `src/test/java/calculadora/TesteCalculadora.java`. Cada teste mostra no console a entrada, o resultado esperado e o resultado obtido.

| Teste | Entrada | Esperado | Obtido |
|---|---|---|---|
| Soma | 20 + 4 | 24.0 | 24.0 |
| Subtração | 20 - 4 | 16.0 | 16.0 |
| Multiplicação | 20 * 4 | 80.0 | 80.0 |
| Divisão | 20 / 4 | 5.0 | 5.0 |
| Divisão com decimal | 9 / 2 | 4.5 | 4.5 |
| Divisão por zero | 20 / 0 | Erro: nao e possivel dividir por zero | Erro: nao e possivel dividir por zero |
| Operação inválida | 20 % 4 | Erro: operacao invalida | Erro: operacao invalida |
| Operação inválida (letra) | 20 x 4 | Erro: operacao invalida | Erro: operacao invalida |

Todos os 8 testes passaram, antes e depois da refatoração.

Para rodar: no NetBeans, botão direito no projeto > Test. Ou pelo terminal com `mvn test`.

### Prints da execução dos testes

![Execução dos testes](prints/testes-console.png)

![Resultado dos testes](prints/testes-resultado.png)

## Refatoração

A refatoração foi feita na branch `Refatoracao`. O que mudou:

- **Extração de métodos:** cada operação virou um método (`somar`, `subtrair`, `multiplicar`, `dividir`). No `Principal` o menu foi para `mostrarMenu()` e a leitura dos números para `fazerConta()`.
- **Condicionais:** o if/else grande do `calc` virou um `switch`, que ficou mais fácil de ler.
- **Nomes das variáveis:** `sc`, `c`, `n1`, `n2`, `o`, `r` viraram `teclado`, `calculadora`, `primeiroNumero`, `segundoNumero`, `operacao`, `resultado`.
- **Mensagens de erro** viraram constantes (`ERRO_DIVISAO_ZERO` e `ERRO_OPERACAO_INVALIDA`), para não ficar repetindo o texto.
- Os dois `catch` que faziam a mesma coisa foram juntados em um só.

Depois da refatoração rodei todos os testes de novo e continuaram passando, então o funcionamento não mudou. Depois a branch `Refatoracao` foi mesclada na `main`.

## Documentação JavaDoc

As classes, métodos e atributos têm comentários JavaDoc com `@author`, `@version`, `@param`, `@return` e `@throws`. A documentação em HTML foi gerada na pasta `docs/`, é só abrir o `docs/index.html` no navegador.

### Prints da documentação

![JavaDoc - página inicial](prints/javadoc-inicio.png)

![JavaDoc - classe Calculadora](prints/javadoc-calculadora.png)

## Branches

- `main` - versão principal
- `Refatoracao` - versão com o código refatorado

## Link do repositório

https://github.com/SEU-USUARIO/projeto_calculadora
