// Classe Elemento:
// Representa tanto uma solicitação quanto um cliente
public class Elemento {
    String id;                      // Histórico de Solicitações
    String descricao;               // Histórico de Solicitações
    String dataHora;                // Histórico de Solicitações

    String nomeCliente;             // Fila de Atendimento
    String motivoAtendimento;       // Fila de Atendimento
    int numeroIdentificacao;        // Fila de Atendimento

    // Construtor para elemento Pilha - Histórico de Solicitações
    public Elemento(String id, String descricao, String dataHora) {
        this.id = id;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    // Construtor para elemento da Fila - Fila de Atendimento
    public Elemento(int numeroIdentificacao, String nomeCliente, String motivoAtendimento) {
        this.numeroIdentificacao = numeroIdentificacao;
        this.nomeCliente = nomeCliente;
        this.motivoAtendimento = motivoAtendimento;
    }
}