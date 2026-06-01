package br.com.empresa.chamados;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Sistema de atendimento de chamados do departamento de TI.
 *
 * <p><b>Regra de atendimento:</b> o próximo chamado a ser atendido é sempre o
 * de maior prioridade. Havendo vários chamados com a mesma prioridade, vale a
 * ordem de criação (o que entrou primeiro é atendido primeiro - FIFO).</p>
 *
 * <p><b>Como isso é feito sem PriorityQueue:</b> em vez de usar uma fila de
 * prioridade pronta, mantemos <b>uma fila FIFO comum</b>
 * ({@link FilaEncadeada}) para <i>cada nível de prioridade</i> existente.
 * Os níveis ficam guardados em uma lista ordenada de forma decrescente por
 * prioridade. Assim:</p>
 * <ul>
 *     <li>Ao {@code adicionar}, o chamado vai para o fim da fila do seu nível,
 *         o que preserva naturalmente a ordem de criação dentro do nível.</li>
 *     <li>Ao buscar o {@code proximo}, basta retirar o primeiro elemento da
 *         fila do nível de maior prioridade que ainda tenha chamados.</li>
 * </ul>
 *
 * <p><b>Convenção:</b> quanto maior o valor de {@code prioridade}, mais
 * prioritário é o chamado.</p>
 */
public class SistemaDeChamado {

    /** Associação entre um valor de prioridade e a fila FIFO daquele nível. */
    private static final class NivelDePrioridade {
        private final int prioridade;
        private final FilaEncadeada<Chamado> fila = new FilaEncadeada<>();

        private NivelDePrioridade(int prioridade) {
            this.prioridade = prioridade;
        }
    }

    /**
     * Níveis de prioridade existentes, mantidos SEMPRE em ordem decrescente
     * de prioridade (índice 0 = maior prioridade). A ordenação é controlada
     * manualmente no método {@link #obterOuCriarNivel(int)} - esta lista é uma
     * lista simples, não uma fila de prioridade.
     */
    private final List<NivelDePrioridade> niveis = new ArrayList<>();

    /**
     * Adiciona um chamado ao sistema, posicionando-o no fim da fila do seu
     * nível de prioridade.
     *
     * @param chamado chamado a ser adicionado (não pode ser nulo).
     */
    public void adicionar(Chamado chamado) {
        if (chamado == null) {
            throw new IllegalArgumentException("O chamado não pode ser nulo.");
        }
        NivelDePrioridade nivel = obterOuCriarNivel(chamado.getPrioridade());
        nivel.fila.enfileirar(chamado);
    }

    /**
     * Remove e retorna o próximo chamado a ser atendido (maior prioridade e,
     * em caso de empate, o mais antigo).
     *
     * @return o próximo chamado.
     * @throws NoSuchElementException se não houver chamados no sistema.
     */
    public Chamado proximo() {
        NivelDePrioridade nivel = primeiroNivelNaoVazio();
        if (nivel == null) {
            throw new NoSuchElementException("Não há chamados na fila.");
        }
        return nivel.fila.desenfileirar();
    }

    /**
     * Consulta (sem remover) o próximo chamado a ser atendido.
     *
     * @return o próximo chamado.
     * @throws NoSuchElementException se não houver chamados no sistema.
     */
    public Chamado consultarOProximo() {
        NivelDePrioridade nivel = primeiroNivelNaoVazio();
        if (nivel == null) {
            throw new NoSuchElementException("Não há chamados na fila.");
        }
        return nivel.fila.consultarPrimeiro();
    }

    /**
     * @return o total de chamados aguardando atendimento, somando todos os
     *         níveis de prioridade.
     */
    public long tamanho() {
        long total = 0;
        for (NivelDePrioridade nivel : niveis) {
            total += nivel.fila.tamanho();
        }
        return total;
    }

    /**
     * Procura o nível correspondente à prioridade informada. Se não existir,
     * cria um novo nível e o insere na posição correta para manter a lista
     * ordenada de forma decrescente por prioridade.
     */
    private NivelDePrioridade obterOuCriarNivel(int prioridade) {
        int posicaoInsercao = niveis.size();
        for (int i = 0; i < niveis.size(); i++) {
            int prioridadeAtual = niveis.get(i).prioridade;
            if (prioridadeAtual == prioridade) {
                return niveis.get(i); // nível já existe
            }
            if (prioridadeAtual < prioridade) {
                // achamos o primeiro nível de prioridade menor: inserimos antes dele
                posicaoInsercao = i;
                break;
            }
        }
        NivelDePrioridade novo = new NivelDePrioridade(prioridade);
        niveis.add(posicaoInsercao, novo);
        return novo;
    }

    /**
     * Retorna o nível de maior prioridade que ainda possui chamados, ou
     * {@code null} se o sistema estiver vazio.
     */
    private NivelDePrioridade primeiroNivelNaoVazio() {
        for (NivelDePrioridade nivel : niveis) {
            if (!nivel.fila.estaVazia()) {
                return nivel;
            }
        }
        return null;
    }
}
