# Sistema de Número de Série de Veículos

## Descrição da Solução

Solução desenvolvida em Java (sem dependências externas) para processar números de série de veículos conforme as regras definidas no enunciado.

A solução realiza três tarefas:

- **Tarefa 1:** Gera o dígito verificador para cada série do arquivo `serieSemDV.txt`, produzindo `serieComDV.txt`.
- **Tarefa 2:** Verifica se o dígito verificador de cada série em `serieParaVerificar.txt` é válido, produzindo `serieVerificada.txt` com `verdadeiro` ou `falso` ao lado de cada entrada.
- **Tarefa 3:** Lê `serieParaRelatorio.txt` e `paises.txt`, filtra apenas automóveis (tipo `A`), conta por país, ordena pelo nome do país e gera `listaTotais.txt`.

## Estrutura do Projeto

```
codigo/
  src/
    Main.java                  - Ponto de entrada; orquestra as 3 tarefas
    SerialNumberService.java   - Lógica de negócio (calcularDV, verificarDV)
    Task1Generator.java        - Tarefa 1
    Task2Verifier.java         - Tarefa 2
    Task3Report.java           - Tarefa 3
  test/
    SerialNumberServiceTest.java - Testes unitários (sem dependências externas)

dados/
  serieSemDV.txt               - Entrada Tarefa 1
  serieComDV.txt               - Saída   Tarefa 1 (gerado pela solução)
  serieParaVerificar.txt       - Entrada Tarefa 2
  serieVerificada.txt          - Saída   Tarefa 2 (gerado pela solução)
  serieParaRelatorio.txt       - Entrada Tarefa 3
  paises.txt                   - Entrada Tarefa 3
  listaTotais.txt              - Saída   Tarefa 3 (gerado pela solução)
```

## Pré-requisitos

- Java 11 ou superior (`javac` e `java` disponíveis no PATH)
- Sem bibliotecas externas necessárias

## Como Compilar

A partir da raiz do projeto, execute:

```bash
mkdir -p out
javac -d out codigo/src/*.java
```

Isso compilará todos os fontes no diretório `out/`.

## Como Executar

Por padrão, a solução busca os arquivos na pasta `dados/` relativa ao diretório atual:

```bash
java -cp out Main
```

Para usar um diretório diferente, passe o caminho como argumento:

```bash
java -cp out Main /caminho/para/os/dados
```

Os arquivos de saída serão gerados na mesma pasta dos arquivos de entrada.

## Como Executar os Testes

```bash
javac -cp out -d out_test codigo/src/SerialNumberService.java codigo/test/SerialNumberServiceTest.java
java -cp out:out_test SerialNumberServiceTest
```

> No Windows, substitua `:` por `;` no classpath.

## Algoritmo do Dígito Verificador

1. Somar os valores ASCII dos 14 caracteres do bloco principal
2. Calcular: `resto = soma % 16`
3. Dígito verificador = `"0123456789ABCDEF"[resto]` (sempre maiúsculo)

**Exemplo:** `2122BRAXXA3348` → soma=863 → 863%16=15 → `'F'`
