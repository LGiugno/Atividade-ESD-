package br.com.empresa.chamados;

/**
 * Representa um chamado aberto junto ao departamento de TI.
 *
 * <p>Atributos centrais exigidos pela modelagem do trabalho:</p>
 * <ul>
 *     <li>{@code prioridade} (int): nível de prioridade do chamado.
 *         <b>Convenção adotada:</b> quanto MAIOR o valor, MAIOR a prioridade
 *         (ou seja, atendido primeiro).</li>
 *     <li>{@code descricao} (String): descrição do problema relatado.</li>
 * </ul>
 *
 * <p>O atributo {@code id} é auxiliar: é gerado automaticamente em ordem
 * crescente de criação. Ele não influencia a lógica da fila, serve apenas
 * para tornar visível, na saída do programa, que chamados de mesma
 * prioridade são atendidos respeitando a ordem de criação (FIFO).</p>
 */
public class Chamado {

    /** Contador estático usado para atribuir um id sequencial a cada chamado. */
    private static long contadorGlobal = 0;

    private final long id;
    private final int prioridade;
    private final String descricao;

    public Chamado(int prioridade, String descricao) {
        this.id = ++contadorGlobal;
        this.prioridade = prioridade;
        this.descricao = descricao;
    }

    public long getId() {
        return id;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return String.format("Chamado #%d [prioridade=%d] - %s", id, prioridade, descricao);
    }
}
