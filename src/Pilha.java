public class Pilha {
    private Node topo;

    public Pilha() {
        this.topo = null;
    }

    public boolean isEmpty() {
        return this.topo == null;
    }

    // Cria um novo Node, aponta o proximo do novo Node para o topo
    // e define o topo como o novo Node criado.
    public void adicionaElemento(Elemento elemento) {
        Node novoNode = new Node(elemento);
        novoNode.proximo = topo;
        topo = novoNode;
    }

    // verifica se está vazia.
    // define uma variável removido atribuído ao elemento que está no topo.
    // aponta topo para o próximo e retorna o removido.
    public Elemento removeElemento() {
        if (isEmpty()) {
            System.out.println("Pilha vazia");
            return null;
        }
        Elemento removido = topo.elemento;
        topo = topo.proximo;
        return removido;
    }

    // verifica se está vazia.
    // caso não, define atual como topo e enquanto atual diferente de null
    // printa ID, Descrição e Data e Hora.
    public void mostrarHistorico() {
        if (isEmpty()) {
            System.out.println("Pilha vazia");
            return;
        }

        Node atual = topo;
        while (atual != null) {
            System.out.println("----------------------------------------");
            System.out.println("ID: " + atual.elemento.id);
            System.out.println("Descricão: " + atual.elemento.descricao);
            System.out.println("Data e Hora: " + atual.elemento.dataHora);
            System.out.println("----------------------------------------");
            atual = atual.proximo;
        }
    }
}