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
    SerialNumberServiceTest.java - Testes unitários de SerialNumberService
    TasksTest.java               - Testes de integração das três Tasks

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

Compilar todos os fontes e testes:

```bash
mkdir -p out_test
javac -d out_test codigo/src/*.java codigo/test/*.java
```

Rodar testes unitários (`SerialNumberService`):

```bash
java -cp out_test SerialNumberServiceTest
```

Rodar testes de integração das Tasks:

```bash
java -cp out_test TasksTest
```

> No Windows, substitua `:` por `;` no classpath.

## Decisões de Projeto

**Ferramenta de build:** O uso de Gradle foi considerado e descartado. Além de o enunciado solicitar evitar dependências externas que dificultem compilação e execução, o custo de infraestrutura é desproporcional ao projeto: entrariam no repositório o wrapper (`gradlew`, `gradlew.bat`, `gradle-wrapper.jar`), arquivos de configuração (`build.gradle`, `settings.gradle`) e, na primeira execução, seria necessário baixar ~120 MB do Gradle distribution e as dependências via rede. O fluxo de compilação passaria de dois comandos `javac`/`java` para `./gradlew build`, exigindo internet e adicionando atrito para qualquer pessoa que queira avaliar ou rodar o projeto. A compilação já é trivial sem nenhuma ferramenta de build.

**Framework de testes:** A restrição do enunciado sobre dependências externas aplica-se tecnicamente à solução, não aos testes; JUnit poderia ser usado nos testes sem violar o requisito. No entanto, adotar JUnit sem Gradle significaria gerenciar o jar manualmente; adotar Gradle para gerenciar JUnit traria o custo descrito acima. O ganho (eliminação de ~150 linhas de helpers de asserção) não compensa a fricção adicionada para quem precisa compilar e avaliar. Com apenas o JDK, os testes compilam e rodam com um único par de comandos `javac`/`java`, sem dependência de rede ou ferramenta externa.

**Injeção de dependência:** As Tasks recebem o `SerialNumberService` pelo construtor em vez de instanciá-lo internamente. Isso permite testar cada Task isoladamente e foi o que viabilizou os testes de integração sem necessidade de mocks.

## Algoritmo do Dígito Verificador

1. Somar os valores ASCII dos 14 caracteres do bloco principal
2. Calcular: `resto = soma % 16`
3. Dígito verificador = `"0123456789ABCDEF"[resto]` (sempre maiúsculo)

**Exemplo:** `2122BRAXXA3348` → soma=863 → 863%16=15 → `'F'`
