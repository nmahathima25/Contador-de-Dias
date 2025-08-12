# ⏳ Contador de Dias em Java

Um projeto simples em Java para calcular a diferença de tempo (anos, meses e dias) entre a data atual e uma data-alvo inserida pelo usuário. Este programa é executado no terminal e permite múltiplas consultas.

## 🚀 Como Funciona

O programa solicita ao usuário que insira uma data no formato **DD/MM/AAAA**. Ele então compara essa data com a data atual para determinar a diferença de tempo.

* Se a data inserida for **no futuro**, o programa informará quantos anos, meses e dias faltam.
* Se a data inserida for **no passado**, ele dirá quantos anos, meses e dias se passaram desde então.
* O programa continua em execução até que o usuário digite **`sair`**.

## 🛠️ Tecnologias Utilizadas

* **Java 8+**: A linguagem de programação principal.
* **API `java.time`**: Utilizada para manipulação de datas, o que garante precisão e facilidade de uso.

## ⚙️ Como Executar

Para executar este projeto, você precisará de um ambiente de desenvolvimento Java (JDK) instalado no seu computador.

1.  **Clone o repositório** (se estiver no GitHub) ou crie o arquivo `Main.java` com o código fornecido.
2.  Abra o seu terminal (ou o terminal do seu IDE, como o IntelliJ).
3.  Compile o código Java:
    ```sh
    javac Main.java
    ```
4.  Execute a aplicação:
    ```sh
    java Main
    ```

## ⌨️ Exemplo de Uso

Ao executar o programa, você verá uma mensagem solicitando a data:

```
-------------------------------------------------
Digite a data (formato DD/MM/AAAA) ou 'sair' para encerrar:
```

**Exemplo de entrada:** `31/12/2025`

**Exemplo de saída:**

```
Faltam 1 ano(s) 4 mês(es) 19 dia(s) para a data 31/12/2025.
```

Para encerrar o programa, basta digitar **`sair`** e pressionar `Enter`.

## 🤝 Contribuições

Sinta-se à vontade para fazer um **fork** do projeto e aprimorá-lo com novas funcionalidades, como a contagem de horas ou a validação de datas. Pull requests são bem-vindos\!