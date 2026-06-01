package br.com.empresa.chamados;

/**
 * Classe de demonstração do sistema de fila de chamados de TI.
 *
 * <p>O cenário abaixo adiciona chamados fora de ordem de prioridade e com
 * prioridades repetidas, para evidenciar duas regras:</p>
 * <ol>
 *     <li>o chamado de maior prioridade é atendido primeiro;</li>
 *     <li>entre chamados de mesma prioridade, vale a ordem de criação (FIFO).</li>
 * </ol>
 */
public class Main {

    // Convenção: quanto maior o número, maior a prioridade.
    private static final int BAIXA = 1;
    private static final int MEDIA = 2;
    private static final int ALTA = 3;

    public static void main(String[] args) {
        SistemaDeChamado sistema = new SistemaDeChamado();

        System.out.println("=== Abrindo chamados ===");
        adicionar(sistema, new Chamado(MEDIA, "Impressora do RH sem conexao"));
        adicionar(sistema, new Chamado(BAIXA, "Solicitacao de mouse novo"));
        adicionar(sistema, new Chamado(ALTA,  "Servidor de e-mail fora do ar"));
        adicionar(sistema, new Chamado(MEDIA, "VPN instavel no setor financeiro"));
        adicionar(sistema, new Chamado(ALTA,  "Sistema de vendas inacessivel"));
        adicionar(sistema, new Chamado(BAIXA, "Troca de teclado"));

        System.out.println("\nTotal de chamados na fila: " + sistema.tamanho());

        System.out.println("\nProximo a ser atendido (consulta, sem remover): "
                + sistema.consultarOProximo());
        System.out.println("Total apos a consulta (deve permanecer igual): "
                + sistema.tamanho());

        System.out.println("\n=== Atendendo os chamados na ordem correta ===");
        while (sistema.tamanho() > 0) {
            Chamado atendido = sistema.proximo();
            System.out.println("Atendendo -> " + atendido);
        }

        System.out.println("\nTotal de chamados restantes: " + sistema.tamanho());

        System.out.println("\n=== Tentando atender com a fila vazia ===");
        try {
            sistema.proximo();
        } catch (RuntimeException e) {
            System.out.println("Excecao tratada: " + e.getMessage());
        }
    }

    private static void adicionar(SistemaDeChamado sistema, Chamado chamado) {
        sistema.adicionar(chamado);
        System.out.println("Adicionado -> " + chamado);
    }
}
