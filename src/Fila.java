public class Fila {
    private Node frente;
    private Node tras;

    public Fila() {}


    public boolean isEmpty() { return frente == null; }

    // Cria um novo Node. Se estiver vazia, define frente e tras como o novo Node.
    // Caso contrário, atribuí novoNode para o próximo do tras e depois define tras
    // como novoNode.
    public void enfileirar(Elemento elemento) {
        Node novoNode = new Node(elemento);
        if (isEmpty()) {
            frente = novoNode;
            tras = novoNode;
        }
        else {
            tras.proximo = novoNode;
            tras = novoNode;
        }
    }

    // Verifica se está vazia.
    // Define a variável removido como o elemento da frente (primeiro da fila).
    // Atribuí frente como frente.proximo (andar a fila).
    // Verifica rapidamente se a fila não ficou vazia após a remoção.
    public Elemento desenfileirar() {
        if (isEmpty()) {
            System.out.println("Fila vazia");
            return null;
        }

        Elemento removido = frente.elemento;
        frente = frente.proximo;
        if (frente == null) {
            tras = null;
        }
        return removido;

    }

    // Verifica se está vazia.
    // Define um node atual como a frente da fila, percorre a fila toda
    // imprimindo ID, Nome e Motivo do Atendimento.
    public void mostrarFila() {
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }

        Node atual = frente;
        while (atual != null) {
            System.out.println("--------------------------------------------");
            System.out.println("ID (CLI): " + atual.elemento.numeroIdentificacao);
            System.out.println("Nome: " + atual.elemento.nomeCliente);
            System.out.println("Motivo: " + atual.elemento.motivoAtendimento);
            System.out.println("--------------------------------------------");
            atual = atual.proximo;
        }
    }
}