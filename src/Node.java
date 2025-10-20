// Classe Node:
// Armazena Elemento e o próximo Node
public class Node {
    Elemento elemento;
    Node proximo;

    // Construtor do Node
    public Node(Elemento elemento) {
        this.elemento = elemento;
        this.proximo = null;
    }
}