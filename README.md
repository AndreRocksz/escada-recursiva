# Escada Recursiva — Climb Stairs

## Sobre o projeto

Projeto desenvolvido como atividade prática do curso de Desenvolvimento Back-End Java da EBAC, com o objetivo de aplicar os conceitos de recursão na resolução do problema clássico Climb Stairs.

O algoritmo calcula a quantidade de maneiras distintas de subir uma escada com N degraus, considerando que é possível subir um ou dois degraus por movimento.

## Objetivos

- Compreender o funcionamento de métodos recursivos.
- Identificar e implementar casos base.
- Dividir problemas em subproblemas menores.
- Aplicar relações de recorrência à programação.
- Validar os resultados utilizando diferentes casos de teste.

## Lógica da solução

A solução utiliza a seguinte relação de recorrência:

F(n) = F(n - 1) + F(n - 2)

Os casos base são definidos da seguinte maneira:

- F(1) = 1
- F(2) = 2

Para valores maiores que dois, o método realiza duas chamadas recursivas, somando os resultados retornados.

O algoritmo considera números inteiros positivos como entradas válidas.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## Estrutura do projeto

```
escada-recursiva/
├── src/
│   └── ClimbStairs.java
├── .gitignore
└── README.md
```

## Como executar o projeto

### Pré-requisitos

- Java Development Kit (JDK) instalado.
- IntelliJ IDEA ou terminal com acesso aos comandos Java.
- Git instalado, caso deseje clonar o repositório.

### Executando pelo IntelliJ IDEA

1. Faça o download ou clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Acesse o arquivo `src/ClimbStairs.java`.
4. Execute o método `main`.
5. Confira os resultados apresentados no console.

### Executando pelo terminal

Na pasta raiz do projeto, compile o arquivo:

```bash
javac -d out src/ClimbStairs.java
```

Em seguida, execute o programa:

```bash
java -cp out ClimbStairs
```

## Casos de teste

| Quantidade de degraus | Resultado esperado |
|---|---|
| 1 | 1 |
| 2 | 2 |
| 3 | 3 |
| 4 | 5 |
| 5 | 8 |
| 6 | 13 |
| 10 | 89 |

## Complexidade do algoritmo

A solução utiliza recursão direta, sem técnicas de otimização como memoização.

- Complexidade temporal: O(2ⁿ), como limite superior.
- Complexidade espacial: O(n), devido à pilha de chamadas recursivas.

A abordagem foi escolhida com finalidade didática, priorizando a compreensão dos casos base e das chamadas recursivas.

## Conceitos praticados

- Métodos estáticos.
- Parâmetros e argumentos.
- Estruturas condicionais.
- Instruções de retorno.
- Recursão.
- Casos base.
- Relações de recorrência.
- Pilha de execução (Call Stack).

## Autor

André Franco da Rocha

Projeto desenvolvido para fins educacionais durante o curso de Desenvolvimento Back-End Java da EBAC.
