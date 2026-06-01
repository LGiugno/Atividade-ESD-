package br.com.empresa.chamados;

import java.util.NoSuchElementException;

/**
 * Fila genérica (FIFO - First In, First Out) implementada do zero por meio de
 * uma <b>lista simplesmente encadeada</b>.
 *
 * <p>Esta é a estrutura de dados base do sistema. Ela <b>NÃO</b> é uma
 * {@code java.util.PriorityQueue}: trata-se de uma fila comum em que o
 * primeiro elemento a entrar é o primeiro a sair. Toda a ordenação por
 * prioridade é resolvida fora desta classe (ver {@link SistemaDeChamado}),
 * justamente para respeitar a restrição do trabalho.</p>
 *
 * <p>Mantemos referências para o {@code inicio} (de onde se remove) e para o
 * {@code fim} (onde se insere), de modo que enfileirar e desenfileirar custam
 * O(1).</p>
 *
 * @param <T> tipo dos elementos armazenados na fila.
 */
public class FilaEncadeada<T> {

    /** Nó interno da lista encadeada. */
    private static final class No<T> {
        private final T valor;
        private No<T> proximo;

        private No(T valor) {
            this.valor = valor;
        }
    }

    /** Primeiro nó da fila (próximo a ser removido). */
    private No<T> inicio;

    /** Último nó da fila (onde novos elementos são inseridos). */
    private No<T> fim;

    /** Quantidade de elementos atualmente na fila. */
    private long tamanho;

    /**
     * Insere um elemento no fim da fila. Operação O(1).
     *
     * @param valor elemento a ser enfileirado (não pode ser nulo).
     */
    public void enfileirar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Não é permitido enfileirar valor nulo.");
        }
        No<T> novo = new No<>(valor);
        if (estaVazia()) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    /**
     * Remove e retorna o elemento do início da fila. Operação O(1).
     *
     * @return o primeiro elemento da fila.
     * @throws NoSuchElementException se a fila estiver vazia.
     */
    public T desenfileirar() {
        if (estaVazia()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        No<T> removido = inicio;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null; // a fila ficou vazia
        }
        removido.proximo = null; // ajuda o coletor de lixo
        tamanho--;
        return removido.valor;
    }

    /**
     * Consulta (sem remover) o elemento do início da fila. Operação O(1).
     *
     * @return o primeiro elemento da fila.
     * @throws NoSuchElementException se a fila estiver vazia.
     */
    public T consultarPrimeiro() {
        if (estaVazia()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        return inicio.valor;
    }

    /** @return {@code true} se a fila não possui elementos. */
    public boolean estaVazia() {
        return tamanho == 0;
    }

    /** @return a quantidade de elementos atualmente na fila. */
    public long tamanho() {
        return tamanho;
    }
}
