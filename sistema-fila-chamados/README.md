# Atividade 05 - Filas | Sistema de Fila de Chamados de TI

Sistema de fila para chamados de um departamento de TI, com niveis de prioridade.
A prioridade define o proximo chamado a ser atendido e, em caso de empate, vale a
ordem de criacao (FIFO). **Nao utiliza Priority Queue**, conforme exigido.

## Estrutura do projeto

```
src/main/java/br/com/empresa/chamados/
├── Chamado.java            # entidade do chamado (prioridade, descricao, id)
├── FilaEncadeada.java      # fila FIFO generica encadeada (estrutura de dados base)
├── SistemaDeChamado.java   # logica de prioridade usando filas FIFO (sem PriorityQueue)
└── Main.java               # demonstracao de uso
Relatorio.pdf               # relatorio do trabalho
pom.xml                     # projeto Maven
```

## Como executar (IntelliJ IDEA)

1. `git clone https://github.com/LGiugno/Atividade-ESD-.git`
2. Abrir a pasta no IntelliJ IDEA (`File > Open`) - o `pom.xml` e importado automaticamente.
3. Abrir `Main.java` e clicar em **Run** (classe principal: `br.com.empresa.chamados.Main`).

## Como executar (linha de comando)

```bash
javac -d target/classes $(find src/main/java -name "*.java")
java -cp target/classes br.com.empresa.chamados.Main
```

## Convencao de prioridade

Quanto **maior** o valor inteiro de `prioridade`, **maior** a prioridade do chamado
(atendido primeiro). No exemplo: BAIXA = 1, MEDIA = 2, ALTA = 3.
