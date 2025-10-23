public class No {

    private int valor;
    private No direita;
    private No esquerda;


    //------------------------------//
    public No(int valor) {
        //este fragmento serve para iniciar os valores e os apontamentos do nó, para esquerda e para direita.
        this.valor = valor;
        this.direita = null;
        this.esquerda = null;
    }
    //------------------------------//

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public No getDireita() {
        return direita;
    }

    public void setDireita(No direita) {
        this.direita = direita;
    }

    public No getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(No sesquerda) {
        this.esquerda = sesquerda;
    }
}
